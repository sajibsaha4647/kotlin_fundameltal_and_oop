package com.example.kotlin_android_oop.SealdClass

sealed class Result

data class Success(val data: String) : Result()
data class Error(val message: String) : Result()
object Loading : Result() // Singleton object

fun handleResult(result: Result) {
    when (result) {
        is Success -> println("Success: ${result.data}")
        is Error -> println("Error: ${result.message}")
        Loading -> println("Loading...")
    }
}
