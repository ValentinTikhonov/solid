package open_closed.bien;

public class GameBien {
    public static void main(String[] args) {

        Sword sword = new Sword(15,2);
        Character character = new Character("Warrior",sword);
        character.attack();
        Crossbow crossbow = new Crossbow( 40, 100);
       character.changeWeapon(crossbow);
       character.attack();



    }
}
