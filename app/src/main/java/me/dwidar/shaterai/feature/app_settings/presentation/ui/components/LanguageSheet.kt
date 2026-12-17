package me.dwidar.shaterai.feature.app_settings.presentation.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.R
import me.dwidar.shaterai.feature.app_settings.domain.entity.AppLanguageEntity
import me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterBottomSheet
import me.dwidar.shaterai.feature.ui_kit_feature.components.ShaterSheetOptionRow
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/** Bottom sheet listing the supported languages; [selected] is marked with a check. */
@Composable
fun LanguageSheet(
    selected: AppLanguageEntity,
    onSelect: (AppLanguageEntity) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ShaterBottomSheet(onDismissRequest = onDismiss, modifier = modifier) {
        Text(
            text = stringResource(R.string.settings_language_title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
        )
        AppLanguageEntity.entries.forEach { language ->
            ShaterSheetOptionRow(
                label = stringResource(language.labelRes()),
                selected = language == selected,
                onClick = { onSelect(language) },
            )
        }
    }
}

private fun AppLanguageEntity.labelRes(): Int = when (this) {
    AppLanguageEntity.ENGLISH -> R.string.settings_language_english
    AppLanguageEntity.ARABIC -> R.string.settings_language_arabic
}

@Preview(showBackground = true)
@Composable
private fun LanguageSheetPreview() {
    ShaterAITheme(darkTheme = false) {
        LanguageSheet(selected = AppLanguageEntity.ENGLISH, onSelect = {}, onDismiss = {})
    }
}
