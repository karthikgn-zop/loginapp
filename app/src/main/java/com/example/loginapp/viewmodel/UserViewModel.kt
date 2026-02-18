package com.example.loginapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class UserViewModel : ViewModel() {

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _age = MutableStateFlow("")
    val age: StateFlow<String> = _age

    private val _sport = MutableStateFlow("")
    val sport: StateFlow<String> = _sport

    fun updateUser(name: String, age: String, sport: String) {
        _name.value = name
        _age.value = age
        _sport.value = sport
    }
}
