package dev.tncyavci.embeddedstories.model

/** Stable, host-facing story model. Add fields only with defaults to preserve binary callers. */
data class Story(
    val id: String,
    val title: String,
    val mediaUrl: String,
    val durationMs: Long,
) {
    init {
        require(id.isNotBlank()) { "Story id must not be blank." }
        require(mediaUrl.startsWith("https://")) { "mediaUrl must use HTTPS." }
        require(durationMs in 1..120_000) { "durationMs must be between 1 and 120000." }
    }
}
