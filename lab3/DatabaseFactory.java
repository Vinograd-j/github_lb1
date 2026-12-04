package lab3;

interface DatabaseConnection {

    String connect();

    void query(String query);

    void disconnect();

}

class PostgresSQL implements DatabaseConnection {

    @Override
    public String connect() {
        return "POSTGRES URL";
    }

    @Override
    public void query(String query) {
        System.out.println("executed postgresql query: " + query);
    }

    @Override
    public void disconnect() {
        System.out.println("disconnected postgresql service");
    }

}

class MySQLServer implements DatabaseConnection {

    @Override
    public String connect() {
        return "MYSQL URL";
    }

    @Override
    public void query(String query) {
        System.out.println("executed mysql query: " + query);
    }

    @Override
    public void disconnect() {
        System.out.println("disconnected mysql service");
    }

}

public abstract class DatabaseFactory {

    public abstract DatabaseConnection createConnection();

     public void executeQuery(String query) {
         DatabaseConnection connection = createConnection();

         connection.connect();
         connection.query(query);
         connection.disconnect();
     }
}

class PostgresFactory extends DatabaseFactory {
    @Override
    public DatabaseConnection createConnection() {
        return new PostgresSQL();
    }
}

class MySQLFactory extends DatabaseFactory {
    @Override
    public DatabaseConnection createConnection() {
        return new MySQLServer();
    }
}

class UserService {

    private final DatabaseFactory database;

    public UserService(DatabaseFactory database) {
        this.database = database;
    }

    public void findAll() {
        database.executeQuery("SELECT * FROM USERS");
    }

}
