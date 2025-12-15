package org.chevalierlabsas.kashier

import org.chevalierlabsas.kashier.core.Platform

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}

actual fun getPlatform(): Platform = JVMPlatform()