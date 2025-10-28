package lk.school.ecole.connection;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MySQL {

    private static final String DATABASE = "ecole";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "saheldesilva12345";
    private static Connection connection;

    public static Connection getConnection() {
        try {
            if (connection == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(""
                + "jdbc:mysql://localhost:3306/" + DATABASE,
                        USERNAME,
                        PASSWORD);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public static ResultSet execute(String query) throws SQLException {
        Statement smt = getConnection().createStatement();
        if (query.toUpperCase().startsWith("SELECT")) {
            return smt.executeQuery(query);
        } else {
            smt.executeUpdate(query);
            return null;
        }
    }
}