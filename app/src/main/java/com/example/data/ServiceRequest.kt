package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.JsonClass

@Entity(tableName = "service_requests")
@JsonClass(generateAdapter = true)
data class ServiceRequest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val requesterName: String,
    val phone: String,
    val serviceType: String, // "machinery_rental", "land_preparation", "crop_harvesting", "irrigation_setup", "pest_control"
    val serviceTypeCustom: String = "", // custom name if other is selected
    val location: String, // Khartoum, Al Jazirah, Al Qadarif, River Nile
    val details: String,
    val preferredDate: String,
    val budget: Double,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "PENDING" // PENDING, APPROVED, COMPLETED
)
