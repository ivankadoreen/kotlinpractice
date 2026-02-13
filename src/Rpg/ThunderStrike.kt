package Rpg

class ThunderStrike : Skill {
    override val name = "Thunder Striker"

    override fun execute(user: CharacterX, opponent: CharacterX): Int {
        //TODO:Calculate damage, apply to opponent and return damage
        val damage = user.magic * 2
        opponent.takeDamage(damage)
        return damage
    }
}