package open_closed.bien;

public class Crossbow extends Weapon{

    Crossbow( int damage, int range) {
        super( damage, range);
    }

    public void attack(){

            System.out.println("Daño del taque con arco = " + this.damage);

    }
}
