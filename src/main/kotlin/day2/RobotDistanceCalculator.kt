package no.bspoke.skatt2.day3

import java.io.File

fun main() {
    val program = File("src/main/kotlin/day2/puzzleInput2.txt").readLines().first();

    val pos = "roygbv"
    var cur = 0
    var total = 0
    for (c in program.trim()) {
        println("c:$c")
        val t = pos.indexOf(c)
        println("t:$t")
        println("curr:$cur")
        total += ((t - cur - 1).mod(6)) + 1
        cur = t
    }
    println(total)


}

