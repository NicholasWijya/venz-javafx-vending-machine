package view;


import java.util.List;

import javafx.geometry.Insets; 
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.Product;
import repository.ProductRepository;
import shared.OrderData;

public class SnackPage {
    private VBox snackPanel;
    private GridPane gridSnack;
    private ScrollPane scrollPane;

    public SnackPage() {
        init();
        addViewCartButton();
        addBackButton();
    }

    public void init() {
        snackPanel = new VBox();
        snackPanel.setPadding(new Insets(10));
        snackPanel.setSpacing(20);
        snackPanel.setAlignment(Pos.TOP_CENTER);
        snackPanel.setStyle("-fx-background-color: #f8c471;");

        gridSnack = new GridPane();
        gridSnack.setHgap(20);
        gridSnack.setVgap(20);
        gridSnack.setAlignment(Pos.CENTER);

     // Ambil data produk dari tabel "mssnack"
        List<Product> snacks = ProductRepository.getProductsFromDatabase("mssnack");

        for (int i = 0; i < snacks.size(); i++) {
            Product product = snacks.get(i);
            
            Image snackImage = new Image(getClass().getResourceAsStream("/image/" + product.getImage()));
            ImageView snackImageView = new ImageView(snackImage);
            snackImageView.setFitWidth(140);
            snackImageView.setFitHeight(150);

            // Tombol nomor untuk memilih produk
            Button numberButton = new Button(String.valueOf(i + 1));
            numberButton.setFont(Font.font(20));
            numberButton.setPrefWidth(70);
            numberButton.setPrefHeight(30);

            //Tambahkan gaya hover
            numberButton.setStyle("-fx-background-color: lightgrey;");
            numberButton.setOnMouseEntered(e -> numberButton.setStyle("-fx-background-color: lightblue;"));
            numberButton.setOnMouseExited(e -> numberButton.setStyle("-fx-background-color: lightgrey;"));
            
            // Menambahkan aksi untuk menambahkan produk ke OrderData
            int index = i; // Variabel final untuk digunakan di dalam lambda
            numberButton.setOnAction(e -> {
                OrderData.addProduct(product);
            });
            
            snackImageView.setOnMouseClicked(e -> {
            	showProductDetails(product.getName(), product.getPrice());
            });

            // Bungkus gambar dan tombol dalam VBox
            VBox itemBox = new VBox(30, snackImageView, numberButton);
            itemBox.setAlignment(Pos.CENTER);

            // Tambahkan VBox ke grid
            gridSnack.setMargin(itemBox, new Insets(10));
            gridSnack.add(itemBox, i % 3, i / 3); // Kolom dan baris
        }
        snackPanel.setMargin(gridSnack, new Insets(20, 0, 20, 0));
        snackPanel.getChildren().add(gridSnack);      
        
    }

    private void addViewCartButton() {
        // Tombol "View Cart" di bagian bawah
        Button viewCartButton = new Button("View Cart");
        viewCartButton.setFont(Font.font(20));
        viewCartButton.setPrefWidth(150);
        viewCartButton.setPrefHeight(50);
        viewCartButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 25px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
  
        viewCartButton.setOnMouseEntered(e -> viewCartButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        viewCartButton.setOnMouseExited(e -> viewCartButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
        // Navigasi ke OrderPage
        viewCartButton.setOnAction(e -> {
            OrderPage orderPage = new OrderPage();
            orderPage.show();
        });

        snackPanel.getChildren().add(viewCartButton);
    }
    
    private void addBackButton() {
    	//Tombol back button 
    	Button backButton = new Button("Back");
    	backButton.setFont(Font.font(20));
    	backButton.setPrefWidth(150);
    	backButton.setPrefHeight(50);
    	backButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 25px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
   	
    	backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
    	backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
    	
    	//Navigasi ke HomePage
    	backButton.setOnAction(e -> {
    		Stage stage = (Stage) backButton.getScene().getWindow();
        	HomePage homePage = new HomePage();
        	Scene scene = new Scene(homePage.getLayout(), 500, 750);
        	stage.setScene(scene);
        	stage.setTitle("Vending Machine");
    	});
    	
    	snackPanel.getChildren().add(backButton);
    }
    
    private void showProductDetails(String productName, double productPrice) {     
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Product Details");
        alert.setHeaderText(productName);
        alert.setContentText("Price: Rp. " + productPrice);
        alert.showAndWait();
    }

    public VBox getLayout() {
        return snackPanel;
    }
}
