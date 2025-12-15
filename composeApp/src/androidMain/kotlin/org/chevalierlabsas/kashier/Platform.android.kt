package org.chevalierlabsas.kashier

import android.os.Build
import org.chevalierlabsas.kashier.core.Platform

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()