package no.bspoke.skatt2.day1

import java.io.File

fun main() {
    val input = File("src/main/kotlin/day1/puzzleInput1.txt").readLines();


    //part1
    //737=7, 671=6, 120=6
        val countDescending = input.groupingBy { it }.eachCount()
           .entries.sortedByDescending { it.value }
            .associate { it.key to it.value }
            .keys.take(3)
            .map { it.toInt() }
            .reduce { acc, i -> acc * i  }

        println(countDescending)
    //59343240

    //part2
    val countAsending = input.groupingBy { it }.eachCount()
        .entries.sortedBy { it.value }
        .associate { it.key to it.value }
        .keys.take(3)
        .map { it.toInt() }
        .reduce { acc, i -> acc * i  }

        println(countAsending)



}

