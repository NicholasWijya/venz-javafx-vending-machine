package view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import connection.DbConnection;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Product;

public class UpdatePage {

    private VBox layout;
    private Text updateText;
    private Label nameLabel, priceLabel, imageLabel;
    private TextField nametf, pricetf, imagetf;
    private Button updateBtn, backButton;

    public UpdatePage(Product product) {
        init(product);
    }

    private void init(Product product) {
        layout = new VBox();
        layout.setPadding(new Insets(10));
        layout.setSpacing(30);
        layout.setStyle("-fx-background-color: #f8c471;"); 
        
        updateText = new Text("UPDATE PRODUCT");
        updateText.setFont(Font.font(36));
        
        // Labels
        nameLabel = new Label("Product New Name   :");
        nameLabel.setPrefHeight(40);
        priceLabel = new Label("Product New Price     :");
        nameLabel.setPrefHeight(40);
        imageLabel = new Label("Product New Image  :");
        nameLabel.setPrefHeight(40);

        // TextFields (pre-filled with current product data)
        nametf = new TextField(product.getName());
        nametf.setPrefHeight(40);
        
        pricetf = new TextField(String.valueOf(product.getPrice()));
        pricetf.setPrefHeight(40);
        
        imagetf = new TextField(product.getImage());
        imagetf.setPrefHeight(40);
        
        // Placeholder
        nametf.setPromptText("Insert Product Name");
        pricetf.setPromptText("Insert Product Price");
        imagetf.setPromptText("Insert Product Image");

        // Wrappers
        HBox nameWrapper = new HBox(10, nameLabel, nametf);
        HBox priceWrapper = new HBox(10, priceLabel, pricetf);
        HBox imageWrapper = new HBox(10, imageLabel, imagetf);

        // Update Button
        updateBtn = new Button("Update");
        updateBtn.setPrefSize(150, 50);
        updateBtn.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		updateBtn.setOnMouseEntered(e -> updateBtn.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		updateBtn.setOnMouseExited(e -> updateBtn.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
        updateBtn.setOnAction(e -> handleUpdate(product));
        
        backButton = new Button("Back");
        backButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		
		backButton.setOnAction(e -> {
			Stage stage = (Stage) backButton.getScene().getWindow();
        	AdminHomePage homePage= new AdminHomePage();
        	Scene homeScene = new Scene(homePage.getLayout(), 500, 750);
        	stage.setScene(homeScene);
        	stage.setTitle("Vending Machine");
		});

        layout.getChildren().addAll(updateText,nameWrapper, priceWrapper, imageWrapper, updateBtn, backButton);
        layout.setAlignment(Pos.TOP_CENTER);
    }

    private void handleUpdate(Product product) {
        // Validasi input
        if (nametf.getText().trim().isEmpty() || pricetf.getText().trim().isEmpty() || imagetf.getText().trim().isEmpty()) {
            showAlert("All fields must be filled!");
            return;
        }

        String productId = product.getProductID();
        String newProductName = nametf.getText().trim();
        String newProductImage = imagetf.getText().trim();

        // Parse harga
        double newProductPrice;
        try {
            newProductPrice = Double.parseDouble(pricetf.getText().trim());
        } catch (NumberFormatException ex) {
            showAlert("Price must be a valid number!");
            return;
        }

        // Update ke database
        boolean isUpdated = updateProduct(productId, newProductName, newProductPrice, newProductImage);

        if (isUpdated) {
            showInfo("Product updated successfully!");
            // Kembali ke halaman AdminHomePage
            navigateToAdminHomePage();
        } else {
            showAlert("Failed to update product.");
        }
    }

    private boolean updateProduct(String productId, String newProductName, double newProductPrice, String newProductImage) {
        String updateSnackQuery = "UPDATE mssnack SET snackName = ?, snackPrice = ?, snackImage = ? WHERE snackID = ?";
        String updateDrinkQuery = "UPDATE msdrink SET drinkName = ?, drinkPrice = ?, drinkImage = ? WHERE drinkID = ?";
        
        try (Connection con = DbConnection.getConnection()) {
            if (con == null) {
                showAlert("Database connection failed.");
                return false;
            }

            // Check if the product is a snack or a drink
            PreparedStatement pstmtUpdate;
            if (productId.startsWith("SN")) { // Assuming snack IDs start with "snack"
                pstmtUpdate = con.prepareStatement(updateSnackQuery);
                pstmtUpdate.setString(4, productId); // snackID
            } else {
                pstmtUpdate = con.prepareStatement(updateDrinkQuery);
                pstmtUpdate.setString(4, productId); // drinkID
            }

            // Set parameters
            pstmtUpdate.setString(1, newProductName);
            pstmtUpdate.setDouble(2, newProductPrice);
            pstmtUpdate.setString(3, newProductImage);

            // Execute query
            int rowsUpdated = pstmtUpdate.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database error: " + e.getMessage());
            return false;
        }
    }

    private void navigateToAdminHomePage() {
        AdminHomePage adminHomePage = new AdminHomePage();
        Stage stage = (Stage) updateBtn.getScene().getWindow();
        stage.setTitle("Admin Home Page");
        Scene scene = new Scene(adminHomePage.getLayout(), 500, 800);
        stage.setScene(scene);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public VBox getLayout() {
        return layout;
    }
}