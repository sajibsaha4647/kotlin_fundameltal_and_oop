package com.example.kotlin_android_oop.interfaceClass

class ClassImplementOne(private val id:Int,private var batteryLevel: Double) : Driver, Passenger, Identifiable,RechargeAble{
    override fun Driver() {
        if (batteryLevel > 0) {
            println("Car is driving")
            batteryLevel -= 10
        } else {
            println("Battery empty! Please charge.")
        }
    }

    override fun Passenger() {
        if (batteryLevel > 0) {
            println("Car is driving with passengers")
            batteryLevel -= 10
        } else {
            println("Bus empty! Please charge.")
        }
    }

    override fun getId(): Int {
        return  id ;
    }

    override fun recharge(amount: Double) {
        println("Car recharged. Battery level: $batteryLevel%")
        batteryLevel += amount


        println("Car charged. Battery level: $batteryLevel%")
    }

}