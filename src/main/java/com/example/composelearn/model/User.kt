package com.example.composelearn.model

import com.google.gson.annotations.SerializedName

data class User(
    val name: String? = null,
    val id: Int? = 0,
    @SerializedName("username")
    val userName: String? = null,
    val email: String? = null,
    val completed: Boolean = false
    val company: Company,
    val address: Address,

)
data class Address(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: Geo
)

data class Geo(
    val lat: String,
    val lng: String
)

data class Company(
    val name: String,
    val catchPhrase: String,
    val bs: String
)