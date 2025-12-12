package open_closed.mal;

public class Game {
    public static void main(String[] args) {

        Weapon sword = new Weapon("sword",15,2);
        Character character = new Character("Warrior",sword);
        Weapon crossbow = new Weapon("crossbow", 40, 100);
       character.attack();
       character.changeWeapon(crossbow);
       character.attack();



    }
}
