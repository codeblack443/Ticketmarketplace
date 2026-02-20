package com.martin.ticketmarketplace.data.dao



import androidx.room.*
import com.martin.ticketmarketplace.data. User

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): User?
}