package Rpg

interface Skill {
    val name: String
    fun execute(user: CharacterX, opponent: CharacterX): Int
}

abstract class Character(val name: String, var hp: Int, val attack: Int, val magic: Int) {
    abstract val listOfSkill: List<Skill>
    fun isAlive(): Boolean {
        return hp > 0
    }
    fun takeDamage(damage: Int) {
        hp -= damage //**this means: hp = hp - damage**
    }
    fun chooseRandomSkills(): Skill {
        return listOfSkill.random()
    }
}