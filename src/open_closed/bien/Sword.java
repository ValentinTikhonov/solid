package open_closed.bien;

public class Sword extends Weapon{
    Sword( int damage, int range) {
        super( damage, range);
    }

    public void attack() {
        System.out.println("Daño del taque con espada = " + this.damage);

    }
}
