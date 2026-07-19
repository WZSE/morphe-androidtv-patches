package ajstrick81.morphe.patches.zee5.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_ZEE5_TV = Compatibility(
        packageName = "com.graymatrix.did",
        name = "ZEE5 Android TV",
        description = "ZEE5: Movies, TV Shows, Series (Android TV)",
        apkFileType = ApkFileType.APKM_REQUIRED,
        appIconColor = 0x1c1c28,
        signatures = setOf(
            "95bb7db483e1090f7221540638cdffad06b9f1d5ebc7501dc5d9f737a89b19a8"
        ),
        targets = listOf(
            AppTarget(
                version = "5.78.8",
                minSdk = 21,
            ),
        ),
    )
}
