package com.example.myawesomeapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform