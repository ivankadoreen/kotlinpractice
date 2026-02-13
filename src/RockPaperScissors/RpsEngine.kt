package RockPaperScissors

fun main() {

    val fighting = RpsEngine()
    fighting.fight()
}

class RpsEngine {

    fun fight() {
        var round = 1
        var userScore = 0
        var botScore = 0
        while (round < 4) {
            println(
                "\n--- Duel or get Wrecked ---"
                        + "\n\t\tRound #$round"
            )

            //TODO: Preguntar input y guardar input
            println(
                "Choose your weapon:" +
                        "\n\t 1) Rock" +
                        "\n\t 2) Paper" +
                        "\n\t 3) Scissors"
            )

            val arma = readlnOrNull()
            val userWeapon = arma?.toIntOrNull()

            val botsWeapon = Bots().botChooseWeapon()
            println(botsWeapon)

            if ((userWeapon == 1 && botsWeapon == "Rock") || (userWeapon == 2 && botsWeapon == "Paper")
                || (userWeapon == 3 && botsWeapon == "Scissors")
            ) {
                println("\nIt's a Draw!!")
            } else if ((userWeapon == 1 && botsWeapon == "Paper") || (userWeapon == 2 && botsWeapon == "Scissors")
                || (userWeapon == 3 && botsWeapon == "Rock")
            ) {
                println("\nYu-Gi-Oh Wins!!")
                botScore += 1
            } else {
                println("\nYou Win!!")
                userScore += 1
            }
            round += 1
        }
        if (userScore > botScore) {
            println("\n\t\t\tYou WIN the whole match")
        } else if (userScore == botScore) {
            println("\n\t\t\tNo match Winner Today!!")
        } else println("\n\t\t\tYu-Gi-Oh beat yo' ass!!")
    }
}