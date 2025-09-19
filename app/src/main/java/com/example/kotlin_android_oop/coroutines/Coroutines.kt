package com.example.kotlin_android_oop.coroutines

import kotlinx.coroutines.delay

class Coroutines {

    suspend fun fetchData(): String {
        delay(1000)
        return "Data fetched successfully"

    }

    suspend fun fetchData2(): String {
        delay(1000)
        return "Data fetched successfully 2"
    }




}