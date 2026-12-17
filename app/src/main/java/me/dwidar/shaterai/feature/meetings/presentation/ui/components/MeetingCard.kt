package me.dwidar.shaterai.feature.meetings.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.meetings.domain.entity.MeetingEntity
import me.dwidar.shaterai.feature.meetings.presentation.ui.preview.previewMeetings
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

/**
 * A meeting row: avatar, one-line title, two-line summary and an accent metadata line.
 * Titles and summaries are meeting content and keep their own text direction; [metaText]
 * follows the app language.
 */
@Composable
fun MeetingCard(
    meeting: MeetingEntity,
    metaText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = ShaterElevation.Card,
        border = BorderStroke(ShaterElevation.CardBorder, MaterialTheme.colorScheme.outline),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            MeetingAvatar()
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = meeting.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = meeting.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = metaText,
                    style = MaterialTheme.typography.labelSmall,
                    color = ShaterAITheme.extendedColors.metaText,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MeetingCardPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingCard(
            meeting = previewMeetings().first(),
            metaText = "Today · 42 min",
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun MeetingCardDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        MeetingCard(
            meeting = previewMeetings()[1],
            metaText = "Yesterday · 1 h 15 min",
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
