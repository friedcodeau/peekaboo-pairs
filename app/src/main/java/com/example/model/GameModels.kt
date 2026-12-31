package com.example.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.OceanPalette
import com.example.ui.theme.SafariPalette
import com.example.ui.theme.SpacePalette
import com.example.ui.theme.TreatsPalette
import com.example.ui.theme.WorldPalette

enum class CardCharacter(
    val displayName: String,
    val tileTint: Color,
) {
    // Sunny Safari (10 Animals)
    LION("Lion", Color(0xFFFFF3CC)),
    ELEPHANT("Elephant", Color(0xFFE3F2FD)),
    GIRAFFE("Giraffe", Color(0xFFFFF8D6)),
    PANDA("Panda", Color(0xFFE8F5E9)),
    FOX("Fox", Color(0xFFFFEBDC)),
    KOALA("Koala", Color(0xFFEDE7F6)),
    PENGUIN("Penguin", Color(0xFFE0F7FA)),
    FROG("Frog", Color(0xFFDCEDC8)),
    OWL("Owl", Color(0xFFF3E5F5)),
    BUNNY("Bunny", Color(0xFFFCE4EC)),

    // Splashy Ocean (10 Sea Friends)
    WHALE("Whale", Color(0xFFDCF2FF)),
    OCTOPUS("Octopus", Color(0xFFFCE4EC)),
    CLOWNFISH("Clownfish", Color(0xFFFFEBD6)),
    TURTLE("Sea Turtle", Color(0xFFE0F5E9)),
    STARFISH("Starfish", Color(0xFFFFF4CC)),
    JELLYFISH("Jellyfish", Color(0xFFF1E6FF)),
    CRAB("Crab", Color(0xFFFFE3E3)),
    SEAHORSE("Seahorse", Color(0xFFFFF0D9)),
    DOLPHIN("Dolphin", Color(0xFFE1F5FE)),
    SEAL("Seal", Color(0xFFECEFF1)),

    // Cosmic Zoom (10 Space Icons)
    ROCKET("Rocket", Color(0xFFFFE6E6)),
    PLANET("Planet", Color(0xFFE0F7FA)),
    MOON("Moon", Color(0xFFFFF8D6)),
    SHOOTING_STAR("Star", Color(0xFFFFF3C4)),
    ALIEN("Alien", Color(0xFFE8F8E2)),
    ASTRONAUT("Astronaut", Color(0xFFE8EAF6)),
    UFO("Spaceship", Color(0xFFF3E5F5)),
    COMET("Comet", Color(0xFFFFECE0)),
    SUN("Sun", Color(0xFFFFF0C2)),
    ROBOT("Robot", Color(0xFFE1F5FE)),

    // Yummy Land (10 Sweet Treats)
    CUPCAKE("Cupcake", Color(0xFFFFE8F1)),
    DONUT("Donut", Color(0xFFFFF0DB)),
    ICECREAM("Ice Cream", Color(0xFFE4F7FF)),
    WATERMELON("Watermelon", Color(0xFFE8F8E8)),
    COOKIE("Cookie", Color(0xFFFFF3E0)),
    LOLLIPOP("Lollipop", Color(0xFFF3E5F5)),
    PANCAKES("Pancakes", Color(0xFFFFF8D6)),
    PINEAPPLE("Pineapple", Color(0xFFFFF6CC)),
    CHERRY("Cherries", Color(0xFFFFE5E8)),
    MILKSHAKE("Milkshake", Color(0xFFFCE4EC)),
}

enum class WorldTheme(
    val id: String,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    @DrawableRes val bannerRes: Int,
    val startLevel: Int,
    val endLevel: Int,
    val palette: WorldPalette,
    val characters: List<CardCharacter>,
) {
    SAFARI(
        id = "safari",
        titleRes = R.string.world_safari_title,
        subtitleRes = R.string.world_safari_subtitle,
        bannerRes = R.drawable.img_world_safari_1798703190919,
        startLevel = 1,
        endLevel = 4,
        palette = SafariPalette,
        characters = listOf(
            CardCharacter.LION,
            CardCharacter.ELEPHANT,
            CardCharacter.GIRAFFE,
            CardCharacter.PANDA,
            CardCharacter.FOX,
            CardCharacter.KOALA,
            CardCharacter.PENGUIN,
            CardCharacter.FROG,
            CardCharacter.OWL,
            CardCharacter.BUNNY,
        ),
    ),
    OCEAN(
        id = "ocean",
        titleRes = R.string.world_ocean_title,
        subtitleRes = R.string.world_ocean_subtitle,
        bannerRes = R.drawable.img_world_ocean_1798703193558,
        startLevel = 5,
        endLevel = 8,
        palette = OceanPalette,
        characters = listOf(
            CardCharacter.WHALE,
            CardCharacter.OCTOPUS,
            CardCharacter.CLOWNFISH,
            CardCharacter.TURTLE,
            CardCharacter.STARFISH,
            CardCharacter.JELLYFISH,
            CardCharacter.CRAB,
            CardCharacter.SEAHORSE,
            CardCharacter.DOLPHIN,
            CardCharacter.SEAL,
        ),
    ),
    SPACE(
        id = "space",
        titleRes = R.string.world_space_title,
        subtitleRes = R.string.world_space_subtitle,
        bannerRes = R.drawable.img_world_space_1798703193117,
        startLevel = 9,
        endLevel = 12,
        palette = SpacePalette,
        characters = listOf(
            CardCharacter.ROCKET,
            CardCharacter.PLANET,
            CardCharacter.MOON,
            CardCharacter.SHOOTING_STAR,
            CardCharacter.ALIEN,
            CardCharacter.ASTRONAUT,
            CardCharacter.UFO,
            CardCharacter.COMET,
            CardCharacter.SUN,
            CardCharacter.ROBOT,
        ),
    ),
    TREATS(
        id = "treats",
        titleRes = R.string.world_treats_title,
        subtitleRes = R.string.world_treats_subtitle,
        bannerRes = R.drawable.img_world_treats_1798703194066,
        startLevel = 13,
        endLevel = 16,
        palette = TreatsPalette,
        characters = listOf(
            CardCharacter.CUPCAKE,
            CardCharacter.DONUT,
            CardCharacter.ICECREAM,
            CardCharacter.WATERMELON,
            CardCharacter.COOKIE,
            CardCharacter.LOLLIPOP,
            CardCharacter.PANCAKES,
            CardCharacter.PINEAPPLE,
            CardCharacter.CHERRY,
            CardCharacter.MILKSHAKE,
        ),
    );

    val levelRange: IntRange get() = startLevel..endLevel

    companion object {
        fun fromId(id: String?): WorldTheme =
            entries.firstOrNull { it.id == id } ?: SAFARI

        fun forLevel(levelNumber: Int): WorldTheme =
            entries.firstOrNull { levelNumber in it.levelRange } ?: SAFARI
    }
}

data class LevelSpec(
    val levelNumber: Int,
    val world: WorldTheme,
    val pairCount: Int,
    val previewDurationMs: Long,
    val isGrandFinale: Boolean = false,
) {
    val totalCards: Int get() = pairCount * 2

    fun calculateStars(moves: Int, hintsUsed: Int): Int {
        // Generous, encouraging scoring tailored for ages 4-8 (always at least 1 star!)
        val effectiveMoves = moves + (hintsUsed / 2)
        val threeStarLimit = pairCount + maxOf(2, pairCount / 2)
        val twoStarLimit = pairCount * 2 + 2
        return when {
            effectiveMoves <= threeStarLimit -> 3
            effectiveMoves <= twoStarLimit -> 2
            else -> 1
        }
    }
}

object LevelsCatalog {
    const val LEVELS_PER_WORLD = 4
    const val TOTAL_LEVELS = 16
    const val MAX_STARS_PER_WORLD = LEVELS_PER_WORLD * 3

    val levels: List<LevelSpec> = listOf(
        // World 1: Sunny Safari (Levels 1-4)
        LevelSpec(levelNumber = 1, world = WorldTheme.SAFARI, pairCount = 2, previewDurationMs = 2800L),  // 4 cards
        LevelSpec(levelNumber = 2, world = WorldTheme.SAFARI, pairCount = 3, previewDurationMs = 3200L),  // 6 cards
        LevelSpec(levelNumber = 3, world = WorldTheme.SAFARI, pairCount = 4, previewDurationMs = 3600L),  // 8 cards
        LevelSpec(levelNumber = 4, world = WorldTheme.SAFARI, pairCount = 5, previewDurationMs = 4000L),  // 10 cards

        // World 2: Splashy Ocean (Levels 5-8)
        LevelSpec(levelNumber = 5, world = WorldTheme.OCEAN, pairCount = 6, previewDurationMs = 4600L),   // 12 cards
        LevelSpec(levelNumber = 6, world = WorldTheme.OCEAN, pairCount = 6, previewDurationMs = 3800L),   // 12 cards
        LevelSpec(levelNumber = 7, world = WorldTheme.OCEAN, pairCount = 7, previewDurationMs = 5000L),   // 14 cards
        LevelSpec(levelNumber = 8, world = WorldTheme.OCEAN, pairCount = 7, previewDurationMs = 4200L),   // 14 cards

        // World 3: Cosmic Zoom (Levels 9-12)
        LevelSpec(levelNumber = 9, world = WorldTheme.SPACE, pairCount = 8, previewDurationMs = 5400L),   // 16 cards
        LevelSpec(levelNumber = 10, world = WorldTheme.SPACE, pairCount = 8, previewDurationMs = 4600L),  // 16 cards
        LevelSpec(levelNumber = 11, world = WorldTheme.SPACE, pairCount = 9, previewDurationMs = 5800L),  // 18 cards
        LevelSpec(levelNumber = 12, world = WorldTheme.SPACE, pairCount = 9, previewDurationMs = 5000L),  // 18 cards

        // World 4: Yummy Land (Levels 13-16)
        LevelSpec(levelNumber = 13, world = WorldTheme.TREATS, pairCount = 10, previewDurationMs = 6400L), // 20 cards
        LevelSpec(levelNumber = 14, world = WorldTheme.TREATS, pairCount = 10, previewDurationMs = 5600L), // 20 cards
        LevelSpec(levelNumber = 15, world = WorldTheme.TREATS, pairCount = 10, previewDurationMs = 4800L), // 20 cards
        LevelSpec(
            levelNumber = 16,
            world = WorldTheme.TREATS,
            pairCount = 10,
            previewDurationMs = 4200L,
            isGrandFinale = true,
        ), // 20 cards Grand Finale
    )

    fun forLevel(levelNumber: Int): LevelSpec =
        levels.firstOrNull { it.levelNumber == levelNumber } ?: levels.first()

    fun levelsForWorld(world: WorldTheme): List<LevelSpec> =
        levels.filter { it.world == world }

    fun nextWorldIfUnlockedBy(levelNumber: Int): WorldTheme? {
        val currentWorld = WorldTheme.forLevel(levelNumber)
        if (levelNumber != currentWorld.endLevel || levelNumber >= TOTAL_LEVELS) return null
        return WorldTheme.forLevel(levelNumber + 1)
    }
}

data class MemoryCard(
    val instanceId: Int,
    val character: CardCharacter,
    val isFaceUp: Boolean = false,
    val isMatched: Boolean = false,
    val isHintHighlighted: Boolean = false,
    val isMismatchShaking: Boolean = false,
)

enum class GamePhase {
    PREVIEWING,
    PLAYING,
    RESOLVING_MISMATCH,
    HINT_PEEKING,
    LEVEL_COMPLETE,
}

data class ProgressSnapshot(
    val highestUnlockedLevel: Int = 1,
    val starsByLevel: Map<Int, Int> = emptyMap(),
    val isSoundEnabled: Boolean = true,
) {
    fun isLevelUnlocked(levelNumber: Int): Boolean =
        levelNumber <= highestUnlockedLevel.coerceIn(1, LevelsCatalog.TOTAL_LEVELS)

    fun isWorldUnlocked(world: WorldTheme): Boolean =
        highestUnlockedLevel >= world.startLevel

    fun bestStars(levelNumber: Int): Int =
        (starsByLevel[levelNumber] ?: 0).coerceIn(0, 3)

    fun starsForWorld(world: WorldTheme): Int =
        world.levelRange.sumOf { bestStars(it) }

    fun totalStars(): Int =
        (1..LevelsCatalog.TOTAL_LEVELS).sumOf { bestStars(it) }

    fun maxTotalStars(): Int =
        LevelsCatalog.TOTAL_LEVELS * 3
}

data class GameUiState(
    val world: WorldTheme = WorldTheme.SAFARI,
    val levelSpec: LevelSpec = LevelsCatalog.levels.first(),
    val cards: List<MemoryCard> = emptyList(),
    val phase: GamePhase = GamePhase.PREVIEWING,
    val previewProgress: Float = 1f,
    val movesCount: Int = 0,
    val matchedPairs: Int = 0,
    val comboStreak: Int = 0,
    val hintsUsed: Int = 0,
    val earnedStars: Int = 0,
    val justMatchedIds: Set<Int> = emptySet(),
    val roundId: Int = 0,
)
