package com.example.ui.art

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawLion() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Fluffy mane petals
    val maneColor = Color(0xFFD96B16)
    val petalCount = 12
    for (i in 0 until petalCount) {
        val angle = (2.0 * PI * i) / petalCount
        val px = cx + (cos(angle) * u * 0.27f).toFloat()
        val py = cy + (sin(angle) * u * 0.27f).toFloat()
        drawCircle(color = maneColor, radius = u * 0.145f, center = Offset(px, py))
    }
    // Ears
    drawCircle(color = Color(0xFFFFC145), radius = u * 0.095f, center = Offset(cx - u * 0.21f, cy - u * 0.21f))
    drawCircle(color = Color(0xFFFFC145), radius = u * 0.095f, center = Offset(cx + u * 0.21f, cy - u * 0.21f))
    drawCircle(color = Color(0xFFFF9F68), radius = u * 0.05f, center = Offset(cx - u * 0.21f, cy - u * 0.21f))
    drawCircle(color = Color(0xFFFF9F68), radius = u * 0.05f, center = Offset(cx + u * 0.21f, cy - u * 0.21f))

    // Head
    drawCircle(color = Color(0xFFFFC947), radius = u * 0.26f, center = Offset(cx, cy + u * 0.01f))
    // Muzzle
    drawOval(color = Color(0xFFFFF0C4), topLeft = Offset(cx - u * 0.13f, cy + u * 0.03f), size = Size(u * 0.26f, u * 0.16f))
    // Nose
    val nose = Path().apply {
        moveTo(cx - u * 0.055f, cy + u * 0.05f)
        lineTo(cx + u * 0.055f, cy + u * 0.05f)
        lineTo(cx, cy + u * 0.11f)
        close()
    }
    drawPath(nose, Color(0xFF7B3F00))
    drawCuteEyes(Offset(cx - u * 0.10f, cy - u * 0.04f), Offset(cx + u * 0.10f, cy - u * 0.04f), u * 0.04f)
    drawRosyCheeks(Offset(cx - u * 0.15f, cy + u * 0.05f), Offset(cx + u * 0.15f, cy + u * 0.05f), u * 0.045f)
    drawHappySmile(Offset(cx, cy + u * 0.115f), u * 0.12f, u * 0.08f, u * 0.025f)
}

fun DrawScope.drawElephant() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Big floppy ears
    drawOval(color = Color(0xFF7CB9E8), topLeft = Offset(cx - u * 0.44f, cy - u * 0.23f), size = Size(u * 0.30f, u * 0.40f))
    drawOval(color = Color(0xFF7CB9E8), topLeft = Offset(cx + u * 0.14f, cy - u * 0.23f), size = Size(u * 0.30f, u * 0.40f))
    drawOval(color = Color(0xFFFFC1D6), topLeft = Offset(cx - u * 0.39f, cy - u * 0.15f), size = Size(u * 0.19f, u * 0.25f))
    drawOval(color = Color(0xFFFFC1D6), topLeft = Offset(cx + u * 0.20f, cy - u * 0.15f), size = Size(u * 0.19f, u * 0.25f))

    // Head
    drawCircle(color = Color(0xFF90CAF9), radius = u * 0.25f, center = Offset(cx, cy - u * 0.02f))
    drawCuteEyes(Offset(cx - u * 0.095f, cy - u * 0.06f), Offset(cx + u * 0.095f, cy - u * 0.06f), u * 0.038f)
    drawRosyCheeks(Offset(cx - u * 0.15f, cy + u * 0.03f), Offset(cx + u * 0.15f, cy + u * 0.03f), u * 0.045f)

    // Cute curved trunk
    val trunk = Path().apply {
        moveTo(cx, cy + u * 0.03f)
        cubicTo(cx, cy + u * 0.26f, cx + u * 0.10f, cy + u * 0.33f, cx + u * 0.18f, cy + u * 0.24f)
    }
    drawPath(trunk, color = Color(0xFF64B5F6), style = Stroke(width = u * 0.11f, cap = StrokeCap.Round))
    drawPath(trunk, color = Color(0xFF90CAF9), style = Stroke(width = u * 0.085f, cap = StrokeCap.Round))
}

fun DrawScope.drawGiraffe() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Ossicones (horns)
    drawLine(Color(0xFFC97A16), Offset(cx - u * 0.10f, cy - u * 0.22f), Offset(cx - u * 0.14f, cy - u * 0.37f), u * 0.045f, StrokeCap.Round)
    drawLine(Color(0xFFC97A16), Offset(cx + u * 0.10f, cy - u * 0.22f), Offset(cx + u * 0.14f, cy - u * 0.37f), u * 0.045f, StrokeCap.Round)
    drawCircle(Color(0xFF9E560C), u * 0.055f, Offset(cx - u * 0.14f, cy - u * 0.38f))
    drawCircle(Color(0xFF9E560C), u * 0.055f, Offset(cx + u * 0.14f, cy - u * 0.38f))

    // Ears
    drawOval(Color(0xFFFFCA3A), Offset(cx - u * 0.35f, cy - u * 0.22f), Size(u * 0.18f, u * 0.10f))
    drawOval(Color(0xFFFFCA3A), Offset(cx + u * 0.17f, cy - u * 0.22f), Size(u * 0.18f, u * 0.10f))

    // Neck + head
    drawRoundRect(Color(0xFFFFD166), Offset(cx - u * 0.11f, cy + u * 0.14f), Size(u * 0.22f, u * 0.28f), CornerRadius(u * 0.08f))
    drawOval(Color(0xFFFFD166), Offset(cx - u * 0.22f, cy - u * 0.25f), Size(u * 0.44f, u * 0.49f))

    // Spots
    drawCircle(Color(0xFFD97706), u * 0.048f, Offset(cx - u * 0.13f, cy - u * 0.13f))
    drawCircle(Color(0xFFD97706), u * 0.038f, Offset(cx + u * 0.13f, cy - u * 0.11f))
    drawCircle(Color(0xFFD97706), u * 0.042f, Offset(cx - u * 0.04f, cy + u * 0.30f))
    drawCircle(Color(0xFFD97706), u * 0.035f, Offset(cx + u * 0.05f, cy + u * 0.34f))

    // Cream snout
    drawOval(Color(0xFFFFF3CC), Offset(cx - u * 0.18f, cy + u * 0.02f), Size(u * 0.36f, u * 0.22f))
    drawCircle(Color(0xFF9E560C), u * 0.025f, Offset(cx - u * 0.055f, cy + u * 0.09f))
    drawCircle(Color(0xFF9E560C), u * 0.025f, Offset(cx + u * 0.055f, cy + u * 0.09f))
    drawCuteEyes(Offset(cx - u * 0.095f, cy - u * 0.05f), Offset(cx + u * 0.095f, cy - u * 0.05f), u * 0.038f)
    drawHappySmile(Offset(cx, cy + u * 0.14f), u * 0.14f, u * 0.08f, u * 0.026f)
}

fun DrawScope.drawPanda() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Black round ears
    drawCircle(ArtInk, u * 0.12f, Offset(cx - u * 0.24f, cy - u * 0.24f))
    drawCircle(ArtInk, u * 0.12f, Offset(cx + u * 0.24f, cy - u * 0.24f))
    // White head with soft outline
    drawCircle(Color(0xFFE0D9EC), u * 0.31f, Offset(cx, cy + u * 0.02f))
    drawCircle(Color.White, u * 0.29f, Offset(cx, cy + u * 0.02f))
    // Eye patches
    drawOval(ArtInk, Offset(cx - u * 0.21f, cy - u * 0.10f), Size(u * 0.16f, u * 0.19f))
    drawOval(ArtInk, Offset(cx + u * 0.05f, cy - u * 0.10f), Size(u * 0.16f, u * 0.19f))
    // Bright white eyes with sparkle
    drawCircle(Color.White, u * 0.036f, Offset(cx - u * 0.125f, cy - u * 0.02f))
    drawCircle(Color.White, u * 0.036f, Offset(cx + u * 0.125f, cy - u * 0.02f))
    drawCircle(ArtInk, u * 0.018f, Offset(cx - u * 0.12f, cy - u * 0.02f))
    drawCircle(ArtInk, u * 0.018f, Offset(cx + u * 0.12f, cy - u * 0.02f))
    // Nose & smile
    drawOval(ArtInk, Offset(cx - u * 0.055f, cy + u * 0.07f), Size(u * 0.11f, u * 0.07f))
    drawRosyCheeks(Offset(cx - u * 0.18f, cy + u * 0.12f), Offset(cx + u * 0.18f, cy + u * 0.12f), u * 0.05f)
    drawHappySmile(Offset(cx, cy + u * 0.15f), u * 0.13f, u * 0.08f, u * 0.025f)
}

fun DrawScope.drawFox() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    val orange = Color(0xFFFF7A2F)
    // Pointed ears
    val leftEar = Path().apply {
        moveTo(cx - u * 0.27f, cy - u * 0.04f)
        lineTo(cx - u * 0.30f, cy - u * 0.38f)
        lineTo(cx - u * 0.05f, cy - u * 0.22f)
        close()
    }
    val rightEar = Path().apply {
        moveTo(cx + u * 0.27f, cy - u * 0.04f)
        lineTo(cx + u * 0.30f, cy - u * 0.38f)
        lineTo(cx + u * 0.05f, cy - u * 0.22f)
        close()
    }
    drawPath(leftEar, orange)
    drawPath(rightEar, orange)
    // Inner ear cream
    drawCircle(Color(0xFFFFE5CC), u * 0.055f, Offset(cx - u * 0.21f, cy - u * 0.22f))
    drawCircle(Color(0xFFFFE5CC), u * 0.055f, Offset(cx + u * 0.21f, cy - u * 0.22f))

    // Cheeky diamond-round fox head
    val face = Path().apply {
        moveTo(cx, cy - u * 0.25f)
        cubicTo(cx + u * 0.34f, cy - u * 0.22f, cx + u * 0.38f, cy + u * 0.12f, cx, cy + u * 0.31f)
        cubicTo(cx - u * 0.38f, cy + u * 0.12f, cx - u * 0.34f, cy - u * 0.22f, cx, cy - u * 0.25f)
        close()
    }
    drawPath(face, orange)

    // White fluffy cheeks
    val cheekWhite = Path().apply {
        moveTo(cx - u * 0.29f, cy + u * 0.06f)
        quadraticTo(cx - u * 0.12f, cy + u * 0.02f, cx, cy + u * 0.14f)
        quadraticTo(cx + u * 0.12f, cy + u * 0.02f, cx + u * 0.29f, cy + u * 0.06f)
        cubicTo(cx + u * 0.22f, cy + u * 0.22f, cx + u * 0.08f, cy + u * 0.29f, cx, cy + u * 0.31f)
        cubicTo(cx - u * 0.08f, cy + u * 0.29f, cx - u * 0.22f, cy + u * 0.22f, cx - u * 0.29f, cy + u * 0.06f)
        close()
    }
    drawPath(cheekWhite, Color.White)
    drawCuteEyes(Offset(cx - u * 0.11f, cy - u * 0.03f), Offset(cx + u * 0.11f, cy - u * 0.03f), u * 0.04f)
    drawCircle(ArtInk, u * 0.052f, Offset(cx, cy + u * 0.15f))
    drawHappySmile(Offset(cx, cy + u * 0.20f), u * 0.12f, u * 0.07f, u * 0.024f)
}

fun DrawScope.drawKoala() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    val grey = Color(0xFF9EA7B8)
    // Big fluffy ears
    drawCircle(grey, u * 0.17f, Offset(cx - u * 0.27f, cy - u * 0.12f))
    drawCircle(grey, u * 0.17f, Offset(cx + u * 0.27f, cy - u * 0.12f))
    drawCircle(Color(0xFFF3F4F8), u * 0.105f, Offset(cx - u * 0.27f, cy - u * 0.12f))
    drawCircle(Color(0xFFF3F4F8), u * 0.105f, Offset(cx + u * 0.27f, cy - u * 0.12f))

    // Round head
    drawCircle(grey, u * 0.28f, Offset(cx, cy + u * 0.02f))
    drawCuteEyes(Offset(cx - u * 0.12f, cy - u * 0.02f), Offset(cx + u * 0.12f, cy - u * 0.02f), u * 0.038f)
    drawRosyCheeks(Offset(cx - u * 0.17f, cy + u * 0.08f), Offset(cx + u * 0.17f, cy + u * 0.08f), u * 0.048f)
    // Big signature oval koala nose
    drawOval(Color(0xFF424756), Offset(cx - u * 0.068f, cy - u * 0.02f), Size(u * 0.136f, u * 0.18f))
    drawHappySmile(Offset(cx, cy + u * 0.19f), u * 0.11f, u * 0.06f, u * 0.024f)
}

fun DrawScope.drawPenguin() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Feet
    drawOval(Color(0xFFFF9F1C), Offset(cx - u * 0.20f, cy + u * 0.29f), Size(u * 0.16f, u * 0.09f))
    drawOval(Color(0xFFFF9F1C), Offset(cx + u * 0.04f, cy + u * 0.29f), Size(u * 0.16f, u * 0.09f))
    // Flippers
    drawOval(Color(0xFF2F3E56), Offset(cx - u * 0.36f, cy - u * 0.04f), Size(u * 0.14f, u * 0.26f))
    drawOval(Color(0xFF2F3E56), Offset(cx + u * 0.22f, cy - u * 0.04f), Size(u * 0.14f, u * 0.26f))
    // Body
    drawOval(Color(0xFF33415C), Offset(cx - u * 0.28f, cy - u * 0.33f), Size(u * 0.56f, u * 0.68f))
    // White belly & face heart
    drawOval(Color.White, Offset(cx - u * 0.21f, cy - u * 0.12f), Size(u * 0.42f, u * 0.44f))
    drawCircle(Color.White, u * 0.125f, Offset(cx - u * 0.085f, cy - u * 0.11f))
    drawCircle(Color.White, u * 0.125f, Offset(cx + u * 0.085f, cy - u * 0.11f))
    drawCuteEyes(Offset(cx - u * 0.09f, cy - u * 0.12f), Offset(cx + u * 0.09f, cy - u * 0.12f), u * 0.036f)
    drawRosyCheeks(Offset(cx - u * 0.15f, cy - u * 0.04f), Offset(cx + u * 0.15f, cy - u * 0.04f), u * 0.042f)
    // Orange beak
    val beak = Path().apply {
        moveTo(cx - u * 0.08f, cy - u * 0.05f)
        lineTo(cx + u * 0.08f, cy - u * 0.05f)
        lineTo(cx, cy + u * 0.05f)
        close()
    }
    drawPath(beak, Color(0xFFFF9F1C))
}

fun DrawScope.drawFrog() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val green = Color(0xFF52C41A)

    // Pop-up eyes on top
    drawCircle(green, u * 0.14f, Offset(cx - u * 0.18f, cy - u * 0.20f))
    drawCircle(green, u * 0.14f, Offset(cx + u * 0.18f, cy - u * 0.20f))
    drawCircle(Color.White, u * 0.095f, Offset(cx - u * 0.18f, cy - u * 0.20f))
    drawCircle(Color.White, u * 0.095f, Offset(cx + u * 0.18f, cy - u * 0.20f))
    drawCuteEyes(Offset(cx - u * 0.18f, cy - u * 0.20f), Offset(cx + u * 0.18f, cy - u * 0.20f), u * 0.048f)

    // Wide cheerful frog head
    drawOval(green, Offset(cx - u * 0.34f, cy - u * 0.16f), Size(u * 0.68f, u * 0.48f))
    drawOval(Color(0xFFB7EB8F), Offset(cx - u * 0.24f, cy + u * 0.08f), Size(u * 0.48f, u * 0.21f))
    drawRosyCheeks(Offset(cx - u * 0.22f, cy + u * 0.06f), Offset(cx + u * 0.22f, cy + u * 0.06f), u * 0.055f)
    drawHappySmile(Offset(cx, cy + u * 0.06f), u * 0.30f, u * 0.16f, u * 0.032f)
}

fun DrawScope.drawOwl() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val plum = Color(0xFF8B5CF6)

    // Ear tufts
    val leftTuft = Path().apply {
        moveTo(cx - u * 0.25f, cy - u * 0.15f)
        lineTo(cx - u * 0.30f, cy - u * 0.36f)
        lineTo(cx - u * 0.08f, cy - u * 0.25f)
        close()
    }
    val rightTuft = Path().apply {
        moveTo(cx + u * 0.25f, cy - u * 0.15f)
        lineTo(cx + u * 0.30f, cy - u * 0.36f)
        lineTo(cx + u * 0.08f, cy - u * 0.25f)
        close()
    }
    drawPath(leftTuft, plum)
    drawPath(rightTuft, plum)

    // Chubby owl body
    drawOval(plum, Offset(cx - u * 0.30f, cy - u * 0.28f), Size(u * 0.60f, u * 0.64f))
    drawOval(Color(0xFFDDD6FE), Offset(cx - u * 0.20f, cy + u * 0.04f), Size(u * 0.40f, u * 0.28f))
    // Big wide owl spectacles
    drawCircle(Color.White, u * 0.135f, Offset(cx - u * 0.125f, cy - u * 0.06f))
    drawCircle(Color.White, u * 0.135f, Offset(cx + u * 0.125f, cy - u * 0.06f))
    drawCuteEyes(Offset(cx - u * 0.12f, cy - u * 0.06f), Offset(cx + u * 0.12f, cy - u * 0.06f), u * 0.058f)
    // Diamond beak
    val beak = Path().apply {
        moveTo(cx, cy - u * 0.02f)
        lineTo(cx + u * 0.065f, cy + u * 0.05f)
        lineTo(cx, cy + u * 0.12f)
        lineTo(cx - u * 0.065f, cy + u * 0.05f)
        close()
    }
    drawPath(beak, Color(0xFFFFB703))
}

fun DrawScope.drawBunny() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val bunnyCream = Color(0xFFFFF5F7)
    val bunnyOutline = Color(0xFFF3C6D3)

    // Tall bunny ears
    drawOval(bunnyOutline, Offset(cx - u * 0.22f, cy - u * 0.43f), Size(u * 0.16f, u * 0.36f))
    drawOval(bunnyOutline, Offset(cx + u * 0.06f, cy - u * 0.43f), Size(u * 0.16f, u * 0.36f))
    drawOval(bunnyCream, Offset(cx - u * 0.205f, cy - u * 0.415f), Size(u * 0.13f, u * 0.33f))
    drawOval(bunnyCream, Offset(cx + u * 0.075f, cy - u * 0.415f), Size(u * 0.13f, u * 0.33f))
    drawOval(Color(0xFFFFA6C1), Offset(cx - u * 0.175f, cy - u * 0.36f), Size(u * 0.07f, u * 0.22f))
    drawOval(Color(0xFFFFA6C1), Offset(cx + u * 0.105f, cy - u * 0.36f), Size(u * 0.07f, u * 0.22f))

    // Round fluffy face
    drawCircle(bunnyOutline, u * 0.27f, Offset(cx, cy + u * 0.10f))
    drawCircle(bunnyCream, u * 0.25f, Offset(cx, cy + u * 0.10f))
    drawCuteEyes(Offset(cx - u * 0.095f, cy + u * 0.06f), Offset(cx + u * 0.095f, cy + u * 0.06f), u * 0.038f)
    drawRosyCheeks(Offset(cx - u * 0.155f, cy + u * 0.14f), Offset(cx + u * 0.155f, cy + u * 0.14f), u * 0.048f)
    // Pink triangle nose
    drawOval(Color(0xFFFF6B9D), Offset(cx - u * 0.045f, cy + u * 0.11f), Size(u * 0.09f, u * 0.06f))
    drawHappySmile(Offset(cx, cy + u * 0.18f), u * 0.12f, u * 0.07f, u * 0.024f)
}
