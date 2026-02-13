package Rpg

class PowerPunch : Skill {
    override val name = "Power Punch"

    override fun execute(user: CharacterX, opponent: CharacterX): Int {
        //TODO: Calculate damage, apply to opponent, return damage
        val damage = user.attack + 10
        opponent.takeDamage(damage)
        return damage
    }
}