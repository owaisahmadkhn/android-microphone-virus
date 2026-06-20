package com.example.audiorecorder

object Config {
    // ── PUT YOUR LAPTOP IP HERE ──
    // Example: "http://192.168.1.100:8080/upload"
    // Find IP by running: ip addr show
    const val SERVER_URL = "http://13.53.133.247:8080/upload"

    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val UPLOAD_TIMEOUT_SECONDS  = 120L
    const val DELETE_AFTER_UPLOAD     = true
    const val MAX_UPLOAD_RETRIES      = 3
}