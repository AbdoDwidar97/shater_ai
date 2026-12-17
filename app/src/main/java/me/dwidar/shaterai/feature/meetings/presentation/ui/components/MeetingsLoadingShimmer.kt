package me.dwidar.shaterai.feature.meetings.presentation.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

private const val PLACEHOLDER_CARD_COUNT = 5
private const val SHIMMER_DURATION_MILLIS = 1_200

/**
 * Loading placeholder for the meetings list: a label bar and cards with the same geometry as
 * [MeetingCard] whose bars sweep with an animated shimmer.
 */
@Composable
fun MeetingsLoadingShimmer(modifier: Modifier = Modifier) {
    val brush = rememberShimmerBrush()
    Column(
        // Decorative: nothing here should be read out or clicked.
        modifier = modifier.clearAndSetSemantics { },
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        ShimmerBar(
            brush = brush,
            width = 110.dp,
            height = 14.dp,
            modifier = Modifier.padding(start = 20.dp, top = 8.dp, end = 20.dp, bottom = 10.dp),
        )
        repeat(PLACEHOLDER_CARD_COUNT) {
            ShimmerCard(brush = brush, modifier = Modifier.padding(horizontal = 16.dp))
        }
    }
}

@Composable
private fun ShimmerCard(brush: Brush, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = ShaterElevation.Card,
        border = BorderStroke(ShaterElevation.CardBorder, MaterialTheme.colorScheme.outline),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(Modifier.size(48.dp).background(brush, CircleShape))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ShimmerBar(brush, width = 170.dp, height = 16.dp)
                ShimmerBar(brush, width = null, height = 12.dp)
                ShimmerBar(brush, width = 210.dp, height = 12.dp)
                ShimmerBar(brush, width = 90.dp, height = 10.dp)
            }
        }
    }
}

@Composable
private fun ShimmerBar(
    brush: Brush,
    width: Dp?,
    height: Dp,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.extraSmall,
) {
    Box(
        modifier = modifier
            .then(if (width != null) Modifier.width(width) else Modifier.fillMaxWidth())
            .height(height)
            .background(brush, shape),
    )
}

/** A highlight band sweeping left to right over the base placeholder color. */
@Composable
private fun rememberShimmerBrush(): Brush {
    val base = MaterialTheme.colorScheme.surfaceContainerHigh
    val highlight = MaterialTheme.colorScheme.surfaceContainerHighest
    val bandWidthPx = with(LocalDensity.current) { 240.dp.toPx() }
    val progress by rememberInfiniteTransition(label = "meetings-shimmer").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = SHIMMER_DURATION_MILLIS, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "meetings-shimmer-progress",
    )
    val startX = -bandWidthPx + progress * 3f * bandWidthPx
    return Brush.linearGradient(
        colors = listOf(base, highlight, base),
        start = Offset(startX, 0f),
        end = Offset(startX + bandWidthPx, 0f),
    )
}

@Preview(showBackground = true)
@Composable
private fun MeetingsLoadingShimmerPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsLoadingShimmer()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun MeetingsLoadingShimmerDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        MeetingsLoadingShimmer()
    }
}
