package ajstrick81.morphe.patches.zee5.analytics

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import ajstrick81.morphe.patches.zee5.shared.Constants
import ajstrick81.morphe.patches.zee5.shared.FirebaseInitFingerprint

@Suppress("unused")
val disableFirebasePatch = bytecodePatch(
    name = "Disable Firebase analytics",
    description = "Prevents Firebase Analytics from initializing, stopping " +
        "event and user-property reporting to Google.",
) {
    compatibleWith(Constants.COMPATIBILITY_ZEE5_TV)

    execute {
        FirebaseInitFingerprint.method.addInstructions(
            0,
            "return-void",
        )
    }
}
