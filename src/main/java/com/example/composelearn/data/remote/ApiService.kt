package com.example.composelearn.data.remote

import com.example.composelearn.model.User
import retrofit2.http.GET

interface ApiService{
    @GET("users")
    suspend fun fetchUsers(): List<User>
}