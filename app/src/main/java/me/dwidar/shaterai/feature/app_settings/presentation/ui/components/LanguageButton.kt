package me.dwidar.shaterai.feature.app_settings.presentation.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import me.dwidar.shaterai.R
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/** 48dp icon button that opens the language sheet. */
@Composable
fun LanguageButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
        colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.onSurface),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_translate),
            contentDescription = stringResource(R.string.settings_change_language),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LanguageButtonPreview() {
    ShaterAITheme(darkTheme = false) {
        LanguageButton(onClick = {})
    }
}
