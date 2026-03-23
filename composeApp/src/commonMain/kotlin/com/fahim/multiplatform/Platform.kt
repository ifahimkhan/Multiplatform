package com.fahim.multiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform