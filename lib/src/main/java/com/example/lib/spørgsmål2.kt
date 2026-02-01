package com.example.lib

/*
Define two functions to print the maximum and the minimum number respectively among three numbers

val max : Int = getMax(1,18,8);

val min : Int = getMin(1,18,-8);

println(max); //18
println(min); //-8
 */

fun getMax(a: Int, b: Int, c: Int): Int {
    return maxOf(a, b, c)

}

fun getMin(a: Int, b: Int, c: Int): Int {
    return minOf(a, b, c)
}

fun main(){

    val max : Int = getMax(1,18,8);
    val min : Int = getMin(1,18,-8);

    println(max);
    println(min);
}
