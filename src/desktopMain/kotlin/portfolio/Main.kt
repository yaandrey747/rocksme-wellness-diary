package portfolio
import androidx.compose.runtime.remember
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest=::exitApplication,title="RocksMe · Wellness diary example") {
        DiaryScreen(remember { InMemoryDiaryRepository() })
    }
}
