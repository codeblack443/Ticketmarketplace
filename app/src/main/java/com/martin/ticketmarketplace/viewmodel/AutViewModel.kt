package com.martin.ticketmarketplace.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.martin.ticketmarketplace.data.entites.User
import com.martin.ticketmarketplace.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    fun register(name: String, email: String, phone: String, password: String) {
        val user = User(name = name, email = email, phone = phone, password = password)
        viewModelScope.launch {
            repository.insertUser(user)
        }
    }

    fun login(identifier: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val user = repository.login(identifier, password)
            onResult(user != null)
        }
    }
}
