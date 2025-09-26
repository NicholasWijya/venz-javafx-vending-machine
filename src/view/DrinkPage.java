package view;

import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import model.Product;
import repository.ProductRepository;
import shared.OrderData;
import view.HomePage;

public class DrinkPage {
    private VBox drinkPanel;
    private GridPane gridDrink;

    public DrinkPage() {
        init();
        addViewCartButton();
        addBackButton();
    }

    public void init() {
        drinkPanel = new VBox();
        drinkPanel.setSpacing(20);
        drinkPanel.setPadding(new Insets(10));
        drinkPanel.setAlignment(Pos.TOP_CENTER);
        drinkPanel.setStyle("-fx-background-color: #f8c471;");

        gridDrink = new GridPane();
        gridDrink.setHgap(20);
        gridDrink.setVgap(20);
        gridDrink.setAlignment(Pos.CENTER);

     // Query untuk mengambil data produk dari msdrink
        List<Product> drinks = ProductRepository.getProductsFromDatabase("msdrink");
        
        for (int i = 0; i < drinks.size(); i++) {
            Product product = drinks.get(i);
            
            // Ambil gambar dari database
            Image drinkImage = new Image(getClass().getResourceAsStream("/image/" + product.getImage()));
            ImageView drinkImageView = new ImageView(drinkImage);
            drinkImageView.setFitWidth(150);
            drinkImageView.setFitHeight(150);           

            // Tombol nomor untuk memilih produk
            Button numberButton = new Button(String.valueOf(i + 1)); // Buat tombol baru di setiap iterasi
            numberButton.setFont(Font.font(20));
            numberButton.setPrefWidth(70);
            numberButton.setPrefHeight(30);

            //Tambahkan efek mouse hover
            numberButton.setStyle("-fx-background-color: lightgrey;");
            numberButton.setOnMouseEntered(e -> numberButton.setStyle("-fx-background-color: lightblue;"));
            numberButton.setOnMouseExited(e -> numberButton.setStyle("-fx-background-color: lightgrey;"));

            // Menambahkan aksi untuk menambahkan produk ke OrderData
            int index = i; // Variabel final untuk digunakan di dalam lambda
            numberButton.setOnAction(e -> {	
                OrderData.addProduct(product);
            });
            
            drinkImageView.setOnMouseClicked(e-> {
            	showProductDetails(product.getName(), product.getPrice());
            });

            // Bungkus gambar dan tombol dalam VBox
            VBox itemBox = new VBox(20, drinkImageView, numberButton);
            itemBox.setAlignment(Pos.CENTER);

            // Tambahkan VBox ke grid
            gridDrink.setMargin(itemBox, new Insets(10));
            gridDrink.setPadding(new Insets(20));
            gridDrink.add(itemBox, i % 3, i / 3);
        }
        
        VBox.setMargin(gridDrink, new Insets(20, 0, 20, 0));
        drinkPanel.getChildren().add(gridDrink);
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
        
        //Tambahkan efek mouse hover      
        viewCartButton.setOnMouseEntered(e -> viewCartButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        viewCartButton.setOnMouseExited(e -> viewCartButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
        // Navigasi ke OrderPage
        viewCartButton.setOnAction(e -> {
            OrderPage orderPage = new OrderPage();
            orderPage.show();
        });

        drinkPanel.getChildren().add(viewCartButton);
    }
    
    private void addBackButton() {
    	//Tombol Back Button di bagian paling bawah
    	Button backButton = new Button("Back");
    	backButton.setFont(Font.font(20));
    	backButton.setPrefWidth(150);
    	backButton.setPrefHeight(50);
    	backButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 25px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);

    	//Tambahkan efek mouse hover   	
    	backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
    	backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
    	
    	//navigasi ke homescreen
    	backButton.setOnAction(e -> {
    		Stage stage = (Stage) backButton.getScene().getWindow();
        	HomePage homePage= new HomePage();
        	Scene homeScene = new Scene(homePage.getLayout(), 500, 750);
        	stage.setScene(homeScene);
        	stage.setTitle("Vending Machine");
    	});
    	drinkPanel.getChildren().add(backButton);
    }
    
    private void showProductDetails(String productName, double productPrice) {
        // Menampilkan pop-up atau Alert dengan nama produk dan harga
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Product Details");
        alert.setHeaderText(productName);
        alert.setContentText("Price: Rp. " + productPrice);
        alert.showAndWait();
    }

    public VBox getLayout() {
        return drinkPanel;
    }
}
