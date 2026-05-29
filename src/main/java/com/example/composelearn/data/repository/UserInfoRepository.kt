package com.example.composelearn.data.repository

import com.example.composelearn.data.remote.ApiService
import com.example.composelearn.model.User
import javax.inject.Inject

class UserInfoRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getUserInfo() : List<User> {
        return apiService.fetchUsers()
    }
}