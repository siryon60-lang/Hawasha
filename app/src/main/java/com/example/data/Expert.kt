package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.JsonClass

@Entity(tableName = "experts")
@JsonClass(generateAdapter = true)
data class Expert(
    @PrimaryKey val id: Int,
    val nameEn: String,
    val nameAr: String,
    val specialtyEn: String,
    val specialtyAr: String,
    val bioEn: String,
    val bioAr: String,
    val locationEn: String,
    val locationAr: String,
    val rating: Double,
    val experienceYears: Int,
    val avatarDrawable: String,
    val isVerified: Boolean = true,
    val isApproved: Boolean = true
)
