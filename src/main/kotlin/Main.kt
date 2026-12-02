package org.example

import java.io.File

fun main() {
    println("Run!")

    val route: String = "roygbv"
    var distance = 0
    var position = 0

    File("src/main/resources/input.txt").forEachLine {instructions  ->
        instructions.forEach { instruction ->
            do {
                position++
                distance++
            } while (route[position % route.length] != instruction)
        }
    }

    println(distance)
}