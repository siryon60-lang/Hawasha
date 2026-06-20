package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.JsonClass

@Entity(tableName = "listings")
@JsonClass(generateAdapter = true)
data class Listing(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val price: Double,
    val category: String, // crops, livestock, machinery, seeds, services, land
    val location: String, // Khartoum, Al Jazirah, Al Qadarif, River Nile
    val promotionalTier: String, // FREE, SILVER, GOLD
    val phone: String,
    val ownerName: String,
    val imageUrl: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isApproved: Boolean = true
)
