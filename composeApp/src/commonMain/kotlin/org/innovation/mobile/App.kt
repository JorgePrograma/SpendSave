package org.innovation.mobile

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.*
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.NavigatorDisposeBehavior
import cafe.adriel.voyager.transitions.SlideTransition
import org.innovation.mobile.ui.screens.NotasScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        Navigator(
            screen = NotasScreen,
            disposeBehavior = NavigatorDisposeBehavior(
                disposeSteps = false,
                disposeNestedNavigators = false
            )
        ) { navigator ->
            SlideTransition(navigator = navigator)
        }
    }
}
