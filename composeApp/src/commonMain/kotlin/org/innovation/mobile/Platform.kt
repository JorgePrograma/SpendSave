package org.innovation.mobile

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform