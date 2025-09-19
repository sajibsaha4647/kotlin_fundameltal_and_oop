package com.example.kotlin_android_oop

import ConsoleLogger
import Service
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation.Person
import com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation.PersonEncapsulation
import com.example.kotlin_android_oop.ClassesWithConstractorAndEncapsulation.PersonSecondaryConstractor
import com.example.kotlin_android_oop.abstraction.Circle
import com.example.kotlin_android_oop.coroutines.Coroutines
import com.example.kotlin_android_oop.dataClass.UserInfo
import com.example.kotlin_android_oop.inheritance_and_polimorphosom.Animal
import com.example.kotlin_android_oop.inheritance_and_polimorphosom.Dog
import com.example.kotlin_android_oop.interfaceClass.ClassImplementOne
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.json.JSONArray

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var age: Int = 10;
        var name: String = "Rashed"
        var isMarried: Boolean = false
        var salary: Double = 10000.0
        var gender: Char = 'M'
        var hobbies: Array<String> = arrayOf("Football", "Cricket", "Coding")//Immutable array
        var friends: List<String> = listOf("A", "B", "C") //Immutable list
        var friends2: MutableList<String> = mutableListOf("A", "B", "C")//Mutable list
        var friends3: Set<String> = setOf("A", "B", "C")//Immutable set
        var friends4: MutableSet<String> = mutableSetOf("A", "B", "C")//Mutable set
        var friends5: Map<String, Int> = mapOf("A" to 1, "B" to 2, "C" to 3)
        var friends6: MutableMap<String, Int> = mutableMapOf("A" to 1, "B" to 2, "C" to 3)
        var friends7: Pair<String, Int> = Pair("A", 1)
        var friends8: Triple<String, Int, Boolean> = Triple("A", 1, true)

        var myListHere: MutableList<Any> = mutableListOf("A", 1, true)
        myListHere.add("sajib")
        println("checking my list here: ${myListHere}");
        myFUnction(1,2);

        var myListsHereooo: MutableList<Any> = mutableListOf("sajib","Rony","Rashed",1,2,false)

        myListsHereooo.removeAt(0)
        myListsHereooo.add(0,"hi")

        println("checking my list here000: $myListsHereooo");


        //loop statement
        for(i in myListsHereooo){
            println("checking my list here000: $i");
        }

        for(i in 1..10){
            println("checking my list here000: $i");
        }

        for(i in 1 until 10){
            println("checking my list here000: $i");
        }

        for(i in 10 downTo 1){
            println("checking my list here000: $i");
        }

        for(i in 10 downTo 1 step 2){
            println("checking my list here000: $i");
        }

        //when statement
        val day =3 ;

        when(day) {
            1 -> println("Monday")
            2 -> println("Tuesday")
            3 -> println("Wednesday")
            in 4..6 -> println("Other weekday")
            else -> println("Weekend")
        }

        //higher order function
        fun operate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
            return operation(a, b)
        }

        // Lambda to pass as parameter
        val sum = { x: Int, y: Int -> x + y }
        val result = operate(5, 3, sum)

        println(result) // 8
        //higher order function end

        //here is some nullsafety
        val names:String?

        val namety: String? = null
        //val length = namety!!.length  // 💥 Throws NPE

        //here is some nullsafety

        //coroutines
        val coroutines = Coroutines()
        runBlocking {
            launch(Dispatchers.Default) {
                println("Running on Default Dispatcher: ${Thread.currentThread().name}")
            }

            launch(Dispatchers.IO) {
                println("Running on IO Dispatcher: ${Thread.currentThread().name}")
            }

//            launch(Dispatchers.Main) {
//                println("Running on Main Dispatcher: ${Thread.currentThread().name}")
//            }
        }
        runBlocking {
            launch {
                val data = coroutines.fetchData()
                println(data)
            }
            launch {
                val data = coroutines.fetchData2()
                println(data)
            }


            val job = launch {
                repeat(5) { i ->
                    println("Coroutine running $i")
                    delay(500L)
                }
            }

            delay(1500L)
            println("Canceling coroutine")
            job.cancelAndJoin()
            println("Done")
        }


        //coroutines end

        val namesList = mutableMapOf("name" to "sajib", "name2" to "rony","age" to 23);
       val myinfo: MutableMap<String, Any> = mutableMapOf()
        val json = """
            [
              { "id": 1, "name": "Rashed" },
              { "id": 2, "name": "Sajib" },
              { "id": 3, "name": "Sohana" }
            ]
            """

        val jsonArray = JSONArray(json)

        println(jsonArray)

        for (i in 0 until jsonArray.length()){
            val obj = jsonArray.getJSONObject(i)

            val id = obj.get("id")
            val name = obj.get("name")

            println("id: $id, name: $name")
        }

        val json2 = """
[
  { "id": 1, "name": "Rashed", "obj": ["Task1", "Task2"] },
  { "id": 2, "name": "Sajib", "obj": ["Task3"] },
  { "id": 3, "name": "Sohana", "obj": ["Task4", "Task5", "Task6"] }
]
"""

        var jsonNewArray = JSONArray(json2)



        for (i in 0 until jsonNewArray.length()){

            val obj = jsonNewArray.getJSONObject(i)

            obj.put("newTask", "here") // Add a new key-value pair to the JSON object

            var id = obj.get("id")
            var name = obj.get("name")

            println("id: $id, name: $name")

            var objInnerArray = obj.getJSONArray("obj")

            objInnerArray.put("newTask") // Add a new key-value pair to the JSON object

            println("objInnerArray: $objInnerArray")

            var newOneItem = objInnerArray.get(0)

            println("newOneItem: $newOneItem")

        }
        println(myName("Sajib saha"))

        //=====start oop here=====//

        //simple classes and constractor
        var person = Person("Rashed", 23)
        person.introduce()
        var personSecondary = PersonSecondaryConstractor(23, "Rashed");
        personSecondary.introduce();

        //Encapsulation
        var personencapsulation = PersonEncapsulation("sajib saha", 23)
        personencapsulation.introduce("tommy",12);
        personencapsulation.getAge()

//        Inheritance classes and polymorphism
        var animal = Animal();
        animal.soundOf();

        var dog = Dog();
        dog.soundOf();
        dog.run(animal);

        //abstraction
        var circle = Circle();
//        circle.myName("here this was for name")
        circle.area(3.23)
        circle.information("my name is sajib",12)
        //interfaceInfo
        var classImplementOne = ClassImplementOne(1, 100.0)
        classImplementOne.Driver()
        classImplementOne.Passenger()
        classImplementOne.recharge(100.0)
        classImplementOne.getId()
        //delation class
        val service = Service(ConsoleLogger())
        service.log("Hello Kotlin")  // Delegated to ConsoleLogger

        //data Class
        val user1 = UserInfo(1, "Sajib")
        val user2 = UserInfo(1, "Sajib")

        println(user1)            // User(id=1, name=Sajib)
        println(user1 == user2)   // true, automatically checks equality
        val user3 = user1.copy(name = "Rashed")
        println(user3)            // User(id=1, name=Rashed)
        //end data Class



    }
    fun myFUnction(a : Int,b: Int){
        var result: Int = a+b ;
        println("The result is $result")
    }

    fun myName(name: String): String {
        return name;
    }


}