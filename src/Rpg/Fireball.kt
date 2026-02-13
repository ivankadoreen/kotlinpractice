package Rpg

class Fireball : Skill {
    override val name = "Fireball"


    override fun execute(user: CharacterX, opponent: CharacterX): Int {
        //TODO:get the damage that fireball does and deals the opponent that amount of damage
        //val damage = user.attack * 1.3 //change to Int from the beginning **optimized**
        val damage = (user.magic * 1.3).toInt()
        opponent.takeDamage(damage)
        return damage
    }

}