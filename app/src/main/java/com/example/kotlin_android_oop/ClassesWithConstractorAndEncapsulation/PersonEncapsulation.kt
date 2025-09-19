package com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation

 class PersonEncapsulation(private var name: String = "sajib", private var age: Int = 121)  {



    fun introduce(name: String, age: Int) {
        this.name = name
        this.age = age
        println("Hi, my name is $name and I am $age years old")
    }

    fun getName(): String {
        return name
    }

    fun getAge(): Int {
        return age
    }

    fun setName(name: String) {
        this.name = name
    }

    fun setAge(age: Int) {
        this.age = age

    }
}