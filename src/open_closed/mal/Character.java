package open_closed.mal;

public class Character {

    String name;

    Weapon weapon;

     Character(String name, Weapon weapon) {
        this.name = name;
        this.weapon = weapon;
    }

     Weapon changeWeapon (Weapon weapon){
        return this.weapon = weapon;
    }

     void attack(){
        this.weapon.attack();
    }
}
