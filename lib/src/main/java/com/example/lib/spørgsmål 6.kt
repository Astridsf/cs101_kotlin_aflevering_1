package com.example.lib

/*
Write a program that takes your full name as input
and displays the abbreviations of the first and middle names
except the last name which is displayed as it is.
For example, if your name is Robert Brett Roser,
then the output should be R.B. Roser.
Or Benjamin Dalsgaard Hughes will be B.D. Hughes
 */

fun abbreviations(fullName: String): String{

    //Lav input om til en liste i stedet for en samlet string
    val nameSplit = fullName.split(" ")

//substring tager indtil - dvs. ikke inkluderet 1.
    val fname = nameSplit[0].substring(0,1)
    val mname = nameSplit[1].substring(0,1)
    val lname = nameSplit[2]

    return "$fname.$mname. $lname"
}

fun main() {
    print("Enter your full name: ")

    //laver variabel til inputtet
    val nameInput: String = readLine()!!

//kalder funktionen
    val result = abbreviations(nameInput)

    println(result)
}


