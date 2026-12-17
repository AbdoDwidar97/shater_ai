package me.dwidar.shaterai.feature.ui_kit_feature.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

/**
 * Modal bottom sheet in the SHATER AI style: 28dp top corners, flat, a 36x4dp handle, and
 * 16dp side / 32dp bottom content padding with 6dp between rows.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShaterBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val extraLarge = MaterialTheme.shapes.extraLarge
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = extraLarge.copy(bottomStart = CornerSize(0.dp), bottomEnd = CornerSize(0.dp)),
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = ShaterElevation.Sheet,
        scrimColor = MaterialTheme.colorScheme.scrim,
        dragHandle = {
            Box(
                Modifier
                    .padding(top = 20.dp, bottom = 10.dp)
                    .size(width = 36.dp, height = 4.dp)
                    .background(MaterialTheme.colorScheme.outline, RoundedCornerShape(2.dp)),
            )
        },
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            content = content,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ShaterBottomSheetPreview() {
    ShaterAITheme(darkTheme = false) {
        ShaterBottomSheet(onDismissRequest = {}) {
            Text(text = "Sheet title", style = MaterialTheme.typography.titleLarge)
            ShaterSheetOptionRow(label = "Option A", selected = true, onClick = {})
            ShaterSheetOptionRow(label = "Option B", selected = false, onClick = {})
        }
    }
}
