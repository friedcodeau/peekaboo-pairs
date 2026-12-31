package com.example.ui.art

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

fun DrawScope.drawWhale() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val blue = Color(0xFF2196F3)

    // Water spout
    val spoutLeft = Path().apply {
        moveTo(cx - u * 0.02f, cy - u * 0.16f)
        quadraticTo(cx - u * 0.04f, cy - u * 0.36f, cx - u * 0.15f, cy - u * 0.34f)
    }
    val spoutRight = Path().apply {
        moveTo(cx - u * 0.02f, cy - u * 0.16f)
        quadraticTo(cx, cy - u * 0.36f, cx + u * 0.11f, cy - u * 0.34f)
    }
    drawPath(spoutLeft, Color(0xFF4CC9F0), style = Stroke(u * 0.04f, cap = StrokeCap.Round))
    drawPath(spoutRight, Color(0xFF4CC9F0), style = Stroke(u * 0.04f, cap = StrokeCap.Round))

    // Tail fluke
    drawOval(blue, Offset(cx + u * 0.21f, cy - u * 0.14f), Size(u * 0.18f, u * 0.12f))
    drawOval(blue, Offset(cx + u * 0.21f, cy + u * 0.02f), Size(u * 0.18f, u * 0.12f))
    // Big round body
    drawOval(blue, Offset(cx - u * 0.36f, cy - u * 0.17f), Size(u * 0.62f, u * 0.44f))
    // Light belly
    drawArc(
        color = Color(0xFFBBDEFB),
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.34f, cy - u * 0.05f),
        size = Size(u * 0.50f, u * 0.32f),
    )
    drawCuteEyes(Offset(cx - u * 0.20f, cy - u * 0.02f), Offset(cx - u * 0.06f, cy - u * 0.02f), u * 0.036f)
    drawRosyCheeks(Offset(cx - u * 0.24f, cy + u * 0.06f), Offset(cx - u * 0.01f, cy + u * 0.06f), u * 0.042f)
    drawHappySmile(Offset(cx - u * 0.13f, cy + u * 0.09f), u * 0.15f, u * 0.08f, u * 0.026f)
}

fun DrawScope.drawOctopus() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val pink = Color(0xFFFF5C8A)

    // 6 curly tentacles
    val offsets = listOf(-0.26f, -0.15f, -0.05f, 0.05f, 0.15f, 0.26f)
    offsets.forEachIndexed { i, dx ->
        val wave = if (i % 2 == 0) -0.05f else 0.05f
        val tentacle = Path().apply {
            moveTo(cx + u * dx * 0.6f, cy + u * 0.05f)
            quadraticTo(cx + u * (dx + wave), cy + u * 0.22f, cx + u * dx * 1.15f, cy + u * 0.33f)
        }
        drawPath(tentacle, pink, style = Stroke(u * 0.075f, cap = StrokeCap.Round))
    }

    // Round octopus dome
    drawOval(pink, Offset(cx - u * 0.27f, cy - u * 0.33f), Size(u * 0.54f, u * 0.48f))
    // Head spots
    drawCircle(Color(0xFFFF8FAB), u * 0.042f, Offset(cx - u * 0.13f, cy - u * 0.21f))
    drawCircle(Color(0xFFFF8FAB), u * 0.03f, Offset(cx + u * 0.14f, cy - u * 0.22f))
    drawCuteEyes(Offset(cx - u * 0.10f, cy - u * 0.08f), Offset(cx + u * 0.10f, cy - u * 0.08f), u * 0.042f)
    drawRosyCheeks(Offset(cx - u * 0.17f, cy), Offset(cx + u * 0.17f, cy), u * 0.045f, color = Color(0xFFFFC2D4))
    drawHappySmile(Offset(cx, cy + u * 0.01f), u * 0.14f, u * 0.08f, u * 0.026f)
}

fun DrawScope.drawClownfish() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val orange = Color(0xFFFF6D00)

    // Tail fin
    val tail = Path().apply {
        moveTo(cx + u * 0.20f, cy)
        lineTo(cx + u * 0.39f, cy - u * 0.17f)
        lineTo(cx + u * 0.39f, cy + u * 0.17f)
        close()
    }
    drawPath(tail, orange)
    // Top dorsal fin
    drawOval(orange, Offset(cx - u * 0.10f, cy - u * 0.30f), Size(u * 0.26f, u * 0.15f))
    // Fish body
    drawOval(orange, Offset(cx - u * 0.36f, cy - u * 0.22f), Size(u * 0.60f, u * 0.44f))
    // Signature white stripes
    drawOval(Color.White, Offset(cx - u * 0.11f, cy - u * 0.20f), Size(u * 0.11f, u * 0.40f))
    drawOval(Color.White, Offset(cx + u * 0.09f, cy - u * 0.16f), Size(u * 0.09f, u * 0.32f))
    // Cute eye & smile
    drawCircle(Color.White, u * 0.068f, Offset(cx - u * 0.21f, cy - u * 0.04f))
    drawCircle(ArtInk, u * 0.04f, Offset(cx - u * 0.22f, cy - u * 0.04f))
    drawCircle(Color.White, u * 0.015f, Offset(cx - u * 0.23f, cy - u * 0.055f))
    drawHappySmile(Offset(cx - u * 0.24f, cy + u * 0.06f), u * 0.11f, u * 0.07f, u * 0.024f)
}

fun DrawScope.drawTurtle() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val lightGreen = Color(0xFF66BB6A)
    val shellGreen = Color(0xFF2E7D32)

    // Flippers
    drawOval(lightGreen, Offset(cx - u * 0.34f, cy - u * 0.18f), Size(u * 0.18f, u * 0.13f))
    drawOval(lightGreen, Offset(cx + u * 0.16f, cy - u * 0.18f), Size(u * 0.18f, u * 0.13f))
    drawOval(lightGreen, Offset(cx - u * 0.28f, cy + u * 0.15f), Size(u * 0.15f, u * 0.13f))
    drawOval(lightGreen, Offset(cx + u * 0.13f, cy + u * 0.15f), Size(u * 0.15f, u * 0.13f))
    // Head
    drawCircle(lightGreen, u * 0.135f, Offset(cx, cy - u * 0.26f))
    drawCuteEyes(Offset(cx - u * 0.05f, cy - u * 0.29f), Offset(cx + u * 0.05f, cy - u * 0.29f), u * 0.026f)
    drawHappySmile(Offset(cx, cy - u * 0.22f), u * 0.09f, u * 0.05f, u * 0.02f)

    // Patterned shell
    drawOval(shellGreen, Offset(cx - u * 0.25f, cy - u * 0.17f), Size(u * 0.50f, u * 0.48f))
    drawOval(Color(0xFF43A047), Offset(cx - u * 0.14f, cy - u * 0.06f), Size(u * 0.28f, u * 0.26f))
    drawCircle(Color(0xFFA5D6A7), u * 0.045f, Offset(cx, cy + u * 0.07f))
}

fun DrawScope.drawStarfish() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    val outerStar = buildStarPath(cx, cy + u * 0.02f, u * 0.40f, u * 0.19f, 5)
    drawPath(outerStar, Color(0xFFFF9F1C))
    val innerStar = buildStarPath(cx, cy + u * 0.02f, u * 0.34f, u * 0.16f, 5)
    drawPath(innerStar, Color(0xFFFFBF3C))

    drawCuteEyes(Offset(cx - u * 0.08f, cy - u * 0.01f), Offset(cx + u * 0.08f, cy - u * 0.01f), u * 0.036f)
    drawRosyCheeks(Offset(cx - u * 0.13f, cy + u * 0.06f), Offset(cx + u * 0.13f, cy + u * 0.06f), u * 0.04f)
    drawHappySmile(Offset(cx, cy + u * 0.07f), u * 0.12f, u * 0.07f, u * 0.024f)
}

fun DrawScope.drawJellyfish() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val lavender = Color(0xFFAB6CFF)

    // Flowing ribbons
    listOf(-0.16f, -0.06f, 0.06f, 0.16f).forEachIndexed { idx, dx ->
        val dir = if (idx % 2 == 0) 0.04f else -0.04f
        val p = Path().apply {
            moveTo(cx + u * dx, cy + u * 0.04f)
            cubicTo(cx + u * (dx + dir), cy + u * 0.16f, cx + u * (dx - dir), cy + u * 0.24f, cx + u * dx, cy + u * 0.36f)
        }
        drawPath(p, Color(0xFFD0A9FF), style = Stroke(u * 0.055f, cap = StrokeCap.Round))
    }

    // Translucent bell dome
    drawArc(
        color = lavender,
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.30f, cy - u * 0.34f),
        size = Size(u * 0.60f, u * 0.72f),
    )
    // Scalloped bottom rim
    listOf(-0.20f, -0.07f, 0.07f, 0.20f).forEach { dx ->
        drawCircle(lavender, u * 0.085f, Offset(cx + u * dx, cy + u * 0.02f))
    }
    drawCuteEyes(Offset(cx - u * 0.10f, cy - u * 0.11f), Offset(cx + u * 0.10f, cy - u * 0.11f), u * 0.038f)
    drawRosyCheeks(Offset(cx - u * 0.16f, cy - u * 0.04f), Offset(cx + u * 0.16f, cy - u * 0.04f), u * 0.042f)
    drawHappySmile(Offset(cx, cy - u * 0.04f), u * 0.12f, u * 0.07f, u * 0.024f)
}

fun DrawScope.drawCrab() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val red = Color(0xFFFF4D4D)

    // Raised claw arms & pincers
    drawLine(red, Offset(cx - u * 0.20f, cy), Offset(cx - u * 0.30f, cy - u * 0.20f), u * 0.055f, StrokeCap.Round)
    drawLine(red, Offset(cx + u * 0.20f, cy), Offset(cx + u * 0.30f, cy - u * 0.20f), u * 0.055f, StrokeCap.Round)
    drawArc(red, 35f, 290f, true, Offset(cx - u * 0.42f, cy - u * 0.34f), Size(u * 0.22f, u * 0.22f))
    drawArc(red, 215f, 290f, true, Offset(cx + u * 0.20f, cy - u * 0.34f), Size(u * 0.22f, u * 0.22f))

    // Little side legs
    listOf(0.08f, 0.18f).forEach { dy ->
        drawLine(red, Offset(cx - u * 0.26f, cy + u * dy), Offset(cx - u * 0.39f, cy + u * (dy + 0.07f)), u * 0.04f, StrokeCap.Round)
        drawLine(red, Offset(cx + u * 0.26f, cy + u * dy), Offset(cx + u * 0.39f, cy + u * (dy + 0.07f)), u * 0.04f, StrokeCap.Round)
    }

    // Eye stalks
    drawLine(red, Offset(cx - u * 0.10f, cy - u * 0.08f), Offset(cx - u * 0.12f, cy - u * 0.22f), u * 0.04f)
    drawLine(red, Offset(cx + u * 0.10f, cy - u * 0.08f), Offset(cx + u * 0.12f, cy - u * 0.22f), u * 0.04f)
    drawCircle(Color.White, u * 0.065f, Offset(cx - u * 0.12f, cy - u * 0.24f))
    drawCircle(Color.White, u * 0.065f, Offset(cx + u * 0.12f, cy - u * 0.24f))
    drawCuteEyes(Offset(cx - u * 0.12f, cy - u * 0.24f), Offset(cx + u * 0.12f, cy - u * 0.24f), u * 0.036f)

    // Wide oval crab shell
    drawOval(red, Offset(cx - u * 0.31f, cy - u * 0.09f), Size(u * 0.62f, u * 0.38f))
    drawRosyCheeks(Offset(cx - u * 0.17f, cy + u * 0.10f), Offset(cx + u * 0.17f, cy + u * 0.10f), u * 0.045f, color = Color(0xFFFFB3B3))
    drawHappySmile(Offset(cx, cy + u * 0.10f), u * 0.18f, u * 0.10f, u * 0.028f)
}

fun DrawScope.drawSeahorse() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val coral = Color(0xFFFF924C)

    // Fin on back
    drawOval(Color(0xFFFFD166), Offset(cx + u * 0.06f, cy - u * 0.08f), Size(u * 0.18f, u * 0.20f))
    // Snout
    drawOval(coral, Offset(cx - u * 0.30f, cy - u * 0.23f), Size(u * 0.24f, u * 0.10f))
    // S-curve body & curled tail
    val body = Path().apply {
        moveTo(cx - u * 0.04f, cy - u * 0.24f)
        cubicTo(cx + u * 0.18f, cy - u * 0.12f, cx + u * 0.16f, cy + u * 0.10f, cx - u * 0.02f, cy + u * 0.24f)
        cubicTo(cx - u * 0.18f, cy + u * 0.36f, cx + u * 0.08f, cy + u * 0.42f, cx + u * 0.12f, cy + u * 0.28f)
    }
    drawPath(body, coral, style = Stroke(u * 0.16f, cap = StrokeCap.Round))
    // Head
    drawCircle(coral, u * 0.155f, Offset(cx - u * 0.03f, cy - u * 0.21f))
    // Belly stripe highlight
    drawOval(Color(0xFFFFE5B4), Offset(cx - u * 0.06f, cy - u * 0.04f), Size(u * 0.10f, u * 0.22f))
    drawCircle(Color.White, u * 0.055f, Offset(cx - u * 0.07f, cy - u * 0.23f))
    drawCircle(ArtInk, u * 0.032f, Offset(cx - u * 0.075f, cy - u * 0.23f))
    drawCircle(Color.White, u * 0.012f, Offset(cx - u * 0.085f, cy - u * 0.24f))
}

fun DrawScope.drawDolphin() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val sky = Color(0xFF00B4D8)

    // Dorsal fin
    val fin = Path().apply {
        moveTo(cx - u * 0.02f, cy - u * 0.18f)
        quadraticTo(cx + u * 0.08f, cy - u * 0.38f, cx + u * 0.16f, cy - u * 0.14f)
        close()
    }
    drawPath(fin, sky)
    // Tail
    drawOval(sky, Offset(cx + u * 0.22f, cy + u * 0.06f), Size(u * 0.18f, u * 0.12f))
    drawOval(sky, Offset(cx + u * 0.16f, cy + u * 0.16f), Size(u * 0.16f, u * 0.12f))
    // Arched leaping body
    val arcBody = Path().apply {
        moveTo(cx - u * 0.33f, cy + u * 0.06f)
        cubicTo(cx - u * 0.28f, cy - u * 0.30f, cx + u * 0.22f, cy - u * 0.26f, cx + u * 0.28f, cy + u * 0.12f)
        cubicTo(cx + u * 0.14f, cy + u * 0.04f, cx - u * 0.04f, cy + u * 0.14f, cx - u * 0.33f, cy + u * 0.06f)
        close()
    }
    drawPath(arcBody, sky)
    // Nose beak
    drawOval(sky, Offset(cx - u * 0.42f, cy + u * 0.01f), Size(u * 0.18f, u * 0.09f))
    // Eye & smile
    drawCircle(ArtInk, u * 0.036f, Offset(cx - u * 0.18f, cy - u * 0.04f))
    drawCircle(Color.White, u * 0.013f, Offset(cx - u * 0.19f, cy - u * 0.052f))
    drawHappySmile(Offset(cx - u * 0.22f, cy + u * 0.04f), u * 0.13f, u * 0.06f, u * 0.022f)
}

fun DrawScope.drawSeal() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val slate = Color(0xFF90A4AE)

    // Flippers
    drawOval(Color(0xFF78909C), Offset(cx - u * 0.36f, cy + u * 0.16f), Size(u * 0.20f, u * 0.12f))
    drawOval(Color(0xFF78909C), Offset(cx + u * 0.16f, cy + u * 0.16f), Size(u * 0.20f, u * 0.12f))
    // Chubby body & head
    drawOval(slate, Offset(cx - u * 0.28f, cy - u * 0.10f), Size(u * 0.56f, u * 0.44f))
    drawCircle(slate, u * 0.23f, Offset(cx, cy - u * 0.11f))
    // Cute pale snout pillows
    drawCircle(Color(0xFFECEFF1), u * 0.08f, Offset(cx - u * 0.065f, cy - u * 0.02f))
    drawCircle(Color(0xFFECEFF1), u * 0.08f, Offset(cx + u * 0.065f, cy - u * 0.02f))
    // Nose & whiskers
    drawOval(ArtInk, Offset(cx - u * 0.055f, cy - u * 0.09f), Size(u * 0.11f, u * 0.07f))
    drawLine(ArtInk, Offset(cx - u * 0.11f, cy - u * 0.02f), Offset(cx - u * 0.25f, cy - u * 0.05f), u * 0.018f, StrokeCap.Round)
    drawLine(ArtInk, Offset(cx - u * 0.11f, cy + u * 0.01f), Offset(cx - u * 0.25f, cy + u * 0.03f), u * 0.018f, StrokeCap.Round)
    drawLine(ArtInk, Offset(cx + u * 0.11f, cy - u * 0.02f), Offset(cx + u * 0.25f, cy - u * 0.05f), u * 0.018f, StrokeCap.Round)
    drawLine(ArtInk, Offset(cx + u * 0.11f, cy + u * 0.01f), Offset(cx + u * 0.25f, cy + u * 0.03f), u * 0.018f, StrokeCap.Round)
    drawCuteEyes(Offset(cx - u * 0.10f, cy - u * 0.16f), Offset(cx + u * 0.10f, cy - u * 0.16f), u * 0.036f)
    drawRosyCheeks(Offset(cx - u * 0.17f, cy - u * 0.08f), Offset(cx + u * 0.17f, cy - u * 0.08f), u * 0.04f)
}
