package dev.tncyavci.embeddedstories.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import dev.tncyavci.embeddedstories.StorySdk
import dev.tncyavci.embeddedstories.model.Story

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sdk = StorySdk.create { listOf(Story("welcome", "Welcome", "https://example.com/welcome.mp4", 5_000)) }
        setContent { MaterialTheme { Text("Embedded Stories sample ready: ${sdk != null}") } }
    }
}
