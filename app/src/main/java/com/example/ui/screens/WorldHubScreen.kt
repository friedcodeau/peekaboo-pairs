package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Star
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
import androidx.compose.ui.draw.alpha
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
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.LevelsCatalog
import com.example.model.ProgressSnapshot
import com.example.model.WorldTheme
import com.example.ui.components.SoundToggleButton
import com.example.ui.components.StarCounterPill
import com.example.ui.components.StorybookBackgroundBubbles
import com.example.ui.theme.DeepCocoaInk
import com.example.ui.theme.MeadowMint
import com.example.ui.theme.SoftCloudWhite
import com.example.ui.theme.SunnyMarigold
import com.example.ui.theme.WarmCreamSky
import com.example.ui.theme.WarmMutedInk
import kotlinx.coroutines.delay

@Composable
fun WorldHubScreen(
    progress: ProgressSnapshot,
    onSelectWorld: (WorldTheme) -> Unit,
    onLockedWorldTap: () -> Unit,
    onToggleSound: () -> Unit,
) {
    var lockedHintLevel by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(lockedHintLevel) {
        if (lockedHintLevel != null) {
            delay(2_200L)
            lockedHintLevel = null
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(WarmCreamSky, Color(0xFFFFF3DA))
                )
            ),
    ) {
        StorybookBackgroundBubbles(accentColor = SunnyMarigold)

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            contentAlignment = Alignment.TopCenter,
        ) {
            val columns = if (maxWidth >= 600.dp) 2 else 1

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 920.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                item(span = { GridItemSpan(columns) }) {
                    HubHeader(
                        progress = progress,
                        onToggleSound = onToggleSound,
                    )
                }

                items(WorldTheme.entries, key = { it.id }) { world ->
                    val isUnlocked = progress.isWorldUnlocked(world)
                    WorldThemeCard(
                        world = world,
                        earnedStars = progress.starsForWorld(world),
                        maxStars = LevelsCatalog.MAX_STARS_PER_WORLD,
                        isUnlocked = isUnlocked,
                        onClick = {
                            if (isUnlocked) {
                                onSelectWorld(world)
                            } else {
                                onLockedWorldTap()
                                lockedHintLevel = (world.startLevel - 1).coerceAtLeast(1)
                            }
                        },
                    )
                }

                item(span = { GridItemSpan(columns) }) {
                    KidSafeFooterBadge()
                }
            }

            AnimatedVisibility(
                visible = lockedHintLevel != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 20.dp),
            ) {
                val reqLevel = lockedHintLevel ?: 1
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
private fun HubHeader(
    progress: ProgressSnapshot,
    onToggleSound: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 6.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayMedium,
                    color = DeepCocoaInk,
                )
                Text(
                    text = stringResource(R.string.hub_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmMutedInk,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StarCounterPill(
                    earned = progress.totalStars(),
                    total = progress.maxTotalStars(),
                )
                SoundToggleButton(
                    isSoundEnabled = progress.isSoundEnabled,
                    onToggle = onToggleSound,
                )
            }
        }
    }
}

@Composable
private fun WorldThemeCard(
    world: WorldTheme,
    earnedStars: Int,
    maxStars: Int,
    isUnlocked: Boolean,
    onClick: () -> Unit,
) {
    val palette = world.palette
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "world_card_scale",
    )
    val shape = RoundedCornerShape(28.dp)
    val previewPainter = if (LocalInspectionMode.current) painterResource(world.bannerRes) else null

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clip(shape)
            .background(
                if (isUnlocked) palette.primaryShadow.copy(alpha = 0.28f) else Color(0xFFD9D2E3)
            )
            .padding(bottom = 5.dp)
            .clip(shape)
            .background(SoftCloudWhite)
            .border(
                width = 2.5.dp,
                color = if (isUnlocked) palette.primaryAccent.copy(alpha = 0.35f) else Color(0xFFE1DBE9),
                shape = shape,
            )
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = palette.primaryAccent),
                role = Role.Button,
                onClick = onClick,
            )
            .testTag("world_card_${world.id}"),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(palette.backgroundTop),
            ) {
                AsyncImage(
                    model = world.bannerRes,
                    contentDescription = stringResource(world.titleRes),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .alpha(if (isUnlocked) 1f else 0.58f),
                )

                // Level range pill in top-left of banner
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    shape = RoundedCornerShape(50),
                    color = if (isUnlocked) palette.primaryAccent else Color(0xFF6B5B7B),
                    shadowElevation = 2.dp,
                ) {
                    Text(
                        text = stringResource(
                            R.string.world_levels_range_format,
                            world.startLevel,
                            world.endLevel,
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftCloudWhite,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }

                // Star pill overlay in top-right of banner
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(50),
                    color = SoftCloudWhite.copy(alpha = 0.94f),
                    shadowElevation = 2.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = SunnyMarigold,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = stringResource(R.string.stars_total_format, earnedStars, maxStars),
                            style = MaterialTheme.typography.labelMedium,
                            color = DeepCocoaInk,
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (isUnlocked) palette.cardFaceTint else Color(0xFFF6F3FA))
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(world.titleRes),
                        style = MaterialTheme.typography.headlineSmall,
                        color = if (isUnlocked) DeepCocoaInk else WarmMutedInk,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(world.subtitleRes),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmMutedInk,
                    )
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(if (isUnlocked) palette.primaryAccent else Color(0xFFE0D9EC)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = if (isUnlocked) {
                            Icons.AutoMirrored.Rounded.ArrowForward
                        } else {
                            Icons.Rounded.Lock
                        },
                        contentDescription = if (isUnlocked) null else stringResource(R.string.cd_locked_level),
                        tint = if (isUnlocked) SoftCloudWhite else Color(0xFF7B6F8C),
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun KidSafeFooterBadge() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            shape = RoundedCornerShape(50),
            color = SoftCloudWhite.copy(alpha = 0.85f),
            border = androidx.compose.foundation.BorderStroke(1.5.dp, MeadowMint.copy(alpha = 0.4f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = null,
                    tint = MeadowMint,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = stringResource(R.string.hub_kid_safe_badge),
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmMutedInk,
                )
            }
        }
    }
}
