package open_closed.bien;

 class Weapon implements Attacker{

    int damage;
    int range;

     Weapon( int damage, int range) {

        this.damage = damage;
        this.range = range;
    }


     int getDamage() {
        return damage;
    }

     void setDamage(int damage) {
        this.damage = damage;
    }

     int getRange() {
        return range;
    }

     void setRange(int range) {
        this.range = range;
    }

 }
