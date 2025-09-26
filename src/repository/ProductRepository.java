package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import connection.DbConnection;
import model.Product;

public class ProductRepository {

    public static List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        products.addAll(getProductsFromDatabase("msdrink"));
        products.addAll(getProductsFromDatabase("mssnack"));
        return products;
    }

    public static List<Product> getProductsFromDatabase(String tableName) {
        List<Product> products = new ArrayList<>();
        String query = "";

        // Query yang sesuai dengan tabel
        if (tableName.equalsIgnoreCase("mssnack")) {
            query = "SELECT snackID AS id, snackName AS name, snackPrice AS price, snackImage AS image FROM mssnack";
        } else if (tableName.equalsIgnoreCase("msdrink")) {
            query = "SELECT drinkID AS id, drinkName AS name, drinkPrice AS price, drinkImage AS image FROM msdrink";
        }

        try (Connection con = DbConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Determine if the product is a snack or a drink
                String productID = rs.getString("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String image = rs.getString("image");

                // For snacks, set snackID and drinkID as appropriate
                if (tableName.equalsIgnoreCase("mssnack")) {
                    products.add(new Product(productID, name, price, image, productID, null)); // snackID is productID, drinkID is null
                } else if (tableName.equalsIgnoreCase("msdrink")) {
                    products.add(new Product(productID, name, price, image, null, productID)); // snackID is null, drinkID is productID
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public static Product getProductByName(String name) {
        String query = 
            "SELECT snackID AS productID, snackName AS name, snackPrice AS price, snackImage AS image FROM mssnack WHERE snackName = ? " +
            "UNION " +
            "SELECT drinkID AS productID, drinkName AS name, drinkPrice AS price, drinkImage AS image FROM msdrink WHERE drinkName = ?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, name);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String productID = rs.getString("productID");
                String productName = rs.getString("name");
                double price = rs.getDouble("price");
                String image = rs.getString("image");
                // Assuming snackID and drinkID are not needed here
                return new Product(productID, productName, price, image, null, null);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Product getProductByID(String productID) {
        String querySnack = "SELECT snackID AS productID, snackName AS name, snackPrice AS price, snackImage AS image FROM mssnack WHERE snackID = ?";
        String queryDrink = "SELECT drinkID AS productID, drinkName AS name, drinkPrice AS price, drinkImage AS image FROM msdrink WHERE drinkID = ?";
        try (Connection con = DbConnection.getConnection()) {
            try (PreparedStatement stmt = con.prepareStatement(querySnack)) {
                stmt.setString(1, productID);
 ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    return new Product(
                        rs.getString("productID"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("image"),
                        rs.getString("productID"), // snackID
                        null // drinkID
                    );
                }
            }
            try (PreparedStatement stmt = con.prepareStatement(queryDrink)) {
                stmt.setString(1, productID);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    return new Product(
                        rs.getString("productID"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("image"),
                        null, // snackID
                        rs.getString("productID") // drinkID
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Delete product by its ID
    public static boolean deleteProductByID(String productID) {
        String deleteSnackQuery = "DELETE FROM mssnack WHERE snackID = ?";
        String deleteDrinkQuery = "DELETE FROM msdrink WHERE drinkID = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement stmtSnack = con.prepareStatement(deleteSnackQuery);
             PreparedStatement stmtDrink = con.prepareStatement(deleteDrinkQuery)) {
        	
        	
            stmtSnack.setString(1, productID);
            stmtDrink.setString(1, productID);

            // Execute both delete queries
            int snackRowsAffected = stmtSnack.executeUpdate();
            int drinkRowsAffected = stmtDrink.executeUpdate();

            return snackRowsAffected > 0 || drinkRowsAffected > 0; // If any delete query affected rows
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}