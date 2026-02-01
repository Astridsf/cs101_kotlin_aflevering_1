package com.example.lib

/*
1.
A person is elligible to vote if his/her age is greater than or equal to 18.
Define a method to find out if he/she is elligible to vote. Let the user input their age.
Get inspiration in the terminal output below:

Please enter your age
6
You are not eligible to vote
 */

fun ageToVote(age: Int): String { //Jeg fortæller mine funktion at den skal retunerer String

    if (age >= 18){
        return "you are elligible to vote"
    }else{
        return "you are not elligible to vote"
    }
}

fun main(){

    print ("Enter your age: ")
    val ageInput: Int = readLine()!!.toInt()

    println(ageToVote(ageInput))
}

