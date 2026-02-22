package com.example.composelearn.ui.graph

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composelearn.R
import kotlin.math.cos
import kotlin.math.sin

@Composable
    fun SunRise(
        sunriseMinutes: Int,
        sunsetMinutes: Int,
        currentMinutes: Int,
        sunriseText: String = "6:12 AM",
        sunsetText: String = "5:24 PM"
    ) {
        val targetProgress = calculateSunProgress(
            sunriseMinutes,
            sunsetMinutes,
            currentMinutes
        )

        val animatedProgress = remember { Animatable(0f) }

        LaunchedEffect(targetProgress) {
            animatedProgress.animateTo(
                targetValue = targetProgress,
                animationSpec = tween(durationMillis = 3000) // 3second delay
            )
        }

        val progress = animatedProgress.value

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Sunrise / Sunset",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = Color(0xFF0288D1),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                ) {
                    Canvas(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        val strokeWidth = 3f
                        val width = size.width
                        val height = size.height

                        // The arc to be a semi-circle centered at the bottom of the canvas
                        val radius = width * 0.45f
                        val centerX = width / 2
                        val centerY = height * 0.85f // Baseline position

                        val arcRect = Rect(
                            centerX - radius,
                            centerY - radius,
                            centerX + radius,
                            centerY + radius
                        )

                        val startAngle = 180f
                        val sweepAngle = 180f

                        // Baseline
                        drawLine(
                            color = Color(0xFFE0E0E0),
                            start = Offset(centerX - radius - 20f, centerY),
                            end = Offset(centerX + radius + 20f, centerY),
                            strokeWidth = 2f
                        )

                        // Progress Shaded Area
                        if (progress > 0f) {
                            val path = Path().apply {
                                moveTo(centerX - radius, centerY)
                                // Draw arc up to current progress
                                arcTo(
                                    rect = arcRect,
                                    startAngleDegrees = 180f,
                                    sweepAngleDegrees = 180f * progress,
                                    forceMoveTo = false
                                )
                                // Line down to baseline
                                val currentAngle = Math.toRadians((180f + 180f * progress).toDouble())
                                val endX = centerX + radius * cos(currentAngle).toFloat()
                                lineTo(endX, centerY)
                                close()
                            }

                            drawPath(
                                path = path,
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF03A9F4).copy(alpha = 0.15f),
                                        Color(0xFF03A9F4).copy(alpha = 0.05f)
                                    ),
                                    startY = centerY - radius,
                                    endY = centerY
                                )
                            )
                        }

                        // Dotted Arc
                        drawArc(
                            color = Color(0xFF03A9F4),
                            startAngle = startAngle,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            style = Stroke(
                                width = strokeWidth,
                                cap = StrokeCap.Round,
                                pathEffect = PathEffect.dashPathEffect(
                                    floatArrayOf(8f, 8f),
                                    0f
                                )
                            ),
                            size = Size(radius * 2, radius * 2),
                            topLeft = Offset(centerX - radius, centerY - radius)
                        )

                        // Sunrise Dot
                        drawCircle(
                            color = Color(0xFF03A9F4),
                            radius = 8f,
                            center = Offset(centerX - radius, centerY)
                        )

                        // Sunset Dot
                        drawCircle(
                            color = Color(0xFF03A9F4),
                            radius = 8f,
                            center = Offset(centerX + radius, centerY)
                        )

                        // Sun Icon position
                        val angle = Math.toRadians(
                            (startAngle + sweepAngle * progress).toDouble()
                        )

                        val sunX = centerX + radius * cos(angle).toFloat()
                        val sunY = centerY + radius * sin(angle).toFloat()

                        // Draw Sun Icon (Circle + Rays)
                        val sunRadius = 12f
                        drawCircle(
                            color = Color(0xFF03A9F4),
                            radius = sunRadius,
                            center = Offset(sunX, sunY)
                        )

                        // Rays
                        val rayCount = 8
                        val rayLength = 8f
                        val rayStart = sunRadius + 4f
                        for (i in 0 until rayCount) {
                            val rayAngle = Math.toRadians((i * (360f / rayCount)).toDouble())
                            val startRayX = sunX + rayStart * cos(rayAngle).toFloat()
                            val startRayY = sunY + rayStart * sin(rayAngle).toFloat()
                            val endRayX = sunX + (rayStart + rayLength) * cos(rayAngle).toFloat()
                            val endRayY = sunY + (rayStart + rayLength) * sin(rayAngle).toFloat()

                            drawLine(
                                color = Color(0xFF03A9F4),
                                start = Offset(startRayX, startRayY),
                                end = Offset(endRayX, endRayY),
                                strokeWidth = 3f,
                                cap = StrokeCap.Round
                            )
                        }
                    }
                }

                // Bottom Info
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.album_icon),
                            contentDescription = null,
                            tint = Color(0xFFBCAAA4),
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Sunrise",
                                color = Color(0xFF751C1C),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = sunriseText,
                                color = Color(0xFF263238),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    // Sunset Info
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Sunset",
                                color = Color(0xFF751C1C),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = sunsetText,
                                color = Color(0xFF263238),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.album_icon),
                            contentDescription = null,
                            tint = Color(0xFFBCAAA4),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }
    }

    fun calculateSunProgress(
        sunriseMinutes: Int,
        sunsetMinutes: Int,
        currentMinutes: Int
    ): Float {
        if (currentMinutes < sunriseMinutes) return 0f
        if (currentMinutes > sunsetMinutes) return 1f
        return (currentMinutes - sunriseMinutes).toFloat() / (sunsetMinutes - sunriseMinutes)
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F5F5)
@Composable
fun SunRisePreview() {
    Box(modifier = Modifier.padding(16.dp)) {
        SunRise(
            sunriseMinutes = 6 * 60 + 24,   // 6:12 AM
            sunsetMinutes = 17 * 60 + 24,   // 5:24 PM
            currentMinutes = 2 * 60         // 9:00 AM (~30% progress)
        )
    }
}
