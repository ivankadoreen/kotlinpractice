package RockPaperScissors


class Bots() {
    val botWeapon = listOf("Rock", "Paper", "Scissors")

    fun botChooseWeapon(): String {
        println("\t\t--- Yu-Gi-Oh's weapon is ---")
        val botChoose = botWeapon.random()
        return botChoose
    }
}
