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