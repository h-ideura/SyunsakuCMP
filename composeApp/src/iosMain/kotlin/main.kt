import androidx.compose.ui.window.ComposeUIViewController
import jp.mattya.app.App
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController = ComposeUIViewController { App() }
