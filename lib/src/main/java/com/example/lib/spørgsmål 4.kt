package com.example.lib

/*
Write a method that returns if a user has input a valid CPR number.

A valid CPR number has:

10 Digits.

The first 2 digits are not above 31.

The middle 2 digits are not above 12.

The method returns true if the CPR number is valid, false if it is not.
 */

fun main(){
    println ("insert CPR number: ")
    val cprInput = readLine()!!

    println(isValid(cprInput))
}

fun isValid(cpr: String): Boolean {

    val checkLength = cpr.length
    val day = cpr.substring(0, 2).toInt()
    val month = cpr.substring(2, 4).toInt()

    when {
        checkLength != 10 -> return false
        day >= 31 -> return false
        month >= 12 -> return false
        else -> return true
    }
}