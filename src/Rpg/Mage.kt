package Rpg

class Mage (name: String): Character(name, hp = 80, attack = 10, magic = 25){
    override val listOfSkill: List<Skill> = listOf(Fireball(), ThunderStrike())
}