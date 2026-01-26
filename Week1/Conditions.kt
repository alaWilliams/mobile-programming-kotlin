// Declare a variable and assign random number between -10 to 10 to it. Print number and message if number is negative, zero, or positive. 

fun main() {
    val random: Int = (-10..10).random()
if (random === 0) {
        println("$random\nZero")
    } else if (random > 0) {
        println("$random\nPositive")
    } else {
        println("$random\nNegative")
    }
}