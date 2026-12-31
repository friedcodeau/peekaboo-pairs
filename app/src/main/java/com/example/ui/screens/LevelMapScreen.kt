package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.LevelSpec
import com.example.model.LevelsCatalog
import com.example.model.ProgressSnapshot
import com.example.model.WorldTheme
import com.example.ui.components.SoundToggleButton
import com.example.ui.components.StarCounterPill
import com.example.ui.components.StarRow
import com.example.ui.components.StorybookBackgroundBubbles
import com.example.ui.components.ToyboxIconButton
import com.example.ui.theme.DeepCocoaInk
import com.example.ui.theme.SoftCloudWhite
import com.example.ui.theme.SunnyMarigold
import com.example.ui.theme.WarmMutedInk
import kotlinx.coroutines.delay

@Composable
fun LevelMapScreen(
    world: WorldTheme,
    progress: ProgressSnapshot,
    onBack: () -> Unit,
    onSelectLevel: (Int) -> Unit,
    onLockedLevelTap: () -> Unit,
    onToggleSound: () -> Unit,
) {
    val palette = world.palette
    val worldLevels = remember(world) { LevelsCatalog.levelsForWorld(world) }
    val highestUnlocked = progress.highestUnlockedLevel
    var lockedHintTarget by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(lockedHintTarget) {
        if (lockedHintTarget != null) {
            delay(2_200L)
            lockedHintTarget = null
        }
    }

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

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            contentAlignment = Alignment.TopCenter,
        ) {
            val columns = if (maxWidth >= 760.dp) 4 else 2

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 920.dp),
            ) {
                // Top navigation bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    ToyboxIconButton(
                        icon = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        onClick = onBack,
                        modifier = Modifier.testTag("level_map_back_button"),
                    )

                    Text(
                        text = stringResource(world.titleRes),
                        style = MaterialTheme.typography.headlineMedium,
                        color = DeepCocoaInk,
                        modifier = Modifier.weight(1f),
                    )

                    StarCounterPill(
                        earned = progress.starsForWorld(world),
                        total = LevelsCatalog.MAX_STARS_PER_WORLD,
                        containerColor = palette.badgeContainer,
                        contentColor = palette.badgeContent,
                    )

                    SoundToggleButton(
                        isSoundEnabled = progress.isSoundEnabled,
                        onToggle = onToggleSound,
                    )
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(columns),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 4.dp, bottom = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    item(span = { GridItemSpan(columns) }) {
                        WorldMiniBanner(world = world)
                    }

                    item(span = { GridItemSpan(columns) }) {
                        Text(
                            text = stringResource(R.string.level_map_choose_level),
                            style = MaterialTheme.typography.titleLarge,
                            color = DeepCocoaInk,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }

                    items(worldLevels, key = { it.levelNumber }) { spec ->
                        val isUnlocked = progress.isLevelUnlocked(spec.levelNumber)
                        val isFrontier = spec.levelNumber == highestUnlocked
                        val stars = progress.bestStars(spec.levelNumber)

                        LevelStoneCard(
                            world = world,
                            spec = spec,
                            isUnlocked = isUnlocked,
                            isFrontier = isFrontier,
                            starsEarned = stars,
                            onClick = {
                                if (isUnlocked) {
                                    onSelectLevel(spec.levelNumber)
                                } else {
                                    onLockedLevelTap()
                                    lockedHintTarget = (spec.levelNumber - 1).coerceAtLeast(1)
                                }
                            },
                        )
                    }
                }
            }

            // Friendly bottom pill when tapping a locked stepping stone
            AnimatedVisibility(
                visible = lockedHintTarget != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 20.dp),
            ) {
                val reqLevel = lockedHintTarget ?: 1
                Surface(
                    shape = RoundedCornerShape(50),
                    color = DeepCocoaInk,
                    shadowElevation = 6.dp,
                ) {
                    Text(
                        text = stringResource(R.string.level_locked_hint, reqLevel),
                        style = MaterialTheme.typography.labelLarge,
                        color = SoftCloudWhite,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun WorldMiniBanner(world: WorldTheme) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(world.bannerRes) else null
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(2.6f)
            .clip(RoundedCornerShape(24.dp))
            .border(
                width = 2.dp,
                color = world.palette.primaryAccent.copy(alpha = 0.35f),
                shape = RoundedCornerShape(24.dp),
            ),
    ) {
        AsyncImage(
            model = world.bannerRes,
            contentDescription = stringResource(world.titleRes),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Composable
private fun LevelStoneCard(
    world: WorldTheme,
    spec: LevelSpec,
    isUnlocked: Boolean,
    isFrontier: Boolean,
    starsEarned: Int,
    onClick: () -> Unit,
) {
    val palette = world.palette
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "stone_press_scale",
    )

    val pulseTransition = rememberInfiniteTransition(label = "frontier_pulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isFrontier) 1.035f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "frontier_pulse_scale",
    )

    val shape = RoundedCornerShape(24.dp)
    val bgColor = when {
        !isUnlocked -> Color(0xFFF3EFF7)
        isFrontier -> SoftCloudWhite
        else -> palette.cardFaceTint
    }
    val shadowColor = when {
        !isUnlocked -> Color(0xFFDCD5E6)
        isFrontier -> palette.primaryAccent
        else -> palette.primaryShadow.copy(alpha = 0.32f)
    }
    val borderColor = when {
        !isUnlocked -> Color(0xFFE3DCEB)
        isFrontier -> palette.primaryAccent
        else -> palette.primaryAccent.copy(alpha = 0.35f)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(pressScale * pulseScale)
            .clip(shape)
            .background(shadowColor)
            .padding(bottom = 5.dp)
            .clip(shape)
            .background(bgColor)
            .border(width = if (isFrontier) 3.dp else 2.dp, color = borderColor, shape = shape)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = palette.primaryAccent),
                role = Role.Button,
                onClick = onClick,
            )
            .padding(vertical = 16.dp, horizontal = 12.dp)
            .testTag("level_stone_${spec.levelNumber}"),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            !isUnlocked -> Color(0xFFE2DBE9)
                            spec.isGrandFinale -> SunnyMarigold
                            else -> palette.primaryAccent
                        }
                    ),
                contentAlignment = Alignment.Center,
            ) {
                if (!isUnlocked) {
                    Icon(
                        imageVector = Icons.Rounded.Lock,
                        contentDescription = stringResource(R.string.cd_locked_level),
                        tint = Color(0xFF8C7FA0),
                        modifier = Modifier.size(26.dp),
                    )
                } else if (spec.isGrandFinale) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = stringResource(R.string.level_grand_finale),
                        tint = DeepCocoaInk,
                        modifier = Modifier.size(30.dp),
                    )
                } else {
                    Text(
                        text = spec.levelNumber.toString(),
                        style = MaterialTheme.typography.headlineMedium,
                        color = SoftCloudWhite,
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (spec.isGrandFinale) {
                        stringResource(R.string.level_grand_finale)
                    } else {
                        stringResource(R.string.level_label_format, spec.levelNumber)
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isUnlocked) DeepCocoaInk else WarmMutedInk,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isUnlocked) palette.badgeContainer else Color(0xFFE8E2F0),
                ) {
                    Text(
                        text = stringResource(R.string.level_cards_count_format, spec.totalCards),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isUnlocked) palette.badgeContent else WarmMutedInk,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                    )
                }
            }

            StarRow(
                earnedStars = if (isUnlocked) starsEarned else 0,
                starSize = 22.dp,
            )
        }
    }
}
