package com.martin.ticketmarketplace.viewmodel



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.martin.ticketmarketplace.data.User
import com.martin.ticketmarketplace.data.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    fun addUser(user: User) {
        viewModelScope.launch {
            repository.addUser(user)
        }
    }
}