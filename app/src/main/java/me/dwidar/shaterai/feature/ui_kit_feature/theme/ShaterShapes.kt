package me.dwidar.shaterai.feature.ui_kit_feature.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

internal val ShaterShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),   // small indicators
    small = RoundedCornerShape(10.dp),       // chips (date, duration, speakers)
    medium = RoundedCornerShape(16.dp),      // list rows, sheet items
    large = RoundedCornerShape(20.dp),       // meeting cards
    extraLarge = RoundedCornerShape(28.dp),  // extended FAB, bottom sheet top corners
)
