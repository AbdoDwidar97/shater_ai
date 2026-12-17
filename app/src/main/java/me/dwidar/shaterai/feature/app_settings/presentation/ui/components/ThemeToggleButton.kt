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

/** 48dp icon button: a moon in light mode (switch to dark), a sun in dark mode (switch to light). */
@Composable
fun ThemeToggleButton(
    isDarkTheme: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
        colors = IconButtonDefaults.iconButtonColors(contentColor = MaterialTheme.colorScheme.onSurface),
    ) {
        Icon(
            painter = painterResource(if (isDarkTheme) R.drawable.ic_light_mode else R.drawable.ic_dark_mode),
            contentDescription = stringResource(
                if (isDarkTheme) R.string.settings_switch_to_light else R.string.settings_switch_to_dark,
            ),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ThemeToggleButtonLightPreview() {
    ShaterAITheme(darkTheme = false) {
        ThemeToggleButton(isDarkTheme = false, onClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun ThemeToggleButtonDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        ThemeToggleButton(isDarkTheme = true, onClick = {})
    }
}
