package me.dwidar.shaterai.feature.ui_kit_feature.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.R
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterElevation

/**
 * The primary extended floating action button: 56dp tall, fully rounded, tinted brand shadow.
 * Padding is 18dp before the icon and 22dp after the label, with a 10dp gap.
 */
@Composable
fun ShaterExtendedFab(
    text: String,
    iconResId: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    val shape = MaterialTheme.shapes.extraLarge
    val shadowColor = ShaterAITheme.extendedColors.fabShadow
    Surface(
        onClick = onClick,
        modifier = modifier
            .shadow(
                // CSS blur radius maps to roughly half as much Material elevation.
                elevation = ShaterElevation.FabShadowBlur / 2,
                shape = shape,
                ambientColor = shadowColor,
                spotColor = shadowColor,
            )
            .semantics { contentDescription?.let { this.contentDescription = it } },
        shape = shape,
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
    ) {
        Row(
            modifier = Modifier
                .height(56.dp)
                .padding(start = 18.dp, end = 22.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                painter = painterResource(iconResId),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
            )
            Text(text = text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ShaterExtendedFabPreview() {
    ShaterAITheme(darkTheme = false) {
        ShaterExtendedFab(
            text = "New meeting",
            iconResId = R.drawable.ic_add,
            onClick = {},
            modifier = Modifier.padding(24.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0F1626)
@Composable
private fun ShaterExtendedFabDarkPreview() {
    ShaterAITheme(darkTheme = true) {
        ShaterExtendedFab(
            text = "New meeting",
            iconResId = R.drawable.ic_add,
            onClick = {},
            modifier = Modifier.padding(24.dp),
        )
    }
}
