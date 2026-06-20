package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val userId: String = "default_user",
    val appliedJobs: String = "", // Comma-separated job IDs
    val appliedEvents: String = "", // Comma-separated event IDs
    val accountTier: String = "FREE", // FREE, SILVER, GOLD
    val username: String = "Sudanese Farmer",
    val phone: String = "+249 912 345 678",
    val location: String = "Khartoum, Sudan",
    val passwordHash: String = "", // Saved securely for login
    val isRegistered: Boolean = false, // Distinguishes real members from guest profiles
    val farmSpecialization: String = "General Farming | زراعة عامة",
    val farmSizeFeddans: Int = 15
)
