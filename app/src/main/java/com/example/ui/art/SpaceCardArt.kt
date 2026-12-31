package com.example.ui.art

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawRocket() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Flame
    val flameOuter = Path().apply {
        moveTo(cx - u * 0.10f, cy + u * 0.22f)
        lineTo(cx, cy + u * 0.42f)
        lineTo(cx + u * 0.10f, cy + u * 0.22f)
        close()
    }
    drawPath(flameOuter, Color(0xFFFF9F1C))
    val flameInner = Path().apply {
        moveTo(cx - u * 0.055f, cy + u * 0.22f)
        lineTo(cx, cy + u * 0.34f)
        lineTo(cx + u * 0.055f, cy + u * 0.22f)
        close()
    }
    drawPath(flameInner, Color(0xFFFFEA00))

    // Red fins
    val leftFin = Path().apply {
        moveTo(cx - u * 0.15f, cy + u * 0.04f)
        lineTo(cx - u * 0.32f, cy + u * 0.26f)
        lineTo(cx - u * 0.13f, cy + u * 0.22f)
        close()
    }
    val rightFin = Path().apply {
        moveTo(cx + u * 0.15f, cy + u * 0.04f)
        lineTo(cx + u * 0.32f, cy + u * 0.26f)
        lineTo(cx + u * 0.13f, cy + u * 0.22f)
        close()
    }
    drawPath(leftFin, Color(0xFFFF4D6D))
    drawPath(rightFin, Color(0xFFFF4D6D))

    // Body fuselage
    drawOval(Color.White, Offset(cx - u * 0.18f, cy - u * 0.35f), Size(u * 0.36f, u * 0.62f))
    // Red nose cone
    val nose = Path().apply {
        moveTo(cx, cy - u * 0.38f)
        quadraticTo(cx + u * 0.16f, cy - u * 0.25f, cx + u * 0.16f, cy - u * 0.14f)
        lineTo(cx - u * 0.16f, cy - u * 0.14f)
        quadraticTo(cx - u * 0.16f, cy - u * 0.25f, cx, cy - u * 0.38f)
        close()
    }
    drawPath(nose, Color(0xFFFF4D6D))
    // Porthole window
    drawCircle(Color(0xFF4CC9F0), u * 0.105f, Offset(cx, cy + u * 0.01f))
    drawCircle(Color(0xFF2196F3), u * 0.105f, Offset(cx, cy + u * 0.01f), style = Stroke(u * 0.03f))
    drawCircle(Color.White.copy(alpha = 0.7f), u * 0.032f, Offset(cx - u * 0.035f, cy - u * 0.025f))
}

fun DrawScope.drawPlanet() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Back half of ring
    rotate(-22f, pivot = Offset(cx, cy)) {
        drawArc(
            color = Color(0xFFFF9F1C),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(cx - u * 0.43f, cy - u * 0.13f),
            size = Size(u * 0.86f, u * 0.26f),
            style = Stroke(u * 0.075f, cap = StrokeCap.Round),
        )
    }
    // Planet sphere
    drawCircle(Color(0xFF2EC4B6), u * 0.26f, Offset(cx, cy))
    drawCircle(Color(0xFF66E2D5), u * 0.07f, Offset(cx - u * 0.10f, cy - u * 0.12f))
    drawCuteEyes(Offset(cx - u * 0.085f, cy - u * 0.04f), Offset(cx + u * 0.085f, cy - u * 0.04f), u * 0.035f)
    drawHappySmile(Offset(cx, cy + u * 0.02f), u * 0.11f, u * 0.06f, u * 0.024f)

    // Front half of ring
    rotate(-22f, pivot = Offset(cx, cy)) {
        drawArc(
            color = Color(0xFFFFBF3C),
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(cx - u * 0.43f, cy - u * 0.13f),
            size = Size(u * 0.86f, u * 0.26f),
            style = Stroke(u * 0.075f, cap = StrokeCap.Round),
        )
    }
}

fun DrawScope.drawMoon() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Crescent via curved path
    val crescent = Path().apply {
        moveTo(cx + u * 0.12f, cy - u * 0.34f)
        cubicTo(cx - u * 0.40f, cy - u * 0.30f, cx - u * 0.40f, cy + u * 0.34f, cx + u * 0.18f, cy + u * 0.32f)
        cubicTo(cx - u * 0.10f, cy + u * 0.24f, cx - u * 0.14f, cy - u * 0.18f, cx + u * 0.12f, cy - u * 0.34f)
        close()
    }
    drawPath(crescent, Color(0xFFFFD166))
    // Cute sleeping/smiling face on crescent
    drawCircle(ArtInk, u * 0.032f, Offset(cx - u * 0.13f, cy - u * 0.03f))
    drawCircle(Color.White, u * 0.011f, Offset(cx - u * 0.14f, cy - u * 0.04f))
    drawRosyCheeks(Offset(cx - u * 0.15f, cy + u * 0.05f), Offset(cx - u * 0.15f, cy + u * 0.05f), u * 0.036f)
    drawHappySmile(Offset(cx - u * 0.08f, cy + u * 0.06f), u * 0.09f, u * 0.06f, u * 0.022f)
    // Two little twinkling stars nearby
    drawPath(buildStarPath(cx + u * 0.22f, cy - u * 0.10f, u * 0.09f, u * 0.042f), Color(0xFFFFB703))
    drawPath(buildStarPath(cx + u * 0.16f, cy + u * 0.10f, u * 0.055f, u * 0.026f), Color(0xFF72EFDD))
}

fun DrawScope.drawShootingStar() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Rainbow streaks behind star
    drawLine(Color(0xFFFF5D73), Offset(cx - u * 0.36f, cy + u * 0.22f), Offset(cx + u * 0.02f, cy - u * 0.06f), u * 0.08f, StrokeCap.Round)
    drawLine(Color(0xFF4CC9F0), Offset(cx - u * 0.30f, cy + u * 0.32f), Offset(cx + u * 0.06f, cy + u * 0.04f), u * 0.08f, StrokeCap.Round)
    drawLine(Color(0xFFFFD166), Offset(cx - u * 0.38f, cy + u * 0.10f), Offset(cx - u * 0.02f, cy - u * 0.16f), u * 0.07f, StrokeCap.Round)

    // Bright smiling golden star
    val star = buildStarPath(cx + u * 0.10f, cy - u * 0.06f, u * 0.31f, u * 0.145f, 5)
    drawPath(star, Color(0xFFFFB703))
    val inner = buildStarPath(cx + u * 0.10f, cy - u * 0.06f, u * 0.25f, u * 0.115f, 5)
    drawPath(inner, Color(0xFFFFD93D))
    drawCuteEyes(Offset(cx + u * 0.04f, cy - u * 0.08f), Offset(cx + u * 0.16f, cy - u * 0.08f), u * 0.03f)
    drawHappySmile(Offset(cx + u * 0.10f, cy - u * 0.02f), u * 0.10f, u * 0.06f, u * 0.022f)
}

fun DrawScope.drawAlien() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val lime = Color(0xFF70E000)

    // Two bouncy antennae
    drawLine(lime, Offset(cx - u * 0.10f, cy - u * 0.20f), Offset(cx - u * 0.19f, cy - u * 0.36f), u * 0.045f, StrokeCap.Round)
    drawLine(lime, Offset(cx + u * 0.10f, cy - u * 0.20f), Offset(cx + u * 0.19f, cy - u * 0.36f), u * 0.045f, StrokeCap.Round)
    drawCircle(Color(0xFFFFD166), u * 0.06f, Offset(cx - u * 0.19f, cy - u * 0.37f))
    drawCircle(Color(0xFFFFD166), u * 0.06f, Offset(cx + u * 0.19f, cy - u * 0.37f))

    // Friendly green head
    drawOval(lime, Offset(cx - u * 0.29f, cy - u * 0.24f), Size(u * 0.58f, u * 0.52f))
    // Three cute alien eyes!
    drawCircle(Color.White, u * 0.072f, Offset(cx - u * 0.13f, cy - u * 0.03f))
    drawCircle(Color.White, u * 0.072f, Offset(cx, cy - u * 0.10f))
    drawCircle(Color.White, u * 0.072f, Offset(cx + u * 0.13f, cy - u * 0.03f))
    drawCircle(ArtInk, u * 0.038f, Offset(cx - u * 0.13f, cy - u * 0.03f))
    drawCircle(ArtInk, u * 0.038f, Offset(cx, cy - u * 0.10f))
    drawCircle(ArtInk, u * 0.038f, Offset(cx + u * 0.13f, cy - u * 0.03f))
    drawRosyCheeks(Offset(cx - u * 0.18f, cy + u * 0.09f), Offset(cx + u * 0.18f, cy + u * 0.09f), u * 0.045f)
    drawHappySmile(Offset(cx, cy + u * 0.11f), u * 0.18f, u * 0.10f, u * 0.028f)
}

fun DrawScope.drawAstronaut() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Helmet ear pods
    drawRoundRect(Color(0xFFFF5D73), Offset(cx - u * 0.36f, cy - u * 0.10f), Size(u * 0.10f, u * 0.20f), CornerRadius(u * 0.05f))
    drawRoundRect(Color(0xFFFF5D73), Offset(cx + u * 0.26f, cy - u * 0.10f), Size(u * 0.10f, u * 0.20f), CornerRadius(u * 0.05f))
    // White helmet shell
    drawCircle(Color(0xFFDCE4F2), u * 0.32f, Offset(cx, cy))
    drawCircle(Color.White, u * 0.295f, Offset(cx, cy))
    // Reflective blue visor
    drawRoundRect(Color(0xFF3A4F7A), Offset(cx - u * 0.22f, cy - u * 0.16f), Size(u * 0.44f, u * 0.32f), CornerRadius(u * 0.15f))
    // Starry reflection glint
    drawOval(Color(0xFF72EFDD).copy(alpha = 0.55f), Offset(cx - u * 0.15f, cy - u * 0.11f), Size(u * 0.14f, u * 0.07f))
    // Cute face reflection inside visor
    drawCuteEyes(Offset(cx - u * 0.08f, cy), Offset(cx + u * 0.08f, cy), u * 0.03f, eyeColor = Color(0xFFFFD166))
    drawHappySmile(Offset(cx, cy + u * 0.06f), u * 0.11f, u * 0.06f, u * 0.022f, color = Color(0xFFFFD166))
}

fun DrawScope.drawUfo() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Glowing tractor beam
    val beam = Path().apply {
        moveTo(cx - u * 0.14f, cy + u * 0.12f)
        lineTo(cx - u * 0.26f, cy + u * 0.36f)
        lineTo(cx + u * 0.26f, cy + u * 0.36f)
        lineTo(cx + u * 0.14f, cy + u * 0.12f)
        close()
    }
    drawPath(beam, Color(0xFF72EFDD).copy(alpha = 0.45f))

    // Glass dome on top
    drawArc(
        color = Color(0xFF80FFDB),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.22f, cy - u * 0.30f),
        size = Size(u * 0.44f, u * 0.40f),
    )
    // Saucer body
    drawOval(Color(0xFF7B2CBF), Offset(cx - u * 0.40f, cy - u * 0.13f), Size(u * 0.80f, u * 0.28f))
    // Colorful saucer lights
    drawCircle(Color(0xFFFFD166), u * 0.048f, Offset(cx - u * 0.22f, cy + u * 0.01f))
    drawCircle(Color(0xFFFF5D73), u * 0.048f, Offset(cx, cy + u * 0.04f))
    drawCircle(Color(0xFF4CC9F0), u * 0.048f, Offset(cx + u * 0.22f, cy + u * 0.01f))
}

fun DrawScope.drawComet() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Fiery curving tail
    val tail = Path().apply {
        moveTo(cx + u * 0.06f, cy - u * 0.08f)
        quadraticTo(cx - u * 0.16f, cy - u * 0.30f, cx - u * 0.40f, cy - u * 0.32f)
        quadraticTo(cx - u * 0.28f, cy - u * 0.04f, cx - u * 0.14f, cy + u * 0.16f)
        close()
    }
    drawPath(tail, Color(0xFFFF9F1C))
    val innerTail = Path().apply {
        moveTo(cx + u * 0.04f, cy - u * 0.04f)
        quadraticTo(cx - u * 0.14f, cy - u * 0.20f, cx - u * 0.30f, cy - u * 0.22f)
        quadraticTo(cx - u * 0.20f, cy - u * 0.02f, cx - u * 0.08f, cy + u * 0.10f)
        close()
    }
    drawPath(innerTail, Color(0xFFFFEA00))

    // Bright icy-coral comet head
    drawCircle(Color(0xFFFF5D73), u * 0.22f, Offset(cx + u * 0.11f, cy + u * 0.08f))
    drawCircle(Color(0xFFFFB703), u * 0.16f, Offset(cx + u * 0.11f, cy + u * 0.08f))
    drawCuteEyes(Offset(cx + u * 0.05f, cy + u * 0.05f), Offset(cx + u * 0.17f, cy + u * 0.05f), u * 0.03f)
    drawHappySmile(Offset(cx + u * 0.11f, cy + u * 0.12f), u * 0.10f, u * 0.06f, u * 0.022f)
}

fun DrawScope.drawSun() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // 10 cheerful sun rays
    val rays = 10
    for (i in 0 until rays) {
        val angle = (2.0 * PI * i) / rays
        val start = Offset(cx + (cos(angle) * u * 0.29f).toFloat(), cy + (sin(angle) * u * 0.29f).toFloat())
        val end = Offset(cx + (cos(angle) * u * 0.40f).toFloat(), cy + (sin(angle) * u * 0.40f).toFloat())
        drawLine(Color(0xFFFF9F1C), start, end, u * 0.065f, StrokeCap.Round)
    }

    drawCircle(Color(0xFFFFB703), u * 0.26f, Offset(cx, cy))
    drawCircle(Color(0xFFFFD93D), u * 0.22f, Offset(cx, cy))
    drawCuteEyes(Offset(cx - u * 0.085f, cy - u * 0.04f), Offset(cx + u * 0.085f, cy - u * 0.04f), u * 0.035f)
    drawRosyCheeks(Offset(cx - u * 0.135f, cy + u * 0.04f), Offset(cx + u * 0.135f, cy + u * 0.04f), u * 0.042f)
    drawHappySmile(Offset(cx, cy + u * 0.045f), u * 0.13f, u * 0.08f, u * 0.026f)
}

fun DrawScope.drawRobot() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Antenna
    drawLine(Color(0xFF4CC9F0), Offset(cx, cy - u * 0.22f), Offset(cx, cy - u * 0.36f), u * 0.045f, StrokeCap.Round)
    drawCircle(Color(0xFFFF5D73), u * 0.065f, Offset(cx, cy - u * 0.37f))
    // Side ear bolts
    drawRoundRect(Color(0xFFFFB703), Offset(cx - u * 0.38f, cy - u * 0.06f), Size(u * 0.10f, u * 0.16f), CornerRadius(u * 0.04f))
    drawRoundRect(Color(0xFFFFB703), Offset(cx + u * 0.28f, cy - u * 0.06f), Size(u * 0.10f, u * 0.16f), CornerRadius(u * 0.04f))
    // Square rounded robot head
    drawRoundRect(Color(0xFF4CC9F0), Offset(cx - u * 0.30f, cy - u * 0.22f), Size(u * 0.60f, u * 0.50f), CornerRadius(u * 0.12f))
    // Screen face
    drawRoundRect(Color(0xFF1D3557), Offset(cx - u * 0.22f, cy - u * 0.13f), Size(u * 0.44f, u * 0.24f), CornerRadius(u * 0.08f))
    // Glowing cyan eyes
    drawCircle(Color(0xFF80FFDB), u * 0.055f, Offset(cx - u * 0.10f, cy - u * 0.01f))
    drawCircle(Color(0xFF80FFDB), u * 0.055f, Offset(cx + u * 0.10f, cy - u * 0.01f))
    // Friendly toothy grille smile
    drawRoundRect(Color.White, Offset(cx - u * 0.13f, cy + u * 0.15f), Size(u * 0.26f, u * 0.075f), CornerRadius(u * 0.04f))
}
