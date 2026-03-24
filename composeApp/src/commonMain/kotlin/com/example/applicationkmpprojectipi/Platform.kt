package com.example.applicationkmpprojectipi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform