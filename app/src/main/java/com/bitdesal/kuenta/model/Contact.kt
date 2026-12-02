package com.bitdesal.kuenta.model

data class Contact(
    val id: String,
    val name: String,
    val initials: String,
    val handleOrNumber: String,
    val isRecent: Boolean = false,
    val avatarUrl: String? = null
)
