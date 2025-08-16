package com.dtoanng.downconv

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform