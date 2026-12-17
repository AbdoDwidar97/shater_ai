package me.dwidar.shaterai

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import me.dwidar.shaterai.feature.ui_kit_feature.theme.ShaterAITheme
import me.dwidar.shaterai.navigation.ShaterNavHost

/** Single activity. It extends [AppCompatActivity] so per-app language and night mode work on every API level. */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShaterAITheme {
                ShaterNavHost()
            }
        }
    }
}
