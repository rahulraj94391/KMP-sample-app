package com.example.myawesomeapp.util

/**
 * Multiplatform Logger using expect/actual pattern.
 * Each platform provides its own implementation.
 */
expect object Logger {
    fun d(tag: String, message: String)
    fun e(tag: String, message: String, throwable: Throwable? = null)
    fun i(tag: String, message: String)
    fun w(tag: String, message: String)
}

