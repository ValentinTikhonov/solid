package open_closed.bien;

 class Character {

    String name;

    Weapon weapon;

    public Character(String name, Weapon weapon) {
        this.name = name;
        this.weapon = weapon;
    }

     void changeWeapon (Weapon weapon){
         this.weapon = weapon;
     }

     void attack(){
        this.weapon.attack();
    }
}
