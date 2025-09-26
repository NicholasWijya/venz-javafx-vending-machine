package view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Product;
import repository.ProductRepository;

public class AdminHomePage {

    VBox layout;
    TableView<Product> productTable;
    Button updateButton, deleteButton, backButton;
    Text productListText;

    public AdminHomePage() {
        initComponents();
        loadData();
        actionButton();
    }
    
    private void initComponents() {
        layout = new VBox();
        layout.setPadding(new Insets(10));
        layout.setSpacing(20);
        layout.setStyle("-fx-background-color: #f8c471;");
        
        productListText = new Text("PRODUCT LIST");
        productListText.setFont(Font.font(36));       
        
        productTable = new TableView<>();
        initTable();
        
        layout.getChildren().addAll(productListText,productTable);        
    }

    private void initTable() {
        TableColumn<Product, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(200);
        
        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceColumn.setPrefWidth(100);
        
        TableColumn<Product, String> imageColumn = new TableColumn<>("Image");
        imageColumn.setCellValueFactory(new PropertyValueFactory<>("image"));
        imageColumn.setPrefWidth(150);
        
        layout.setAlignment(Pos.TOP_CENTER);

        productTable.getColumns().addAll(nameColumn, priceColumn, imageColumn);

        productTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        productTable.setFixedCellSize(30);
    }

    private void loadData() {
        ObservableList<Product> productList = FXCollections.observableArrayList(ProductRepository.getAllProducts());
        productTable.setItems(productList);
    }
    
    private void actionButton() {
        updateButton = new Button("Update");
        deleteButton = new Button("Delete");
        backButton = new Button("Back");
               
        updateButton.setPrefSize(150, 50);
        deleteButton.setPrefSize(150, 50);
        backButton.setPrefSize(150, 50);
        
        updateButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		updateButton.setOnMouseEntered(e -> updateButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		updateButton.setOnMouseExited(e -> updateButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
		deleteButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		deleteButton.setOnMouseEntered(e -> deleteButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		deleteButton.setOnMouseExited(e -> deleteButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
		backButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
		updateButton.setOnAction(e -> updateProduct());
		deleteButton.setOnAction(e -> deleteProduct());
		backButton.setOnAction(e -> {
			Stage stage = (Stage) backButton.getScene().getWindow();
        	AdminLoginPage loginPage= new AdminLoginPage();
        	Scene loginScene = new Scene(loginPage.getLayout(), 500, 750);
        	stage.setScene(loginScene);
        	stage.setTitle("Vending Machine");
		});
        
        layout.getChildren().addAll(updateButton, deleteButton, backButton);
    }
    
    private void updateProduct() {
        Product selectedProduct = productTable.getSelectionModel().getSelectedItem();
        if (selectedProduct != null) {
            String productId = selectedProduct.getProductID(); // Sekarang String
            Product existingProduct = ProductRepository.getProductByID(productId);

            if (existingProduct != null) {
                UpdatePage updatePage = new UpdatePage(existingProduct); // Pass the product to UpdatePage
                Stage stage = (Stage) updateButton.getScene().getWindow();
                stage.setTitle("Update Product Page");
                Scene scene = new Scene(updatePage.getLayout(), 500, 800);
                stage.setScene(scene);
            } else {
                showError("Product not found for update.");
            }
        } else {
            showError("No product selected for update.");
        }
    }
    
    private void deleteProduct() {
        Product selectedProduct = productTable.getSelectionModel().getSelectedItem();
        if (selectedProduct != null) {
            String productID = selectedProduct.getProductID();
            boolean isDeleted = ProductRepository.deleteProductByID(productID);

            if (isDeleted) {
                // Refresh the table after deletion
                refreshProductTable();
            } else {
                showError("Failed to delete product.");
            }
        } else {
            showError("No product selected for deletion.");
        }
    }

    private void refreshProductTable() {
        // Code to refresh the product table (fetch updated list from DB)
        productTable.getItems().clear();
        productTable.getItems().addAll(ProductRepository.getAllProducts());
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public String getSelectedProduct() {
        Product selectedProduct = productTable.getSelectionModel().getSelectedItem();
        String productId = selectedProduct.getProductID();
         
        return productId; 
    }

    public VBox getLayout() {
        return layout;
    }
}