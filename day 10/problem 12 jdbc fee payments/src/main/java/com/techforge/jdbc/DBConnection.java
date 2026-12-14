
package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();
        try (InputStream input = DBConnection.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new SQLException("db.properties was not found on the classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new SQLException("Could not read database configuration", e);
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");
        if (url == null || username == null || password == null) {
            throw new SQLException("db.properties must define db.url, db.username, and db.password");
        }
        return DriverManager.getConnection(url, username, password);
    }
}
