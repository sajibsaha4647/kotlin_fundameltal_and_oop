package com.example.kotlin_android_oop.interfaceClass

interface Driver {
    fun Driver();
}

interface Passenger {
    fun Passenger();
}

interface RechargeAble{
    fun recharge(amount: Double);
}

interface Identifiable {
    fun getId(): Int
}

