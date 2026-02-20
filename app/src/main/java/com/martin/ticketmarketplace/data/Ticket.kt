package com.martin.ticketmarketplace.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tickets")
data class Ticket(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val eventId: Int,
    val userId: Int,
    val qrCodeUrl: String,
    val paymentMethod: String,
    val purchaseDate: Long
)