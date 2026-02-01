package com.example.lib
/*
Write a program that takes a numerical grade (0-100) as input and
prints out the corresponding american letter grade. Implement a function calculateGrade
that takes an integer parameter representing the grade and returns a string representing
the letter grade according to the following scale:

90-100: "A"
80-89: "B"
70-79: "C"
60-69: "D"
Below 60: "F"
 */

fun calculateGrade(grade: Int): String{

    if (grade<60){
        return "you got the grade F"
    }else if (grade<=69){
        return "you got the grade D"
    }else if (grade<=79){
        return "you got the grade C"
    } else if (grade<=89){
        return "you got the grade B"
    }else
        return "you got the grade A"
}

fun main() {

    print("Type a numerical grade from 1-100: ")
    val input: Int = readLine()!!.toInt()

    val result = calculateGrade(input)

    println(result)
}

