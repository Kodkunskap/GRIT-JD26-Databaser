package se.apiva;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Database {

    private static final Properties PROPS = loadProperties();
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/mydatabase?sslMode=REQUIRED";

    private Database() {}   // Dold konstruktor -> det går inte att instansiera klassen

    public static Connection getConnection() throws SQLException {

        String url = setting("DB_URL", "db.url", DEFAULT_URL);
        String user = setting("DB_USER", "db.user", null);
        String password = setting("DB_PASSWORD", "db.password", null);

        if (user == null || password == null) {
            throw new SQLException("Användarnamn eller lösenord saknas. Sätt DB_USER/DB_PASSWORD eller " +
                " konfigurera db.user/db.password i database.properties"
            );
        }

        return DriverManager.getConnection(url, user, password);
    }

    public static void printSQLException(SQLException e) {
        while (e != null) {
            System.out.println("\n---SQLException---");
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("SQLErrorCode: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
            e = e.getNextException();
        }
    }

    private static String setting(String envName, String propName, String defaultValue) {
        String value = System.getenv(envName);
        if (value == null || value.isBlank()) value = PROPS.getProperty(propName);
        if (value == null || value.isBlank()) value = defaultValue;
        return value;
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try(InputStream input = Database.class.getResourceAsStream("/database.properties") ) {
            if(input != null) props.load(input);
        } catch(IOException e) {
            System.err.println("Kunde inte läsa database.properties");
        }
        return props;
    }

}
