package org.example

import java.io.File

fun main() {
    println("Run!")

    val route: String = "roygbv"
    var distance = 0
    var position = 0
    val colors: MutableMap<Char, Int> = mutableMapOf()
    var bestColor = ' '
    var maxDistance = 0

    File("src/main/resources/input.txt").forEachLine { instructions ->
        instructions.forEach { instruction ->
            colors[instruction] = (colors[instruction] ?: 0) + 1
        }
    }

    while (colors.values.any { it > 0 }) {
        maxDistance = 0
        bestColor = ' '
        route.forEach { color ->
            val count = colors[color] ?: 0

            if (count > 0) {
                var tempPosition = position
                var tempDistance = 0

                do {
                    tempPosition++
                    tempDistance++
                } while (route[tempPosition % route.length] != color)

                if (tempDistance > maxDistance) {
                    maxDistance = tempDistance
                    bestColor = color
                }
            }
        }
        distance += maxDistance
        position = (position + maxDistance) % route.length

        colors[bestColor] = (colors[bestColor] ?: 0) - 1
    }

    println(distance)
}