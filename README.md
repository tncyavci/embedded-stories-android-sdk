# Embedded Stories Android SDK

An independent Android SDK portfolio project demonstrating the engineering constraints of embedding a media feed inside another team's application: a compact public API, lifecycle-safe playback ownership, explicit input validation, consumer R8 rules, a Compose sample, and CI-tested behavior.

This is an independent portfolio project; it is not affiliated with a third-party product.

## Run

```bash
./gradlew test lint
./gradlew :sample:assembleDebug
```

## Quick start

```kotlin
val sdk = StorySdk.create { placementId -> api.load(placementId) }
val result = sdk.loadFeed("home")
result.getOrThrow().firstOrNull()?.let { story ->
    if (sdk.begin(story)) {
        // Attach a Media3 player in the host-owned UI, then call sdk.end(story.id).
    }
}
```

## Design choices

- The public facade is intentionally small; callers can migrate through additive model fields.
- The SDK does not own an Activity, ViewModel, analytics provider, or network stack. That keeps host lifecycle and privacy decisions explicit.
- `begin`/`end` is mutex-protected so rapid lifecycle events cannot create two active sessions.
- HTTPS-only media and bounded durations fail early with actionable messages.

## Next production increments

1. Add Media3 player adapters behind an opt-in artifact.
2. Publish signed AARs to Maven Central with semantic versioning and binary-compatibility checks.
3. Add instrumentation tests against a host sample for rotation, backgrounding and R8 minification.
