package liskov_substitution_principles.bien;

public class MySQLDatabase extends RelationalDatabases {
    @Override
    public void connect() {
        super.connect();
    }

    @Override
    public void read() {
        super.read();
    }

    @Override
    public void write() {
        super.write();
    }


}
