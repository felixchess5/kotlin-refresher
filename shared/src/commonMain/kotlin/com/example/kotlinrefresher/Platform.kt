package com.example.kotlinrefresher

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform