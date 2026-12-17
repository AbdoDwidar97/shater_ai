package me.dwidar.shaterai.feature.meetings.presentation.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.R
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/** "All meetings · 6" label above the list. */
@Composable
fun MeetingsSectionLabel(
    count: Int,
    modifier: Modifier = Modifier,
) {
    Text(
        text = stringResource(R.string.meetings_section_label, count),
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 20.dp, top = 8.dp, end = 20.dp, bottom = 10.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun MeetingsSectionLabelPreview() {
    ShaterAITheme(darkTheme = false) {
        MeetingsSectionLabel(count = 6)
    }
}
