package Rpg

class Warrior (name: String): CharacterX(name, hp = 120, attack = 20, magic = 10) {
    override val listOfSkill: List<Skill> = listOf(PowerPunch(), Fireball())


}