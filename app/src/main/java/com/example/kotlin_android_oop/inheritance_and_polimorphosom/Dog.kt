package com.example.kotlin_android_oop.inheritance_and_polimorphosom

class Dog : Animal() {

    override fun soundOf(){
        println("new animal is barking");
    }

    fun run(animal: Animal){
        animal.soundOf();
    }



}