package bank.management.system;

import java.sql.*;

/**
 *
 * @author Robert
 */
public class Conn {

    public Connection connection;
    public Statement statement;

    public Conn() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bank_management_system",
                    "DB_USERNAME",
                    "DB_PASSWORD"
            );
            statement = connection.createStatement();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
