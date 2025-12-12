package liskov_substitution_principles.bien;


public class Main {
    public static void main(String[] args) {


        System.out.printf("Hello and welcome!");

        startApp( new MongoDatabase());
        startApp( new MySQLDatabase());
    }


    public static void startApp(Database database){
        database.connect();
    }
}