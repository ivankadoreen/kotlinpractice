package RockPaperScissors


class Bots() {
    val botWeapon = listOf("Rock", "Paper", "Scissors")

    fun botChooseWeapon(): String {
        println("\t\t--- Yu-Gi-Oh chooses a weapon: ---")
        val botChoose = botWeapon.random()
        return botChoose
    }
}
