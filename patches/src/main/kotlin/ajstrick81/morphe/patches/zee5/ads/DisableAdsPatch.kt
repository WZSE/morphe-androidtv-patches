package ajstrick81.morphe.patches.zee5.ads

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import ajstrick81.morphe.patches.zee5.shared.Constants
import ajstrick81.morphe.patches.zee5.shared.MediaPlayerAdLoaderFingerprint

@Suppress("unused")
val disableAdsPatch = bytecodePatch(
    name = "Disable ads",
    description = "Disables ad loading (Google IMA server-side ad insertion) " +
        "in the ZEE5 player. Content playback is unaffected.",
) {
    compatibleWith(Constants.COMPATIBILITY_ZEE5_TV)

    execute {
        MediaPlayerAdLoaderFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return-object v0
            """,
        )
    }
}
