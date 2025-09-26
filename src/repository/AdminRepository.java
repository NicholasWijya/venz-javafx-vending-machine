package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import connection.DbConnection;

public class AdminRepository {
    public static boolean validateAdmin(String adminID, String password) {
        String query = "SELECT * FROM msadmin WHERE adminID = ? AND adminPassword = ?";

        try (Connection con = DbConnection.getConnection();
            PreparedStatement stmt = con.prepareStatement(query)) {
            stmt.setString(1, adminID);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Return true if a match is found
            
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Return false in case of any exception
        }
    }
}