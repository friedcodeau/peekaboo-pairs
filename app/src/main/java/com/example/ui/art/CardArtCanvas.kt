package com.example.ui.art

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.model.CardCharacter
import com.example.model.WorldTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

val ArtInk = Color(0xFF2B213A)
val ArtBlush = Color(0xFFFF8FAB)

@Composable
fun CardIllustration(
    character: CardCharacter,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        when (character) {
            // Safari
            CardCharacter.LION -> drawLion()
            CardCharacter.ELEPHANT -> drawElephant()
            CardCharacter.GIRAFFE -> drawGiraffe()
            CardCharacter.PANDA -> drawPanda()
            CardCharacter.FOX -> drawFox()
            CardCharacter.KOALA -> drawKoala()
            CardCharacter.PENGUIN -> drawPenguin()
            CardCharacter.FROG -> drawFrog()
            CardCharacter.OWL -> drawOwl()
            CardCharacter.BUNNY -> drawBunny()
            // Ocean
            CardCharacter.WHALE -> drawWhale()
            CardCharacter.OCTOPUS -> drawOctopus()
            CardCharacter.CLOWNFISH -> drawClownfish()
            CardCharacter.TURTLE -> drawTurtle()
            CardCharacter.STARFISH -> drawStarfish()
            CardCharacter.JELLYFISH -> drawJellyfish()
            CardCharacter.CRAB -> drawCrab()
            CardCharacter.SEAHORSE -> drawSeahorse()
            CardCharacter.DOLPHIN -> drawDolphin()
            CardCharacter.SEAL -> drawSeal()
            // Space
            CardCharacter.ROCKET -> drawRocket()
            CardCharacter.PLANET -> drawPlanet()
            CardCharacter.MOON -> drawMoon()
            CardCharacter.SHOOTING_STAR -> drawShootingStar()
            CardCharacter.ALIEN -> drawAlien()
            CardCharacter.ASTRONAUT -> drawAstronaut()
            CardCharacter.UFO -> drawUfo()
            CardCharacter.COMET -> drawComet()
            CardCharacter.SUN -> drawSun()
            CardCharacter.ROBOT -> drawRobot()
            // Treats
            CardCharacter.CUPCAKE -> drawCupcake()
            CardCharacter.DONUT -> drawDonut()
            CardCharacter.ICECREAM -> drawIceCream()
            CardCharacter.WATERMELON -> drawWatermelon()
            CardCharacter.COOKIE -> drawCookie()
            CardCharacter.LOLLIPOP -> drawLollipop()
            CardCharacter.PANCAKES -> drawPancakes()
            CardCharacter.PINEAPPLE -> drawPineapple()
            CardCharacter.CHERRY -> drawCherry()
            CardCharacter.MILKSHAKE -> drawMilkshake()
        }
    }
}

@Composable
fun CardBackPattern(
    world: WorldTheme,
    modifier: Modifier = Modifier,
) {
    val patternColor = world.palette.cardBackPattern
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val u = minOf(w, h)

        // Corner decorative polka dots
        val dotR = u * 0.055f
        val corners = listOf(
            Offset(w * 0.18f, h * 0.18f),
            Offset(w * 0.82f, h * 0.18f),
            Offset(w * 0.18f, h * 0.82f),
            Offset(w * 0.82f, h * 0.82f),
        )
        corners.forEach { pt ->
            drawCircle(color = patternColor.copy(alpha = 0.55f), radius = dotR, center = pt)
        }

        // Center emblem per world
        val cx = w * 0.5f
        val cy = h * 0.5f
        drawCircle(
            color = Color.White.copy(alpha = 0.22f),
            radius = u * 0.28f,
            center = Offset(cx, cy),
        )
        when (world) {
            WorldTheme.SAFARI -> {
                // Cute paw print
                drawCircle(color = Color.White.copy(alpha = 0.90f), radius = u * 0.11f, center = Offset(cx, cy + u * 0.05f))
                drawCircle(color = Color.White.copy(alpha = 0.90f), radius = u * 0.048f, center = Offset(cx - u * 0.11f, cy - u * 0.07f))
                drawCircle(color = Color.White.copy(alpha = 0.90f), radius = u * 0.052f, center = Offset(cx - u * 0.04f, cy - u * 0.13f))
                drawCircle(color = Color.White.copy(alpha = 0.90f), radius = u * 0.052f, center = Offset(cx + u * 0.04f, cy - u * 0.13f))
                drawCircle(color = Color.White.copy(alpha = 0.90f), radius = u * 0.048f, center = Offset(cx + u * 0.11f, cy - u * 0.07f))
            }
            WorldTheme.OCEAN -> {
                // Shimmering bubbles cluster
                drawCircle(color = Color.White.copy(alpha = 0.88f), radius = u * 0.11f, center = Offset(cx - u * 0.04f, cy + u * 0.04f))
                drawCircle(color = world.palette.cardBackStart.copy(alpha = 0.55f), radius = u * 0.07f, center = Offset(cx - u * 0.04f, cy + u * 0.04f))
                drawCircle(color = Color.White, radius = u * 0.025f, center = Offset(cx - u * 0.07f, cy + u * 0.01f))
                drawCircle(color = Color.White.copy(alpha = 0.88f), radius = u * 0.075f, center = Offset(cx + u * 0.10f, cy - u * 0.08f))
                drawCircle(color = Color.White.copy(alpha = 0.88f), radius = u * 0.045f, center = Offset(cx + u * 0.04f, cy - u * 0.18f))
            }
            WorldTheme.SPACE -> {
                // Bright 5-point star
                val star = buildStarPath(cx, cy, u * 0.21f, u * 0.095f, 5)
                drawPath(path = star, color = Color(0xFFFFD166))
            }
            WorldTheme.TREATS -> {
                // Cute rounded heart
                val heart = Path().apply {
                    moveTo(cx, cy + u * 0.16f)
                    cubicTo(cx - u * 0.26f, cy, cx - u * 0.22f, cy - u * 0.20f, cx, cy - u * 0.06f)
                    cubicTo(cx + u * 0.22f, cy - u * 0.20f, cx + u * 0.26f, cy, cx, cy + u * 0.16f)
                    close()
                }
                drawPath(path = heart, color = Color(0xFFFFF0F6))
            }
        }
    }
}

fun DrawScope.drawCuteEyes(
    leftCenter: Offset,
    rightCenter: Offset,
    radius: Float,
    eyeColor: Color = ArtInk,
) {
    drawCircle(color = eyeColor, radius = radius, center = leftCenter)
    drawCircle(color = eyeColor, radius = radius, center = rightCenter)
    val glintOffset = Offset(-radius * 0.30f, -radius * 0.30f)
    drawCircle(color = Color.White, radius = radius * 0.34f, center = leftCenter + glintOffset)
    drawCircle(color = Color.White, radius = radius * 0.34f, center = rightCenter + glintOffset)
}

fun DrawScope.drawRosyCheeks(
    leftCenter: Offset,
    rightCenter: Offset,
    rx: Float,
    ry: Float = rx * 0.65f,
    color: Color = ArtBlush.copy(alpha = 0.55f),
) {
    drawOval(color = color, topLeft = Offset(leftCenter.x - rx, leftCenter.y - ry), size = Size(rx * 2f, ry * 2f))
    drawOval(color = color, topLeft = Offset(rightCenter.x - rx, rightCenter.y - ry), size = Size(rx * 2f, ry * 2f))
}

fun DrawScope.drawHappySmile(
    center: Offset,
    width: Float,
    height: Float,
    strokeWidth: Float,
    color: Color = ArtInk,
) {
    drawArc(
        color = color,
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(center.x - width / 2f, center.y - height / 2f),
        size = Size(width, height),
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
    )
}

fun buildStarPath(
    cx: Float,
    cy: Float,
    outerRadius: Float,
    innerRadius: Float,
    points: Int = 5,
): Path {
    val path = Path()
    val angleStep = PI / points
    var angle = -PI / 2.0
    for (i in 0 until points * 2) {
        val r = if (i % 2 == 0) outerRadius else innerRadius
        val x = cx + (cos(angle) * r).toFloat()
        val y = cy + (sin(angle) * r).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        angle += angleStep
    }
    path.close()
    return path
}
