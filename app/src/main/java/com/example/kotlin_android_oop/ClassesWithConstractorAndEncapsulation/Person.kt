package com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation



class Person( val name: String,val age: Int) {

    fun introduce(){
        println("Hi, I am $name and I am $age years old.")
    }
}