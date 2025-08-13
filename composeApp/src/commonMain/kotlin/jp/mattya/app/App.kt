package jp.mattya.app

import androidx.compose.runtime.Composable
import jp.mattya.app.theme.AppTheme
import jp.mattya.app.ui.MainScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
internal fun App() = AppTheme {
    MainScreen()
}
