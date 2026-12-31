package com.example.ui.art

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

fun DrawScope.drawCupcake() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Striped cupcake wrapper
    val cup = Path().apply {
        moveTo(cx - u * 0.26f, cy + u * 0.04f)
        lineTo(cx + u * 0.26f, cy + u * 0.04f)
        lineTo(cx + u * 0.19f, cy + u * 0.36f)
        lineTo(cx - u * 0.19f, cy + u * 0.36f)
        close()
    }
    drawPath(cup, Color(0xFFFFB703))
    drawLine(Color(0xFFFF8F00), Offset(cx - u * 0.09f, cy + u * 0.06f), Offset(cx - u * 0.07f, cy + u * 0.34f), u * 0.03f, StrokeCap.Round)
    drawLine(Color(0xFFFF8F00), Offset(cx + u * 0.09f, cy + u * 0.06f), Offset(cx + u * 0.07f, cy + u * 0.34f), u * 0.03f, StrokeCap.Round)

    // Fluffy pink frosting swirls
    val pink = Color(0xFFFF69B4)
    drawCircle(pink, u * 0.17f, Offset(cx - u * 0.14f, cy - u * 0.02f))
    drawCircle(pink, u * 0.17f, Offset(cx + u * 0.14f, cy - u * 0.02f))
    drawCircle(Color(0xFFFF8AC5), u * 0.19f, Offset(cx, cy - u * 0.11f))
    // Cherry on top!
    drawCircle(Color(0xFFE63946), u * 0.08f, Offset(cx, cy - u * 0.29f))
    drawCircle(Color.White.copy(alpha = 0.7f), u * 0.022f, Offset(cx - u * 0.025f, cy - u * 0.31f))
    // Sprinkles
    drawCircle(Color(0xFF4CC9F0), u * 0.026f, Offset(cx - u * 0.14f, cy - u * 0.08f))
    drawCircle(Color(0xFFFFEA00), u * 0.026f, Offset(cx + u * 0.13f, cy - u * 0.09f))
    drawCircle(Color.White, u * 0.026f, Offset(cx, cy - u * 0.17f))
    // Smiling cup face
    drawCuteEyes(Offset(cx - u * 0.08f, cy + u * 0.17f), Offset(cx + u * 0.08f, cy + u * 0.17f), u * 0.028f)
    drawHappySmile(Offset(cx, cy + u * 0.22f), u * 0.10f, u * 0.06f, u * 0.022f)
}

fun DrawScope.drawDonut() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Dough ring
    drawCircle(Color(0xFFF4A261), u * 0.34f, Offset(cx, cy))
    // Pink strawberry icing
    drawCircle(Color(0xFFFF5C8A), u * 0.305f, Offset(cx, cy - u * 0.01f))
    // Center donut hole
    drawCircle(Color(0xFFFFF0DB), u * 0.12f, Offset(cx, cy))
    // Rainbow sprinkles
    val sprinkles = listOf(
        Triple(Offset(cx - u * 0.18f, cy - u * 0.14f), Offset(cx - u * 0.12f, cy - u * 0.18f), Color(0xFFFFEA00)),
        Triple(Offset(cx + u * 0.10f, cy - u * 0.20f), Offset(cx + u * 0.18f, cy - u * 0.15f), Color(0xFF4CC9F0)),
        Triple(Offset(cx + u * 0.18f, cy + u * 0.06f), Offset(cx + u * 0.22f, cy + u * 0.13f), Color(0xFF72EFDD)),
        Triple(Offset(cx - u * 0.20f, cy + u * 0.08f), Offset(cx - u * 0.13f, cy + u * 0.15f), Color.White),
        Triple(Offset(cx - u * 0.03f, cy + u * 0.21f), Offset(cx + u * 0.05f, cy + u * 0.22f), Color(0xFFFFD166)),
    )
    sprinkles.forEach { (start, end, col) ->
        drawLine(col, start, end, u * 0.042f, StrokeCap.Round)
    }
}

fun DrawScope.drawIceCream() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Waffle cone
    val cone = Path().apply {
        moveTo(cx - u * 0.20f, cy + u * 0.03f)
        lineTo(cx + u * 0.20f, cy + u * 0.03f)
        lineTo(cx, cy + u * 0.42f)
        close()
    }
    drawPath(cone, Color(0xFFE9A84C))
    drawLine(Color(0xFFD08C2E), Offset(cx - u * 0.11f, cy + u * 0.09f), Offset(cx + u * 0.06f, cy + u * 0.26f), u * 0.022f)
    drawLine(Color(0xFFD08C2E), Offset(cx + u * 0.11f, cy + u * 0.09f), Offset(cx - u * 0.06f, cy + u * 0.26f), u * 0.022f)

    // Bottom mint scoop
    drawCircle(Color(0xFF64DFDF), u * 0.175f, Offset(cx, cy - u * 0.04f))
    // Top strawberry scoop
    drawCircle(Color(0xFFFF75A0), u * 0.165f, Offset(cx, cy - u * 0.22f))
    drawCuteEyes(Offset(cx - u * 0.065f, cy - u * 0.23f), Offset(cx + u * 0.065f, cy - u * 0.23f), u * 0.028f)
    drawHappySmile(Offset(cx, cy - u * 0.18f), u * 0.09f, u * 0.055f, u * 0.022f)
}

fun DrawScope.drawWatermelon() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Green rind semicircle
    drawArc(
        color = Color(0xFF2DC653),
        startAngle = 0f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.38f, cy - u * 0.28f),
        size = Size(u * 0.76f, u * 0.68f),
    )
    // White inner rind
    drawArc(
        color = Color(0xFFE9FCEB),
        startAngle = 0f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.33f, cy - u * 0.23f),
        size = Size(u * 0.66f, u * 0.58f),
    )
    // Juicy red flesh
    drawArc(
        color = Color(0xFFFF4D6D),
        startAngle = 0f,
        sweepAngle = 180f,
        useCenter = true,
        topLeft = Offset(cx - u * 0.29f, cy - u * 0.19f),
        size = Size(u * 0.58f, u * 0.50f),
    )
    // Little seeds
    val seeds = listOf(
        Offset(cx - u * 0.16f, cy + u * 0.04f),
        Offset(cx - u * 0.07f, cy + u * 0.16f),
        Offset(cx + u * 0.07f, cy + u * 0.16f),
        Offset(cx + u * 0.16f, cy + u * 0.04f),
    )
    seeds.forEach { s ->
        drawOval(ArtInk, Offset(s.x - u * 0.022f, s.y - u * 0.032f), Size(u * 0.044f, u * 0.064f))
    }
    drawCuteEyes(Offset(cx - u * 0.07f, cy - u * 0.01f), Offset(cx + u * 0.07f, cy - u * 0.01f), u * 0.028f)
    drawHappySmile(Offset(cx, cy + u * 0.05f), u * 0.10f, u * 0.055f, u * 0.022f)
}

fun DrawScope.drawCookie() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Warm golden cookie with cute bite shadow
    drawCircle(Color(0xFFD9944A), u * 0.34f, Offset(cx, cy))
    drawCircle(Color(0xFFE8AB62), u * 0.31f, Offset(cx - u * 0.01f, cy - u * 0.01f))
    // Chocolate chips
    val choco = Color(0xFF5C3420)
    drawCircle(choco, u * 0.052f, Offset(cx - u * 0.15f, cy - u * 0.14f))
    drawCircle(choco, u * 0.045f, Offset(cx + u * 0.14f, cy - u * 0.15f))
    drawCircle(choco, u * 0.050f, Offset(cx + u * 0.17f, cy + u * 0.12f))
    drawCircle(choco, u * 0.045f, Offset(cx - u * 0.16f, cy + u * 0.14f))
    drawCircle(choco, u * 0.038f, Offset(cx, cy - u * 0.21f))
    // Cute smiling face in center
    drawCuteEyes(Offset(cx - u * 0.08f, cy - u * 0.01f), Offset(cx + u * 0.08f, cy - u * 0.01f), u * 0.034f)
    drawRosyCheeks(Offset(cx - u * 0.14f, cy + u * 0.06f), Offset(cx + u * 0.14f, cy + u * 0.06f), u * 0.042f)
    drawHappySmile(Offset(cx, cy + u * 0.07f), u * 0.12f, u * 0.07f, u * 0.025f)
}

fun DrawScope.drawLollipop() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Stick
    drawLine(Color(0xFFE0D9EC), Offset(cx, cy + u * 0.06f), Offset(cx, cy + u * 0.42f), u * 0.07f, StrokeCap.Round)
    drawLine(Color.White, Offset(cx, cy + u * 0.06f), Offset(cx, cy + u * 0.42f), u * 0.048f, StrokeCap.Round)

    // Rainbow candy spiral
    val candyY = cy - u * 0.11f
    drawCircle(Color(0xFFFF5D73), u * 0.28f, Offset(cx, candyY))
    drawCircle(Color(0xFFFFD166), u * 0.21f, Offset(cx, candyY), style = Stroke(u * 0.055f))
    drawCircle(Color(0xFF4CC9F0), u * 0.13f, Offset(cx, candyY), style = Stroke(u * 0.055f))
    drawCircle(Color.White, u * 0.055f, Offset(cx, candyY))
    // Glossy shine
    drawArc(
        color = Color.White.copy(alpha = 0.7f),
        startAngle = 210f,
        sweepAngle = 55f,
        useCenter = false,
        topLeft = Offset(cx - u * 0.22f, candyY - u * 0.22f),
        size = Size(u * 0.44f, u * 0.44f),
        style = Stroke(u * 0.032f, cap = StrokeCap.Round),
    )
}

fun DrawScope.drawPancakes() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Plate
    drawOval(Color(0xFFCFD8DC), Offset(cx - u * 0.39f, cy + u * 0.17f), Size(u * 0.78f, u * 0.18f))
    // 3 fluffy stacked pancakes
    drawOval(Color(0xFFE09F3E), Offset(cx - u * 0.31f, cy + u * 0.05f), Size(u * 0.62f, u * 0.21f))
    drawOval(Color(0xFFF4B942), Offset(cx - u * 0.30f, cy - u * 0.06f), Size(u * 0.60f, u * 0.20f))
    drawOval(Color(0xFFFFCA5A), Offset(cx - u * 0.29f, cy - u * 0.17f), Size(u * 0.58f, u * 0.20f))

    // Golden syrup drip
    drawOval(Color(0xFFB55D0A), Offset(cx - u * 0.18f, cy - u * 0.14f), Size(u * 0.36f, u * 0.12f))
    drawOval(Color(0xFFB55D0A), Offset(cx + u * 0.08f, cy - u * 0.08f), Size(u * 0.07f, u * 0.18f))
    drawOval(Color(0xFFB55D0A), Offset(cx - u * 0.13f, cy - u * 0.08f), Size(u * 0.06f, u * 0.13f))

    // Melting butter pat
    drawRoundRect(Color(0xFFFFF176), Offset(cx - u * 0.09f, cy - u * 0.23f), Size(u * 0.18f, u * 0.11f), CornerRadius(u * 0.03f))
    drawCuteEyes(Offset(cx - u * 0.07f, cy + u * 0.04f), Offset(cx + u * 0.07f, cy + u * 0.04f), u * 0.028f)
    drawHappySmile(Offset(cx, cy + u * 0.09f), u * 0.10f, u * 0.05f, u * 0.022f)
}

fun DrawScope.drawPineapple() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Leafy green crown
    val leafGreen = Color(0xFF38B000)
    val centerLeaf = Path().apply {
        moveTo(cx, cy - u * 0.42f)
        lineTo(cx + u * 0.09f, cy - u * 0.14f)
        lineTo(cx - u * 0.09f, cy - u * 0.14f)
        close()
    }
    val leftLeaf = Path().apply {
        moveTo(cx - u * 0.20f, cy - u * 0.34f)
        lineTo(cx, cy - u * 0.14f)
        lineTo(cx - u * 0.14f, cy - u * 0.10f)
        close()
    }
    val rightLeaf = Path().apply {
        moveTo(cx + u * 0.20f, cy - u * 0.34f)
        lineTo(cx + u * 0.14f, cy - u * 0.10f)
        lineTo(cx, cy - u * 0.14f)
        close()
    }
    drawPath(leftLeaf, Color(0xFF2B9348))
    drawPath(rightLeaf, Color(0xFF2B9348))
    drawPath(centerLeaf, leafGreen)

    // Golden pineapple body
    drawOval(Color(0xFFFFB703), Offset(cx - u * 0.24f, cy - u * 0.16f), Size(u * 0.48f, u * 0.54f))
    // Subtle crisscross marks
    drawLine(Color(0xFFE08E00), Offset(cx - u * 0.14f, cy - u * 0.04f), Offset(cx + u * 0.14f, cy + u * 0.24f), u * 0.02f)
    drawLine(Color(0xFFE08E00), Offset(cx + u * 0.14f, cy - u * 0.04f), Offset(cx - u * 0.14f, cy + u * 0.24f), u * 0.02f)
    drawCuteEyes(Offset(cx - u * 0.08f, cy + u * 0.07f), Offset(cx + u * 0.08f, cy + u * 0.07f), u * 0.032f)
    drawRosyCheeks(Offset(cx - u * 0.135f, cy + u * 0.14f), Offset(cx + u * 0.135f, cy + u * 0.14f), u * 0.04f)
    drawHappySmile(Offset(cx, cy + u * 0.14f), u * 0.11f, u * 0.065f, u * 0.024f)
}

fun DrawScope.drawCherry() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Curved green stems
    val stemL = Path().apply {
        moveTo(cx - u * 0.17f, cy + u * 0.10f)
        quadraticTo(cx - u * 0.14f, cy - u * 0.22f, cx + u * 0.02f, cy - u * 0.34f)
    }
    val stemR = Path().apply {
        moveTo(cx + u * 0.17f, cy + u * 0.12f)
        quadraticTo(cx + u * 0.18f, cy - u * 0.16f, cx + u * 0.02f, cy - u * 0.34f)
    }
    drawPath(stemL, Color(0xFF38B000), style = Stroke(u * 0.045f, cap = StrokeCap.Round))
    drawPath(stemR, Color(0xFF38B000), style = Stroke(u * 0.045f, cap = StrokeCap.Round))
    // Leaf
    drawOval(Color(0xFF52B788), Offset(cx + u * 0.02f, cy - u * 0.36f), Size(u * 0.22f, u * 0.12f))

    // Twin shiny red cherries
    val red = Color(0xFFE63946)
    drawCircle(red, u * 0.175f, Offset(cx - u * 0.17f, cy + u * 0.17f))
    drawCircle(red, u * 0.175f, Offset(cx + u * 0.17f, cy + u * 0.19f))
    drawCircle(Color.White.copy(alpha = 0.65f), u * 0.042f, Offset(cx - u * 0.23f, cy + u * 0.11f))
    drawCircle(Color.White.copy(alpha = 0.65f), u * 0.042f, Offset(cx + u * 0.11f, cy + u * 0.13f))
    // Cute smiles on cherries
    drawCuteEyes(Offset(cx - u * 0.21f, cy + u * 0.17f), Offset(cx - u * 0.13f, cy + u * 0.17f), u * 0.022f)
    drawCuteEyes(Offset(cx + u * 0.13f, cy + u * 0.19f), Offset(cx + u * 0.21f, cy + u * 0.19f), u * 0.022f)
}

fun DrawScope.drawMilkshake() {
    val u = minOf(size.width, size.height)
    val cx = size.width / 2f
    val cy = size.height / 2f

    // Striped straw
    drawLine(Color(0xFF4CC9F0), Offset(cx + u * 0.06f, cy - u * 0.16f), Offset(cx + u * 0.16f, cy - u * 0.40f), u * 0.065f, StrokeCap.Round)
    // Tall strawberry glass
    val glass = Path().apply {
        moveTo(cx - u * 0.22f, cy - u * 0.05f)
        lineTo(cx + u * 0.22f, cy - u * 0.05f)
        lineTo(cx + u * 0.15f, cy + u * 0.38f)
        lineTo(cx - u * 0.15f, cy + u * 0.38f)
        close()
    }
    drawPath(glass, Color(0xFFFF8FAB))
    // Whipped cream puff
    drawCircle(Color.White, u * 0.14f, Offset(cx - u * 0.10f, cy - u * 0.08f))
    drawCircle(Color.White, u * 0.14f, Offset(cx + u * 0.10f, cy - u * 0.08f))
    drawCircle(Color.White, u * 0.145f, Offset(cx, cy - u * 0.17f))
    // Cherry
    drawCircle(Color(0xFFE63946), u * 0.065f, Offset(cx - u * 0.06f, cy - u * 0.29f))
    // Cute face on glass
    drawCuteEyes(Offset(cx - u * 0.075f, cy + u * 0.13f), Offset(cx + u * 0.075f, cy + u * 0.13f), u * 0.028f)
    drawHappySmile(Offset(cx, cy + u * 0.19f), u * 0.10f, u * 0.06f, u * 0.022f)
}
