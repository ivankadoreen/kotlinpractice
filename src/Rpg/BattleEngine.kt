package Rpg

fun main() {

    val mage = MageX("Soraka")
    val warrior = Warrior("Lucian")

    BattleEngine.fight(mage, warrior)
}

object BattleEngine {
    fun fight(user: CharacterX, opponent: CharacterX) {
        println("Battle Starts: ${user.name} vs ${opponent.name}")

        var attacker = user
        var defender = opponent
        while (attacker.isAlive() && defender.isAlive()) {
            val skill = attacker.chooseRandomSkills()
            val damage = skill.execute(attacker, defender)
            println("Attacker ${attacker.name} used ${skill.name} causing $damage amount of damage")
            println("${defender.name} ${defender.hp}")


            if (!defender.isAlive()) {
                println("${defender.name} DIED!!!")
            }
            val fighter = attacker
            attacker = defender
            defender = fighter
        }

    }
}


class MageX(name: String) : CharacterX(name, hp = 80, attack = 10, magic = 25) {
    override val listOfSkill: List<Skill> = listOf(Fireball(), ThunderStrike())
}

abstract class CharacterX(val name: String, var hp: Int, val attack: Int, val magic: Int) {
    abstract val listOfSkill: List<Skill>
    fun isAlive(): Boolean {
        return hp > 0
    }

    fun takeDamage(damage: Int) {
        hp -= damage //**this means: hp = hp - damage**

        if (hp < 0){
            hp = 0
        }

    }


    fun chooseRandomSkills(): Skill {
        return listOfSkill.random()
    }
}