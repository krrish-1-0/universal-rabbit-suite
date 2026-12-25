package com.universalbrowser.app.data

data class InstalledWebApp(
    val id: String,
    val name: String,
    val url: String,
    val createdAt: Long = System.currentTimeMillis(),
    val iconUrl: String = "",
    val themeColor: String = "#38BDF8"
)
