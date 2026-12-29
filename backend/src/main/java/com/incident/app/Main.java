
package com.incident.app;

import com.incident.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        System.out.println("Connecting to MySQL...");

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            System.out.println("MySQL Connection Successful!");
            System.out.println("Database: "
                    + connection.getCatalog());

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}
