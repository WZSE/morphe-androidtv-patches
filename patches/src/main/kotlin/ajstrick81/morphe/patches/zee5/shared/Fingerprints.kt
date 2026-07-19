package ajstrick81.morphe.patches.zee5.shared

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

internal object AnalyticsTrackEventFingerprint : Fingerprint(
    definingClass = "Lcom/zee5/android/analytics/data/DefaultAnalytics;",
    name = "trackEvent",
)

internal object CleverTapInitFingerprint : Fingerprint(
    definingClass = "Lcom/zee5/android/analytics/data/trackers/clevertap/DefaultCleverTapAnalytics;",
    name = "initCleverTap",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = listOf(),
)

internal object FirebaseInitFingerprint : Fingerprint(
    definingClass = "Lcom/zee5/android/analytics/data/trackers/firebase/DefaultFirebaseAnalytics;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    returnType = "V",
    parameters = listOf(
        "Lcom/google/firebase/analytics/FirebaseAnalytics;",
        "Lkotlinx/coroutines/CoroutineScope;",
        "Lcom/zee5/android/analytics/data/trackers/EventsFlowProvider;",
    ),
)

internal object MediaPlayerAdLoaderFingerprint : Fingerprint(
    definingClass = "Lcom/zee/mediaplayer/exo/ZMediaPlayerImpl;",
    name = "getServerSideAdLoader",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL),
    returnType = "Landroidx/media3/exoplayer/ima/ImaServerSideAdInsertionMediaSource\$AdsLoader;",
    parameters = listOf(),
)
