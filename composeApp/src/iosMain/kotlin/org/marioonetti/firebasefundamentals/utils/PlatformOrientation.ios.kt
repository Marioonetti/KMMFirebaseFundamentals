package org.marioonetti.firebasefundamentals.utils

import androidx.compose.runtime.Composable

@Composable
actual fun rememberScreenOrientation(): ScreenOrientation {
    // For now, returning a default value for iOS.
    // A full implementation would require observing orientation changes.
    return ScreenOrientation.Portrait
}
