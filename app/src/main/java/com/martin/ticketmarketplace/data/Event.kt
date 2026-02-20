package com.martin.ticketmarketplace.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class Event(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val venue: String,
    val dateStart: Long,
    val dateEnd: Long,
    val price: Double,
    val environment: String,
    val parkingInfo: String,
    val gasStation: String,
    val mapUrl: String,
    val posterUrl: String,
    val videoUrl: String,
    val organizerId: Int,
    val latitude: Double,
    val longitude: Double,
    val isVerified: Boolean = false,
    val parkingLat: Double,
    val parkingLng: Double,
    val gasLat: Double,
    val gasLng: Double
)