package me.dwidar.shaterai.feature.ui_kit_feature.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme

/**
 * Top app bar shared by every screen: 64dp tall, the wordmark at the start and an [actions]
 * slot at the end. Padding is 20dp at the start and 8dp at the end (flips in RTL).
 */
@Composable
fun ShaterTopAppBar(
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(64.dp)
            .padding(start = 20.dp, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ShaterBrandLogo(modifier = Modifier.weight(1f))
        actions()
    }
}

@Preview(showBackground = true)
@Composable
private fun ShaterTopAppBarPreview() {
    ShaterAITheme(darkTheme = false) {
        ShaterTopAppBar()
    }
}
