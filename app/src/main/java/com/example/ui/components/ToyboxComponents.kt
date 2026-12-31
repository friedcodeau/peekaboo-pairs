package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarOutline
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.BerryCoral
import com.example.ui.theme.BerryCoralShadow
import com.example.ui.theme.DeepCocoaInk
import com.example.ui.theme.GoldenStarShadow
import com.example.ui.theme.SoftCloudWhite
import com.example.ui.theme.SunnyMarigold
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * Chunky tactile 3D button with a bottom depth lip and playful spring bounce on tap.
 */
@Composable
fun ToyboxButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    containerColor: Color = BerryCoral,
    shadowColor: Color = BerryCoralShadow,
    contentColor: Color = SoftCloudWhite,
    enabled: Boolean = true,
    contentPadding: PaddingValues = PaddingValues(horizontal = 22.dp, vertical = 14.dp),
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "toybox_button_scale",
    )
    val shape = RoundedCornerShape(22.dp)
    val effectiveContainer = if (enabled) containerColor else containerColor.copy(alpha = 0.45f)
    val effectiveShadow = if (enabled) shadowColor else shadowColor.copy(alpha = 0.30f)

    Box(
        modifier = modifier
            .scale(scale)
            .defaultMinSize(minWidth = 56.dp, minHeight = 52.dp)
            .clip(shape)
            .background(effectiveShadow)
            .padding(bottom = 4.dp)
            .clip(shape)
            .background(effectiveContainer)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = Color.White),
                role = Role.Button,
                onClick = onClick,
            )
            .padding(contentPadding),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(22.dp),
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = contentColor,
            )
        }
    }
}

/**
 * Circular chunky icon button guaranteeing at least a 48dp x 48dp touch target.
 */
@Composable
fun ToyboxIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = SoftCloudWhite,
    shadowColor: Color = Color(0xFFE3D8C6),
    iconTint: Color = DeepCocoaInk,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.92f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "icon_btn_scale",
    )

    Box(
        modifier = modifier
            .scale(scale)
            .defaultMinSize(minWidth = 50.dp, minHeight = 50.dp)
            .clip(CircleShape)
            .background(shadowColor)
            .padding(bottom = 3.dp)
            .clip(CircleShape)
            .background(containerColor)
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(bounded = true),
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = iconTint,
            modifier = Modifier.size(24.dp),
        )
    }
}

@Composable
fun SoundToggleButton(
    isSoundEnabled: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ToyboxIconButton(
        icon = if (isSoundEnabled) Icons.AutoMirrored.Rounded.VolumeUp else Icons.AutoMirrored.Rounded.VolumeOff,
        contentDescription = stringResource(
            if (isSoundEnabled) R.string.cd_sound_on else R.string.cd_sound_off
        ),
        onClick = onToggle,
        containerColor = if (isSoundEnabled) Color(0xFFFFF4CC) else Color(0xFFF1EDF7),
        shadowColor = if (isSoundEnabled) Color(0xFFECC96A) else Color(0xFFD5CEE0),
        iconTint = if (isSoundEnabled) Color(0xFF9A5B00) else Color(0xFF7B6F8C),
        modifier = modifier.testTag("sound_toggle_button"),
    )
}

@Composable
fun StarRow(
    earnedStars: Int,
    modifier: Modifier = Modifier,
    starSize: Dp = 24.dp,
    animatePop: Boolean = false,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        for (i in 1..3) {
            val isEarned = i <= earnedStars
            val scaleAnim = remember(earnedStars, animatePop, i) { Animatable(if (animatePop && isEarned) 0.1f else 1f) }
            LaunchedEffect(earnedStars, animatePop) {
                if (animatePop && isEarned) {
                    delay((i - 1) * 160L)
                    scaleAnim.animateTo(
                        targetValue = 1f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioLowBouncy,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    )
                }
            }
            Box(
                modifier = Modifier.scale(scaleAnim.value),
                contentAlignment = Alignment.Center,
            ) {
                if (isEarned) {
                    Icon(
                        imageVector = Icons.Rounded.Star,
                        contentDescription = stringResource(R.string.cd_star_earned),
                        tint = SunnyMarigold,
                        modifier = Modifier.size(starSize),
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.StarOutline,
                        contentDescription = stringResource(R.string.cd_star_empty),
                        tint = GoldenStarShadow.copy(alpha = 0.35f),
                        modifier = Modifier.size(starSize),
                    )
                }
            }
        }
    }
}

@Composable
fun StarCounterPill(
    earned: Int,
    total: Int,
    modifier: Modifier = Modifier,
    containerColor: Color = Color(0xFFFFF3C4),
    contentColor: Color = Color(0xFF7A4B00),
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = containerColor,
        tonalElevation = 1.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = SunnyMarigold,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = stringResource(R.string.stars_total_format, earned, total),
                style = MaterialTheme.typography.titleSmall,
                color = contentColor,
            )
        }
    }
}

@Composable
fun StorybookBackgroundBubbles(
    accentColor: Color,
    modifier: Modifier = Modifier,
) {
    val infinite = rememberInfiniteTransition(label = "bg_drift")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "bg_drift_angle",
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val dy1 = sin(drift) * 14f
        val dy2 = cos(drift) * 18f
        drawCircle(
            color = accentColor.copy(alpha = 0.10f),
            radius = w * 0.28f,
            center = Offset(w * 0.08f, h * 0.14f + dy1),
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.50f),
            radius = w * 0.22f,
            center = Offset(w * 0.92f, h * 0.26f + dy2),
        )
        drawCircle(
            color = accentColor.copy(alpha = 0.08f),
            radius = w * 0.34f,
            center = Offset(w * 0.85f, h * 0.88f - dy1),
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.42f),
            radius = w * 0.20f,
            center = Offset(w * 0.14f, h * 0.78f - dy2),
        )
    }
}

private data class ConfettiPiece(
    val xFraction: Float,
    val startYOffset: Float,
    val speed: Float,
    val swayAmplitude: Float,
    val swayFreq: Float,
    val widthDp: Float,
    val heightDp: Float,
    val rotationSpeed: Float,
    val color: Color,
    val isCircle: Boolean,
)

@Composable
fun ConfettiOverlay(
    modifier: Modifier = Modifier,
) {
    val confettiColors = remember {
        listOf(
            Color(0xFFFF5D73),
            Color(0xFFFFB703),
            Color(0xFF2EC4B6),
            Color(0xFF4CC9F0),
            Color(0xFF8338EC),
            Color(0xFF70E000),
            Color(0xFFFF69B4),
        )
    }
    val pieces = remember {
        val rng = Random(42)
        List(56) {
            ConfettiPiece(
                xFraction = rng.nextFloat(),
                startYOffset = rng.nextFloat() * 0.9f,
                speed = 0.55f + rng.nextFloat() * 0.75f,
                swayAmplitude = 18f + rng.nextFloat() * 32f,
                swayFreq = 2f + rng.nextFloat() * 3f,
                widthDp = 8f + rng.nextFloat() * 7f,
                heightDp = 6f + rng.nextFloat() * 9f,
                rotationSpeed = (if (rng.nextBoolean()) 1f else -1f) * (120f + rng.nextFloat() * 220f),
                color = confettiColors[rng.nextInt(confettiColors.size)],
                isCircle = rng.nextFloat() < 0.28f,
            )
        }
    }

    val infinite = rememberInfiniteTransition(label = "confetti_loop")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "confetti_progress",
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        pieces.forEach { piece ->
            val yFrac = (piece.startYOffset + progress * piece.speed) % 1.15f - 0.1f
            val y = yFrac * h
            val x = piece.xFraction * w + sin((progress * piece.swayFreq + piece.startYOffset) * 2.0 * PI).toFloat() * piece.swayAmplitude
            val pw = piece.widthDp * density
            val ph = piece.heightDp * density
            val rot = progress * piece.rotationSpeed
            if (piece.isCircle) {
                drawCircle(color = piece.color, radius = pw * 0.48f, center = Offset(x, y))
            } else {
                rotate(degrees = rot, pivot = Offset(x, y)) {
                    drawRect(
                        color = piece.color,
                        topLeft = Offset(x - pw / 2f, y - ph / 2f),
                        size = Size(pw, ph),
                    )
                }
            }
        }
    }
}
