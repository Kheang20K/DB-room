package com.example.architecturalpatterns

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(app: Application): AndroidViewModel(app){
    private val userDao = DataBaseProvider.getDatabase(app).userDao()

    private val _user = MutableStateFlow<List<User>>(emptyList())
    val users = _user.asStateFlow()

    init {
        loadUsers()
    }

    fun addUser(name: String,age: Int) = viewModelScope.launch{
        viewModelScope.launch {
            userDao.insertUser(User(name = name, age = age))
            loadUsers()
        }
    }

    fun deleteUser(user: User)= viewModelScope.launch{
        viewModelScope.launch {
            userDao.deleteUser(user)
            loadUsers()
        }
    }

    private fun loadUsers() = viewModelScope.launch{
        viewModelScope.launch {
            _user.value = userDao.getAllUsers()
        }

    }
}