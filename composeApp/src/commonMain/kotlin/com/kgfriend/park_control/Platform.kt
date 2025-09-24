package com.kgfriend.park_control

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform