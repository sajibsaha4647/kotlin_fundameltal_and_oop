package com.example.kotlin_android_oop.inheritance_and_polimorphosom

open class Animal {
    val name :String = "tommy"
    val age : Int = 23 ;

    open fun soundOf(){
        println("$name is barking")
    }

}