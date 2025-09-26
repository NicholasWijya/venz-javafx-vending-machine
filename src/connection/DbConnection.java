package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DbConnection {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    private static final String DATABASE = "dbVenz";
    private static final String HOST = "localhost:3306";
    private static final String CONNECTION = String.format("jdbc:mysql://%s/%s", HOST, DATABASE);
    private static final Logger logger = Logger.getLogger(DbConnection.class.getName());

//    public static Connection getConnection() {
//        Connection con = null;
//        try {
//            Class.forName(DRIVER);
//            con = DriverManager.getConnection(CONNECTION, USERNAME, PASSWORD);
//            if (con != null) {
//                System.out.println("Order Sucessfully");
//            }
//        } catch (ClassNotFoundException | SQLException e) {
//            e.printStackTrace();
//        }
//        return con;
//    }
//
//    public static void closeConnection(Connection con) {
//        if (con != null) {
//            try {
//                con.close();
//                System.out.println("Closed The Connection to Database");
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//    public static void main(String[] args) {
//        Connection con = getConnection();
//        closeConnection(con);
//    }
    
    public static Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(CONNECTION, USERNAME, PASSWORD);
            if (con != null) {
                System.out.println("Connection to the database successful");
            }
        } catch (SQLException e) {
            logger.severe("Error connecting to database: " + e.getMessage());
        }
        return con;
    }

    public static void closeConnection(Connection con) {
        if (con != null) {
            try {
                con.close();
                System.out.println("Connection closed successfully");
            } catch (SQLException e) {
                logger.severe("Error closing connection: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Connection con = getConnection();
        closeConnection(con);
    }
}