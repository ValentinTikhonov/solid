package liskov_substitution_principles.mal;

public class MySQLDatabase extends Database{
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

    @Override
    public void joinTables() {
        super.joinTables();
    }
}
