package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "direct_messages")
data class DirectMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val chatPartnerName: String,
    val chatPartnerPhone: String,
    val sender: String, // "FARMER" or "PARTNER"
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val attachmentUri: String? = null,
    val attachmentType: String? = null // "IMAGE", "DOCUMENT", "LOCATION"
)
