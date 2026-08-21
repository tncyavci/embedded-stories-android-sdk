package dev.tncyavci.embeddedstories

import dev.tncyavci.embeddedstories.model.Story
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StorySdkTest {
    private val story = Story("one", "Kick-off", "https://cdn.example.com/one.mp4", 8_000)

    @Test fun `only one playback session can be active`() = runTest {
        val sdk = StorySdk.create { listOf(story) }
        assertTrue(sdk.begin(story))
        assertFalse(sdk.begin(story))
        sdk.end(story.id)
        assertEquals(null, sdk.activeStoryId())
    }

    @Test fun `blank placement becomes a caller-visible failure`() = runTest {
        val sdk = StorySdk.create { listOf(story) }
        assertTrue(sdk.loadFeed(" ").isFailure)
    }
}
