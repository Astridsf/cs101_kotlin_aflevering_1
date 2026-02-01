package com.example.lib

/*
Write a Kotlin function named filterWordsByLength that takes in a list of strings
and a minimum length, and returns a list containing only the words that have a length greater
than or equal to the specified minimum length.

Use filter function and lambda expressions
 */


fun filterWordsByLength(listOfString: List<String>, minLength: Int): List<String> {
    return listOfString.filter { carWord ->
        carWord.length >= minLength
    }
}

fun main() {

    val cars = listOf(
        "BMW",
        "Mercedes",
        "Audi",
        "Volkswagen",
        "Toyota",
        "Lamborghini",
        "Ford"
    )

    //brugeren skal indtaste minimum længden på det ord de søger
    print("Enter minimum length: ")
    val minLength = readLine()!!.toInt()

    val result = filterWordsByLength(cars, minLength)

    println("Cars with at least $minLength characters:")
    println(result)
}


