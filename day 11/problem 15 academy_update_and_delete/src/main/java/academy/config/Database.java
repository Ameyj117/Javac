package academy.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Database {
    private Database() { }

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();
        try (InputStream input = Database.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new SQLException("Database configuration file db.properties was not found on the classpath.");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new SQLException("Could not read database configuration file db.properties.", e);
        }

        String url = requiredProperty(properties, "db.url");
        String user = requiredProperty(properties, "db.username");
        String password = requiredProperty(properties, "db.password");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Connector/J is missing from the deployed application. "
                    + "Ensure mysql-connector-j is present in WEB-INF/lib.", e);
        }
        return DriverManager.getConnection(url, user, password);
    }

    private static String requiredProperty(Properties properties, String name) throws SQLException {
        String value = properties.getProperty(name);
        if (value == null || value.isBlank()) {
            throw new SQLException("Database configuration is missing property: " + name + ".");
        }
        return value.trim();
    }
}
