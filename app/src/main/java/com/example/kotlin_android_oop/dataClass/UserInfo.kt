package com.example.kotlin_android_oop.dataClass

data class UserInfo(val id: Int, val name: String) {}


data class Address(val city: String, val country: String)
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val isActive: Boolean,
    val address: Address
)

val user = User(1, "Sajib", "sajib@example.com", true, Address("Dhaka", "Bangladesh"))

// Update nested object
val updatedUser = user.copy(address = user.address.copy(city = "Chittagong"))
//println(updatedUser)
