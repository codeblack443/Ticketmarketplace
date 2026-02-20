package com.martin.ticketmarketplace


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.martin.ticketmarketplace.data.Event
import com.martin.ticketmarketplace.data.Ticket
import com.martin.ticketmarketplace.data.dao.EventDao
import com.martin.ticketmarketplace.data.dao.TicketDao

@Database(entities = [Event::class, Ticket::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun eventDao(): EventDao
    abstract fun ticketDao(): TicketDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ticket_marketplace.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}