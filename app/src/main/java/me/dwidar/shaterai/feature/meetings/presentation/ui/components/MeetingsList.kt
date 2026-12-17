package me.dwidar.shaterai.feature.meetings.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.meetings.domain.model.Meeting
import me.dwidar.shaterai.feature.meetings.presentation.ui.format.MeetingMetaFormatter
import me.dwidar.shaterai.feature.meetings.presentation.ui.preview.previewMeetings
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/** Scrolling list of [MeetingCard]s; the 110dp bottom padding keeps the last card clear of the FAB. */
@Composable
fun MeetingsList(
    meetings: List<Meeting>,
    onMeetingClick: (meetingId: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val resources = LocalContext.current.resources
    val formatter = remember(resources) { MeetingMetaFormatter(resources) }
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 110.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(items = meetings, key = { it.id }) { meeting ->
            MeetingCard(
                meeting = meeting,
                metaText = formatter.format(meeting.recordedAtEpochMillis, meeting.duration),
                onClick = { onMeetingClick(meeting.id) },
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MeetingsListPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsList(meetings = previewMeetings(), onMeetingClick = {})
    }
}
