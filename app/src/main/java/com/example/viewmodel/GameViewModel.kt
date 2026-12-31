package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.ToyboxSoundEngine
import com.example.data.ProgressRepository
import com.example.model.GamePhase
import com.example.model.GameUiState
import com.example.model.LevelsCatalog
import com.example.model.MemoryCard
import com.example.model.ProgressSnapshot
import com.example.model.WorldTheme
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val progressRepository = ProgressRepository(application)
    private val soundEngine = ToyboxSoundEngine()

    val progress: StateFlow<ProgressSnapshot> = progressRepository.progressFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = ProgressSnapshot(),
    )

    private val _gameState = MutableStateFlow(GameUiState())
    val gameState: StateFlow<GameUiState> = _gameState.asStateFlow()

    private var previewJob: Job? = null
    private var resolutionJob: Job? = null
    private var hintJob: Job? = null
    private var sparkleClearJob: Job? = null
    private var firstSelectedCardId: Int? = null
    private var roundCounter = 0

    init {
        viewModelScope.launch {
            progress.collect { snapshot ->
                soundEngine.isEnabled = snapshot.isSoundEnabled
            }
        }
    }

    fun toggleSound() {
        val nextEnabled = !progress.value.isSoundEnabled
        soundEngine.isEnabled = nextEnabled
        if (nextEnabled) {
            soundEngine.playButtonTap()
        }
        viewModelScope.launch {
            progressRepository.setSoundEnabled(nextEnabled)
        }
    }

    fun playButtonTap() {
        soundEngine.playButtonTap()
    }

    fun playLockedBump() {
        soundEngine.playLockedBump()
    }

    fun startLevel(levelNumber: Int) {
        cancelBoardJobs()
        firstSelectedCardId = null
        roundCounter++

        val spec = LevelsCatalog.forLevel(levelNumber)
        val world = spec.world
        val chosenCharacters = world.characters.shuffled().take(spec.pairCount)
        val deck = chosenCharacters
            .flatMapIndexed { pairIdx, character ->
                listOf(
                    MemoryCard(
                        instanceId = pairIdx * 2,
                        character = character,
                        isFaceUp = true,
                    ),
                    MemoryCard(
                        instanceId = pairIdx * 2 + 1,
                        character = character,
                        isFaceUp = true,
                    ),
                )
            }
            .shuffled()

        _gameState.value = GameUiState(
            world = world,
            levelSpec = spec,
            cards = deck,
            phase = GamePhase.PREVIEWING,
            previewProgress = 1f,
            movesCount = 0,
            matchedPairs = 0,
            comboStreak = 0,
            hintsUsed = 0,
            earnedStars = 0,
            justMatchedIds = emptySet(),
            roundId = roundCounter,
        )

        soundEngine.playButtonTap()
        startPreviewCountdown(spec.previewDurationMs)
    }

    private fun startPreviewCountdown(durationMs: Long) {
        previewJob?.cancel()
        previewJob = viewModelScope.launch {
            val stepMs = 40L
            var elapsed = 0L
            var playedLastSecondTick = false
            while (elapsed < durationMs) {
                delay(stepMs)
                elapsed += stepMs
                val remaining = (durationMs - elapsed).coerceAtLeast(0L)
                val fraction = remaining.toFloat() / durationMs.toFloat()
                if (!playedLastSecondTick && remaining in 1L..950L) {
                    playedLastSecondTick = true
                    soundEngine.playTick()
                }
                _gameState.update { it.copy(previewProgress = fraction) }
            }
            flipAllFaceDownToPlay()
        }
    }

    fun skipPreviewNow() {
        if (_gameState.value.phase != GamePhase.PREVIEWING) return
        previewJob?.cancel()
        flipAllFaceDownToPlay()
    }

    private fun flipAllFaceDownToPlay() {
        soundEngine.playPreviewFlip()
        _gameState.update { state ->
            state.copy(
                cards = state.cards.map { it.copy(isFaceUp = false) },
                phase = GamePhase.PLAYING,
                previewProgress = 0f,
            )
        }
    }

    fun onCardTapped(instanceId: Int) {
        val current = _gameState.value
        if (current.phase != GamePhase.PLAYING) return

        val tappedCard = current.cards.firstOrNull { it.instanceId == instanceId } ?: return
        if (tappedCard.isFaceUp || tappedCard.isMatched) return

        soundEngine.playCardFlip()

        val firstId = firstSelectedCardId
        if (firstId == null) {
            firstSelectedCardId = instanceId
            _gameState.update { state ->
                state.copy(
                    cards = state.cards.map { card ->
                        if (card.instanceId == instanceId) card.copy(isFaceUp = true) else card
                    }
                )
            }
            return
        }

        // Second card selected
        val firstCard = current.cards.firstOrNull { it.instanceId == firstId }
        if (firstCard == null || firstCard.instanceId == instanceId) return

        val nextMoves = current.movesCount + 1
        firstSelectedCardId = null

        if (firstCard.character == tappedCard.character) {
            handleMatch(firstId = firstCard.instanceId, secondId = tappedCard.instanceId, nextMoves = nextMoves)
        } else {
            handleMismatch(firstId = firstCard.instanceId, secondId = tappedCard.instanceId, nextMoves = nextMoves)
        }
    }

    private fun handleMatch(firstId: Int, secondId: Int, nextMoves: Int) {
        val nextMatchedPairs = _gameState.value.matchedPairs + 1
        val nextCombo = _gameState.value.comboStreak + 1
        val totalPairs = _gameState.value.levelSpec.pairCount
        val matchedPairIds = setOf(firstId, secondId)

        _gameState.update { state ->
            state.copy(
                cards = state.cards.map { card ->
                    if (card.instanceId in matchedPairIds) {
                        card.copy(isFaceUp = true, isMatched = true, isHintHighlighted = false)
                    } else {
                        card
                    }
                },
                movesCount = nextMoves,
                matchedPairs = nextMatchedPairs,
                comboStreak = nextCombo,
                justMatchedIds = matchedPairIds,
            )
        }

        soundEngine.playMatch(nextCombo)

        sparkleClearJob?.cancel()
        sparkleClearJob = viewModelScope.launch {
            delay(750L)
            _gameState.update { it.copy(justMatchedIds = emptySet()) }
        }

        if (nextMatchedPairs >= totalPairs) {
            val state = _gameState.value
            val stars = state.levelSpec.calculateStars(moves = nextMoves, hintsUsed = state.hintsUsed)
            resolutionJob?.cancel()
            resolutionJob = viewModelScope.launch {
                progressRepository.recordLevelComplete(
                    levelNumber = state.levelSpec.levelNumber,
                    starsEarned = stars,
                )
                delay(420L)
                soundEngine.playVictoryFanfare()
                _gameState.update { current ->
                    current.copy(
                        phase = GamePhase.LEVEL_COMPLETE,
                        earnedStars = stars,
                    )
                }
            }
        }
    }

    private fun handleMismatch(firstId: Int, secondId: Int, nextMoves: Int) {
        val pairIds = setOf(firstId, secondId)
        _gameState.update { state ->
            state.copy(
                cards = state.cards.map { card ->
                    if (card.instanceId in pairIds) {
                        card.copy(isFaceUp = true, isMismatchShaking = true)
                    } else {
                        card
                    }
                },
                phase = GamePhase.RESOLVING_MISMATCH,
                movesCount = nextMoves,
                comboStreak = 0,
            )
        }

        resolutionJob?.cancel()
        resolutionJob = viewModelScope.launch {
            delay(180L)
            soundEngine.playMismatch()
            delay(700L)
            _gameState.update { state ->
                state.copy(
                    cards = state.cards.map { card ->
                        if (card.instanceId in pairIds) {
                            card.copy(isFaceUp = false, isMismatchShaking = false)
                        } else {
                            card
                        }
                    },
                    phase = GamePhase.PLAYING,
                )
            }
        }
    }

    fun useHint() {
        val current = _gameState.value
        if (current.phase != GamePhase.PLAYING) return

        val unmatchedCards = current.cards.filter { !it.isMatched }
        if (unmatchedCards.size < 2) return

        // If the child already flipped one card, highlight its matching twin!
        val activeFirstId = firstSelectedCardId
        val activeFirstCard = unmatchedCards.firstOrNull { it.instanceId == activeFirstId }

        val targetPair: List<MemoryCard> = if (activeFirstCard != null) {
            unmatchedCards.filter { it.character == activeFirstCard.character }
        } else {
            val chosenChar = unmatchedCards.map { it.character }.distinct().random()
            unmatchedCards.filter { it.character == chosenChar }
        }

        if (targetPair.size < 2) return
        val hintIds = targetPair.map { it.instanceId }.toSet()

        soundEngine.playHint()
        _gameState.update { state ->
            state.copy(
                cards = state.cards.map { card ->
                    if (card.instanceId in hintIds) {
                        card.copy(isFaceUp = true, isHintHighlighted = true)
                    } else {
                        card
                    }
                },
                phase = GamePhase.HINT_PEEKING,
                hintsUsed = state.hintsUsed + 1,
            )
        }

        hintJob?.cancel()
        hintJob = viewModelScope.launch {
            delay(1400L)
            _gameState.update { state ->
                state.copy(
                    cards = state.cards.map { card ->
                        if (card.instanceId in hintIds) {
                            val keepOpen = (card.instanceId == activeFirstId)
                            card.copy(isFaceUp = keepOpen, isHintHighlighted = false)
                        } else {
                            card
                        }
                    },
                    phase = GamePhase.PLAYING,
                )
            }
        }
    }

    fun cancelBoardJobs() {
        previewJob?.cancel()
        resolutionJob?.cancel()
        hintJob?.cancel()
        sparkleClearJob?.cancel()
    }

    override fun onCleared() {
        cancelBoardJobs()
        soundEngine.release()
        super.onCleared()
    }
}
