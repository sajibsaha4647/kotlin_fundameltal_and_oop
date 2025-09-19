package com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation

class PersonSecondaryConstractor {

    var age: Int = 0
    var name : String = ""

    constructor( age: Int,  name: String){
        this.age = age
        this.name = name

    }

    fun introduce() {
        println("Hi, my name is $name and I am $age years old")
    }
}
