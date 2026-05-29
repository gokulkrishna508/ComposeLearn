package com.example.composelearn.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composelearn.data.repository.UserInfoRepository
import com.example.composelearn.model.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(private val repository: UserInfoRepository) :
    ViewModel() {
    private val _users = MutableStateFlow<List<User>>(emptyList())
    val getUsers = _users.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun getUserData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _users.value = repository.getUserInfo()
            } catch (e: Exception) {
                e.printStackTrace()
            }

            _isLoading.value = false
        }
    }
}