package com.martin.ticketmarketplace.data.repository



import com.martin.ticketmarketplace.data.dao.UserDao
import com.martin.ticketmarketplace.data.User

class UserRepository(private val userDao: UserDao) {
    suspend fun addUser(user: User) = userDao.insertUser(user)
    suspend fun getUser(id: Int) = userDao.getUserById(id)
}