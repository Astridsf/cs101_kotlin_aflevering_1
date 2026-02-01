package com.example.lib

/*
Write a Kotlin function named calculateAverage that takes
in a list of numbers and returns their average.
 */

/*
Kildehenvisning:
https://www.w3schools.com/kotlin/kotlin_arrays.php
 */

fun calculateAverage(numbers: List<Int>): Double{

var sum = 0

    numbers.forEach { number ->
        println(number)
        sum += number
    }
    return sum.toDouble()/numbers.size
}

fun main(){

val numbers = listOf(1, 4, 5, 6, 7, 7)
    val average = calculateAverage(numbers)
    println(average)
}

