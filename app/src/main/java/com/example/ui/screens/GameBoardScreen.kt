package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.GamePhase
import com.example.model.GameUiState
import com.example.model.LevelsCatalog
import com.example.model.MemoryCard
import com.example.model.WorldTheme
import com.example.ui.art.CardBackPattern
import com.example.ui.art.CardIllustration
import com.example.ui.art.buildStarPath
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.SoundToggleButton
import com.example.ui.components.StarRow
import com.example.ui.components.StorybookBackgroundBubbles
import com.example.ui.components.ToyboxButton
import com.example.ui.components.ToyboxIconButton
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.BerryCoralShadow
import com.example.ui.theme.DeepCocoaInk
import com.example.ui.theme.GoldenStarShadow
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.MeadowMintShadow
import com.example.ui.theme.SoftCloudWhite
import com.example.ui.theme.SunnyMarigold
import com.example.ui.theme.WarmMutedInk
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun GameBoardScreen(
    gameState: GameUiState,
    isSoundEnabled: Boolean,
    onBack: () -> Unit,
    onRestart: () -> Unit,
    onToggleSound: () -> Unit,
    onSkipPreview: () -> Unit,
    onHintClick: () -> Unit,
    onCardTap: (Int) -> Unit,
    onNextLevel: () -> Unit,
    onChooseWorlds: () -> Unit,
) {
    val palette = gameState.world.palette

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(palette.backgroundTop, palette.backgroundBottom)
                )
            ),
    ) {
        StorybookBackgroundBubbles(accentColor = palette.primaryAccent)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Top Game HUD
            GameTopBar(
                gameState = gameState,
                isSoundEnabled = isSoundEnabled,
                onBack = onBack,
                onRestart = onRestart,
                onToggleSound = onToggleSound,
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Preview countdown bar OR Friendly Hint & Status strip
            GameStatusRibbon(
                gameState = gameState,
                onSkipPreview = onSkipPreview,
                onHintClick = onHintClick,
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Adaptive Non-Scrolling Memory Card Grid
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 880.dp),
                contentAlignment = Alignment.Center,
            ) {
                AdaptiveMemoryGrid(
                    world = gameState.world,
                    cards = gameState.cards,
                    justMatchedIds = gameState.justMatchedIds,
                    canTapCards = gameState.phase == GamePhase.PLAYING,
                    onCardTap = onCardTap,
                )
            }
        }

        // Joyful Level-Complete Celebration Overlay with Confetti
        AnimatedVisibility(
            visible = gameState.phase == GamePhase.LEVEL_COMPLETE,
            enter = fadeIn(tween(260)),
            exit = fadeOut(tween(180)),
        ) {
            VictoryOverlay(
                gameState = gameState,
                onNextLevel = onNextLevel,
                onReplay = onRestart,
                onBackToMap = onBack,
                onChooseWorlds = onChooseWorlds,
            )
        }
    }
}

@Composable
private fun GameTopBar(
    gameState: GameUiState,
    isSoundEnabled: Boolean,
    onBack: () -> Unit,
    onRestart: () -> Unit,
    onToggleSound: () -> Unit,
) {
    val palette = gameState.world.palette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 880.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ToyboxIconButton(
            icon = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = stringResource(R.string.cd_back),
            onClick = onBack,
            modifier = Modifier.testTag("game_back_button"),
        )

        // Level + Pairs Progress Pill
        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(22.dp),
            color = SoftCloudWhite.copy(alpha = 0.94f),
            shadowElevation = 2.dp,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(R.string.level_label_format, gameState.levelSpec.levelNumber),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.primaryAccent,
                    maxLines = 1,
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = palette.badgeContainer,
                ) {
                    Text(
                        text = stringResource(
                            R.string.game_pairs_format,
                            gameState.matchedPairs,
                            gameState.levelSpec.pairCount,
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.badgeContent,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }
        }

        ToyboxIconButton(
            icon = Icons.Rounded.Refresh,
            contentDescription = stringResource(R.string.cd_restart),
            onClick = onRestart,
            modifier = Modifier.testTag("game_restart_button"),
        )

        SoundToggleButton(
            isSoundEnabled = isSoundEnabled,
            onToggle = onToggleSound,
        )
    }
}

@Composable
private fun GameStatusRibbon(
    gameState: GameUiState,
    onSkipPreview: () -> Unit,
    onHintClick: () -> Unit,
) {
    val palette = gameState.world.palette

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 880.dp),
    ) {
        AnimatedContent(
            targetState = gameState.phase == GamePhase.PREVIEWING,
            label = "status_ribbon_mode",
        ) { isPreviewing ->
            if (isPreviewing) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = SoftCloudWhite.copy(alpha = 0.95f),
                    shadowElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    tint = palette.primaryAccent,
                                    modifier = Modifier.size(20.dp),
                                )
                                Text(
                                    text = stringResource(R.string.game_preview_prompt),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DeepCocoaInk,
                                )
                            }
                            // Animated smooth countdown bar
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(palette.badgeContainer),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(gameState.previewProgress.coerceIn(0f, 1f))
                                        .clip(RoundedCornerShape(50))
                                        .background(palette.primaryAccent),
                                )
                            }
                        }

                        ToyboxButton(
                            text = stringResource(R.string.game_ready_button),
                            icon = Icons.Rounded.Check,
                            onClick = onSkipPreview,
                            containerColor = MeadowMint,
                            shadowColor = MeadowMintShadow,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier.testTag("ready_button"),
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = SoftCloudWhite.copy(alpha = 0.88f),
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = stringResource(
                                if (gameState.phase == GamePhase.HINT_PEEKING) {
                                    R.string.game_hint_active
                                } else {
                                    R.string.game_play_prompt
                                }
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepCocoaInk,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    ToyboxButton(
                        text = stringResource(R.string.game_hint_button),
                        icon = Icons.Rounded.AutoAwesome,
                        onClick = onHintClick,
                        enabled = gameState.phase == GamePhase.PLAYING,
                        containerColor = SunnyMarigold,
                        shadowColor = GoldenStarShadow,
                        contentColor = DeepCocoaInk,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                        modifier = Modifier
                            .testTag("hint_button")
                            .semantics {
                                // Preserves accessibility clarity alongside visible text
                            },
                    )
                }
            }
        }
    }
}

/**
 * Splits cards into balanced, symmetrical rows tailored to both portrait phones and wide tablets,
 * computing exact tile dimensions from container bounds so all cards fit on screen without scrolling.
 */
@Composable
private fun AdaptiveMemoryGrid(
    world: WorldTheme,
    cards: List<MemoryCard>,
    justMatchedIds: Set<Int>,
    canTapCards: Boolean,
    onCardTap: (Int) -> Unit,
) {
    if (cards.isEmpty()) return

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        val isLandscape = maxWidth > maxHeight * 1.15f
        val rowSizes = remember(cards.size, isLandscape) {
            computeSymmetricalRows(cards.size, isLandscape)
        }
        val maxCols = rowSizes.maxOrNull() ?: 2
        val rowCount = rowSizes.size
        val spacing = if (cards.size >= 16) 8.dp else 11.dp

        val availW = (maxWidth - spacing * (maxCols - 1)).coerceAtLeast(100.dp)
        val availH = (maxHeight - spacing * (rowCount - 1)).coerceAtLeast(100.dp)

        // Ideal card aspect ratio: slightly taller than wide (width / height ~ 0.86)
        val targetAspect = 0.88f
        val maxCardW = availW / maxCols
        val maxCardH = availH / rowCount

        val (cardW, cardH) = if (maxCardW / targetAspect <= maxCardH) {
            val w = minOf(maxCardW, 152.dp)
            val h = minOf(w / targetAspect, maxCardH)
            w to h
        } else {
            val h = minOf(maxCardH, 174.dp)
            val w = minOf(h * targetAspect, maxCardW)
            w to h
        }

        val showLabels = cardH >= 104.dp && cardW >= 82.dp

        Column(
            verticalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            var cursor = 0
            for (countInRow in rowSizes) {
                val rowCards = cards.subList(cursor, min(cursor + countInRow, cards.size))
                cursor += countInRow

                Row(
                    horizontalArrangement = Arrangement.spacedBy(spacing, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    for (card in rowCards) {
                        MemoryTileCard(
                            world = world,
                            card = card,
                            isJustMatched = card.instanceId in justMatchedIds,
                            canTap = canTapCards,
                            showLabel = showLabels,
                            cardWidth = cardW,
                            cardHeight = cardH,
                            onTap = { onCardTap(card.instanceId) },
                        )
                    }
                }
            }
        }
    }
}

private fun computeSymmetricalRows(totalCards: Int, isLandscape: Boolean): List<Int> {
    return if (isLandscape) {
        when (totalCards) {
            4 -> listOf(2, 2)
            6 -> listOf(3, 3)
            8 -> listOf(4, 4)
            10 -> listOf(5, 5)
            12 -> listOf(4, 4, 4)
            14 -> listOf(5, 4, 5)
            16 -> listOf(4, 4, 4, 4)
            18 -> listOf(6, 6, 6)
            20 -> listOf(5, 5, 5, 5)
            else -> List((totalCards + 3) / 4) { 4 }
        }
    } else {
        when (totalCards) {
            4 -> listOf(2, 2)
            6 -> listOf(2, 2, 2)
            8 -> listOf(2, 2, 2, 2)
            10 -> listOf(3, 4, 3)
            12 -> listOf(3, 3, 3, 3)
            14 -> listOf(3, 4, 4, 3)
            16 -> listOf(4, 4, 4, 4)
            18 -> listOf(3, 4, 4, 4, 3)
            20 -> listOf(4, 4, 4, 4, 4)
            else -> List((totalCards + 3) / 4) { 4 }
        }
    }
}

@Composable
private fun MemoryTileCard(
    world: WorldTheme,
    card: MemoryCard,
    isJustMatched: Boolean,
    canTap: Boolean,
    showLabel: Boolean,
    cardWidth: Dp,
    cardHeight: Dp,
    onTap: () -> Unit,
) {
    val palette = world.palette
    val density = LocalDensity.current.density

    val rotation by animateFloatAsState(
        targetValue = if (card.isFaceUp || card.isMatched) 180f else 0f,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "card_flip_${card.instanceId}",
    )

    val matchPopScale by animateFloatAsState(
        targetValue = when {
            isJustMatched -> 1.09f
            card.isHintHighlighted -> 1.06f
            card.isMatched -> 0.97f
            else -> 1f
        },
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "card_pop_${card.instanceId}",
    )

    // Gentle side-to-side wiggle on mismatch
    val shakeOffset = remember(card.instanceId) { Animatable(0f) }
    LaunchedEffect(card.isMismatchShaking) {
        if (card.isMismatchShaking) {
            for (delta in listOf(-10f, 10f, -7f, 7f, -3f, 0f)) {
                shakeOffset.animateTo(delta, animationSpec = tween(55))
            }
        } else {
            shakeOffset.snapTo(0f)
        }
    }

    val shape = RoundedCornerShape(if (cardWidth < 80.dp) 16.dp else 22.dp)
    val showingFront = rotation >= 90f

    val cardCd = when {
        card.isMatched -> stringResource(R.string.cd_card_matched_format, card.character.displayName)
        card.isFaceUp -> stringResource(R.string.cd_card_revealed_format, card.character.displayName)
        else -> stringResource(R.string.cd_card_hidden)
    }

    Box(
        modifier = Modifier
            .size(width = cardWidth.coerceAtLeast(48.dp), height = cardHeight.coerceAtLeast(48.dp))
            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
            .scale(matchPopScale)
            .semantics { contentDescription = cardCd }
            .testTag("memory_card_${card.instanceId}"),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 12f * density
                }
                .clip(shape)
                .clickable(
                    enabled = canTap && !card.isFaceUp && !card.isMatched,
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(color = Color.White),
                    role = Role.Button,
                    onClick = onTap,
                ),
        ) {
            if (!showingFront) {
                // Card Back
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(palette.primaryShadow)
                        .padding(bottom = 4.dp)
                        .clip(shape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(palette.cardBackStart, palette.cardBackEnd)
                            )
                        )
                        .border(2.5.dp, Color.White.copy(alpha = 0.72f), shape),
                ) {
                    CardBackPattern(world = world)
                }
            } else {
                // Card Front (un-mirrored!)
                val borderColor = when {
                    card.isHintHighlighted -> SunnyMarigold
                    card.isMatched -> MeadowMint
                    else -> palette.primaryAccent.copy(alpha = 0.35f)
                }
                val borderWidth = if (card.isMatched || card.isHintHighlighted) 3.5.dp else 2.dp
                val bottomShadow = when {
                    card.isHintHighlighted -> GoldenStarShadow
                    card.isMatched -> MeadowMintShadow.copy(alpha = 0.45f)
                    else -> Color(0xFFDDD4C6)
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer { rotationY = 180f }
                        .background(bottomShadow)
                        .padding(bottom = 4.dp)
                        .clip(shape)
                        .background(card.character.tileTint)
                        .border(borderWidth, borderColor, shape)
                        .padding(horizontal = 6.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        CardIllustration(
                            character = card.character,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                        )
                        if (showLabel) {
                            Text(
                                text = card.character.displayName,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                color = DeepCocoaInk,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }

        // Sparkling star burst overlay when freshly matched
        if (isJustMatched) {
            MatchSparkleBurst(modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
private fun MatchSparkleBurst(modifier: Modifier = Modifier) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing))
    }

    Canvas(modifier = modifier) {
        val p = progress.value
        val alpha = (1f - p).coerceIn(0f, 1f)
        val cx = size.width / 2f
        val cy = size.height / 2f
        val maxR = minOf(size.width, size.height) * 0.54f
        val starColors = listOf(SunnyMarigold, BerryCoral, MeadowMint, Color(0xFF4CC9F0))
        val count = 8
        for (i in 0 until count) {
            val angle = (2.0 * PI * i) / count + 0.3
            val dist = maxR * (0.35f + p * 0.70f)
            val sx = cx + (cos(angle) * dist).toFloat()
            val sy = cy + (sin(angle) * dist).toFloat()
            val r = minOf(size.width, size.height) * 0.10f * (1f - p * 0.45f)
            drawPath(
                path = buildStarPath(sx, sy, r, r * 0.46f, 5),
                color = starColors[i % starColors.size].copy(alpha = alpha),
            )
        }
    }
}

@Composable
private fun VictoryOverlay(
    gameState: GameUiState,
    onNextLevel: () -> Unit,
    onReplay: () -> Unit,
    onBackToMap: () -> Unit,
    onChooseWorlds: () -> Unit,
) {
    val palette = gameState.world.palette
    val isFinalLevel = gameState.levelSpec.levelNumber >= LevelsCatalog.TOTAL_LEVELS
    val newlyUnlockedWorld = LevelsCatalog.nextWorldIfUnlockedBy(gameState.levelSpec.levelNumber)

    val titleText = when {
        isFinalLevel -> stringResource(R.string.victory_grand_champion)
        gameState.earnedStars >= 3 -> stringResource(R.string.victory_title_3_stars)
        gameState.earnedStars == 2 -> stringResource(R.string.victory_title_2_stars)
        else -> stringResource(R.string.victory_title_1_star)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepCocoaInk.copy(alpha = 0.48f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {},
            ),
        contentAlignment = Alignment.Center,
    ) {
        ConfettiOverlay()

        AnimatedVisibility(
            visible = true,
            enter = scaleIn(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                )
            ),
        ) {
            Surface(
                modifier = Modifier
                    .padding(24.dp)
                    .widthIn(max = 390.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                color = SoftCloudWhite,
                shadowElevation = 12.dp,
            ) {
                Column(
                    modifier = Modifier
                        .border(4.dp, SunnyMarigold, RoundedCornerShape(32.dp))
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    StarRow(
                        earnedStars = gameState.earnedStars,
                        starSize = 52.dp,
                        animatePop = true,
                    )

                    Text(
                        text = titleText,
                        style = MaterialTheme.typography.displayMedium,
                        color = DeepCocoaInk,
                        textAlign = TextAlign.Center,
                    )

                    Text(
                        text = stringResource(R.string.victory_subtitle_format, gameState.levelSpec.pairCount),
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmMutedInk,
                        textAlign = TextAlign.Center,
                    )

                    if (newlyUnlockedWorld != null) {
                        val nextWorldName = stringResource(newlyUnlockedWorld.titleRes)
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = newlyUnlockedWorld.palette.badgeContainer,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = newlyUnlockedWorld.palette.primaryAccent,
                                    modifier = Modifier.size(18.dp),
                                )
                                Text(
                                    text = stringResource(
                                        R.string.victory_world_unlocked_format,
                                        nextWorldName,
                                    ),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = newlyUnlockedWorld.palette.badgeContent,
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    if (!isFinalLevel) {
                        val nextButtonText = if (newlyUnlockedWorld != null) {
                            stringResource(
                                R.string.victory_next_world_format,
                                stringResource(newlyUnlockedWorld.titleRes),
                            )
                        } else {
                            stringResource(R.string.victory_next_level)
                        }
                        val nextContainer = newlyUnlockedWorld?.palette?.primaryAccent ?: palette.primaryAccent
                        val nextShadow = newlyUnlockedWorld?.palette?.primaryShadow ?: palette.primaryShadow

                        ToyboxButton(
                            text = nextButtonText,
                            icon = Icons.AutoMirrored.Rounded.ArrowForward,
                            onClick = onNextLevel,
                            containerColor = nextContainer,
                            shadowColor = nextShadow,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("victory_next_button"),
                        )
                    } else {
                        ToyboxButton(
                            text = stringResource(R.string.victory_choose_world),
                            icon = Icons.Rounded.GridView,
                            onClick = onChooseWorlds,
                            containerColor = BerryCoral,
                            shadowColor = BerryCoralShadow,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("victory_next_button"),
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        ToyboxButton(
                            text = stringResource(R.string.victory_replay),
                            icon = Icons.Rounded.Refresh,
                            onClick = onReplay,
                            containerColor = SunnyMarigold,
                            shadowColor = GoldenStarShadow,
                            contentColor = DeepCocoaInk,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("victory_replay_button"),
                        )

                        ToyboxButton(
                            text = stringResource(R.string.victory_level_map),
                            icon = Icons.Rounded.GridView,
                            onClick = onBackToMap,
                            containerColor = Color(0xFFECE6F5),
                            shadowColor = Color(0xFFD0C5E3),
                            contentColor = DeepCocoaInk,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("victory_map_button"),
                        )
                    }
                }
            }
        }
    }
}
