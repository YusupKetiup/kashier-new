package org.chevalierlabsas.kashier.core

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform