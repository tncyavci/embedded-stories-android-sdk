package dev.tncyavci.embeddedstories

import dev.tncyavci.embeddedstories.model.Story
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Deliberately small facade for host apps. The state machine prevents a stale callback from
 * restarting a story after the host has stopped it during a lifecycle transition.
 */
class StorySdk private constructor(private val source: StorySource) {
    private val mutex = Mutex()
    private var activeStoryId: String? = null

    suspend fun loadFeed(placementId: String): Result<List<Story>> = runCatching {
        require(placementId.isNotBlank()) { "placementId must not be blank." }
        source.fetchStories(placementId)
    }

    suspend fun begin(story: Story): Boolean = mutex.withLock {
        if (activeStoryId != null) return false
        activeStoryId = story.id
        true
    }

    suspend fun end(storyId: String) = mutex.withLock {
        if (activeStoryId == storyId) activeStoryId = null
    }

    suspend fun activeStoryId(): String? = mutex.withLock { activeStoryId }

    companion object { fun create(source: StorySource): StorySdk = StorySdk(source) }
}

fun interface StorySource { suspend fun fetchStories(placementId: String): List<Story> }
