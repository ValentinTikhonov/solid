package liskov_substitution_principles.mal;

public class MongoDatabase extends Database{

    //Este no tiene sentido porque jointables no se utiliza en Mongo


    @Override
    public void joinTables() {
            throw new Error("No hay tablas!"); //MAL!
    }
}
