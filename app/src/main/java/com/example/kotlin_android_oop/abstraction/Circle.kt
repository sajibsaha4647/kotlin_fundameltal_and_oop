package com.example.kotlin_android_oop.abstraction

class Circle : Shape() {
    override fun area(radius: Double): Double {
        val areaInfo = 3.1416*radius*radius
        println("Circle area ${3.1416*radius*radius}")
       return  areaInfo
    }

//    override fun myName(name: String): String {
//        println("Circle name ${name}");
//       val name:String = name ;
//        return name
//    }


    override fun information(name: String, age: Int): Any {
        println("Circle name ${name}");
        println("Circle name ${age}");
        var manyInfo:MutableMap<String,Any> = mutableMapOf()
        manyInfo.put(name,name)
        manyInfo.put(age.toString(),age)
        println("Circle manyInfo ${manyInfo}");
        return manyInfo
    }


}