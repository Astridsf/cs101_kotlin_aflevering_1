package com.example.lib

/*
Write a program that prints the numbers from 1 to 100.

- But for multiples of three print “Fizz”instead of the number
- and for the multiples of five print “Buzz”. For numbers which
are multiples of both three and five print “FizzBuzz”.
 */

fun main() {

    for (i in 1..100) {
        when {
            i % 3 == 0 && i % 5 == 0 -> println("FizzBuzz")
            i % 5 == 0 -> println("Buzz")
            i % 3 == 0 -> println("Fizz")
            else -> println(i)
        }
    }
}