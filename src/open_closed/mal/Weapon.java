package open_closed.mal;

public class Weapon {
    String type;
    int damage;
    int range;

    public Weapon(String type, int damage, int range) {
        this.type = type;
        this.damage = damage;
        this.range = range;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

     void attack(){
        System.out.println("Daño del taque con espada = " + this.damage);

        // para añadir nueva funcionalidad hay que cambiar el método
        // que rompe el principio de closed to updates

        if (this.getType().equals("sword")){
            System.out.println("Daño del taque con espada = " + this.damage);
        }

        if(this.getType().equals("crossbow")){
            System.out.println("Daño del taque con arco = " + this.damage);
        }

        // Para mejorar el comportamiento vamos a sacar el método attack
        // al interface attcker y así será totalmente independiente

        //y para cada tipo del arma crearemos su clase
    }
}
