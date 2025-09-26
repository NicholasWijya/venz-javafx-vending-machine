package view;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import connection.DbConnection;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.Product;
import shared.OrderData;

public class OrderPage {
    private VBox layout;
    private TableView<Product> orderTable;
    private Button backButton, clearCartButton;

    public OrderPage() {
        layout = new VBox(10);
        layout.setStyle("-fx-background-color: #f59455");
        layout.setPadding(new Insets(20));
        layout.setSpacing(20);
        
        Text orderDetailText = new Text("ORDER DETAIL");
        orderDetailText.setFont(Font.font("Verdana",40));     
        
        Text paymentText = new Text("Choose Payment Method");
        paymentText.setFont(Font.font(25));
        

        // Ambil daftar pesanan dari OrderData
        orderTable = new TableView<Product>();
        initTable();
        updateTable();
        
        Label totalPriceLabel = new Label("Total Price: Rp 0.0");
        totalPriceLabel.setFont(Font.font(20));
        totalPriceLabel.setStyle("-fx-font-weight: bold;");
        totalPriceLabel.setText("Total Price: Rp. " + OrderData.getTotalPrice());

        // Tombol untuk kembali
        backButton = new Button("Back");
        backButton.setPrefSize(100, 40);
        backButton.setFont(Font.font(16));
        backButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 25px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
        backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
        backButton.setOnAction(e -> {
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.close();
        });
    
        clearCartButton = new Button("Clear Cart");
        clearCartButton.setPrefSize(100, 40);
        clearCartButton.setFont(Font.font(16));
        clearCartButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 25px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
        clearCartButton.setOnMouseEntered(e -> clearCartButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        clearCartButton.setOnMouseExited(e -> clearCartButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
        clearCartButton.setOnAction(e -> {
            OrderData.clearProducts();
            updateTable();
            totalPriceLabel.setText("Total Price: Rp. 0.0");
            
        
        });
        
        layout.getChildren().addAll(orderDetailText,orderTable, totalPriceLabel, clearCartButton, backButton, paymentText);
        addPaymentButton();
        layout.setAlignment(Pos.TOP_CENTER);
      
    }
    
    private void addPaymentButton() {
    	Button cashBtn = new Button("Cash");
    	Button qrisBtn = new Button("Qris");
    	
    	cashBtn.setPrefHeight(40);
    	cashBtn.setPrefWidth(80);
    	cashBtn.setFont(Font.font(16));
    	cashBtn.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
    	cashBtn.setOnMouseEntered(e -> cashBtn.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
    	cashBtn.setOnMouseExited(e -> cashBtn.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
    	qrisBtn.setPrefHeight(40);
    	qrisBtn.setPrefWidth(80);
    	qrisBtn.setFont(Font.font(16));
    	qrisBtn.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; "         	    		            
    		);
    	qrisBtn.setOnMouseEntered(e -> qrisBtn.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
    	qrisBtn.setOnMouseExited(e -> qrisBtn.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
    	
    	cashBtn.setOnAction(e -> {
    		VBox cashLayout = new VBox(10);
    		cashLayout.setStyle("-fx-background-color: #85c1e9;");
    		cashLayout.setPadding(new Insets(20));
    		
    		if (orderTable.getItems().isEmpty()) {
    			showAlert("Message", "Cart is Empty");
    			return;
    		}

    		orderTable = new TableView<Product>();
            initTable();
            updateTable();
            
            Text paymentPageText = new Text("Payment Page");
            paymentPageText.setFont(Font.font("Verdana",40));
            
            Text instructionText = new Text("Please insert sufficient amount of cash");
            instructionText.setFont(Font.font(20));
            TextField cashInput = new TextField();
            cashInput.setPromptText("Input Cash");
            cashInput.setFont(Font.font(20));
            cashInput.setPrefSize(50, 50);
            
            Button confirmBtn = new Button("Confirm");
            confirmBtn.setFont(Font.font(16));
            confirmBtn.setPrefHeight(40);
        	confirmBtn.setPrefWidth(100);
            confirmBtn.setStyle(
        		    "-fx-background-color: #FF5722; " +
        		    "-fx-background-radius: 25px; " +
        		    "-fx-text-fill: white; "         	    		            
        		);
            
            confirmBtn.setOnMouseEntered(e1 -> confirmBtn.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
            confirmBtn.setOnMouseExited(e1 ->  confirmBtn.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
            
            confirmBtn.setOnAction(e2 -> {
            	try {
					double userInput = Double.parseDouble(cashInput.getText());
					if (userInput >= OrderData.getTotalPrice() ) {
						double change  = userInput - OrderData.getTotalPrice();
						AudioClip paymentSuccess = new AudioClip(getClass().getResource("/sound/success.mp3").toString());
						paymentSuccess.play();
						showAlert("Payment Successfull", "Change : "+change);
						saveOrder("Cash");
						OrderData.clearProducts();
						updateTable();
						
						 Stage stage = (Stage) confirmBtn.getScene().getWindow();
				         stage.close();
					}else {
						showAlert("Payment Failed", "The cash is not enough");
					}
					
				} catch (NumberFormatException ex) {
					// TODO: handle exception
					showAlert("Invalid Input", "Please enter a valid amount of cash");
				}
            });
            
            Button backBtn = backButton();
            backBtn.setFont(Font.font(16));
            backBtn.setPrefHeight(40);
        	backBtn.setPrefWidth(100);
            backBtn.setStyle(
        		    "-fx-background-color: #FF5722; " +
        		    "-fx-background-radius: 25px; " +
        		    "-fx-text-fill: white; "         	    		            
        		);
        	backBtn.setOnMouseEntered(e1 -> backBtn.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        	backBtn.setOnMouseExited(e1 -> backBtn.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
            
            
          //Tambahkan Total Price
            Label totalPriceLabel = new Label("Total Price: Rp 0.0");
            totalPriceLabel.setFont(Font.font(20));
            totalPriceLabel.setStyle("-fx-font-weight: bold;");
            totalPriceLabel.setText("Total Price: " + OrderData.getTotalPrice());
            
            cashLayout.getChildren().addAll(paymentPageText,orderTable, totalPriceLabel,instructionText, cashInput, confirmBtn,backBtn);
            cashLayout.setAlignment(Pos.TOP_CENTER);
            
            Stage cashStage = new Stage();
            Scene cashScene = new Scene(cashLayout, 500, 750);
            cashStage.setScene(cashScene);
            cashStage.setTitle("Cash Payment");
            cashStage.show();
            
          
    	});
    	
    	qrisBtn.setOnAction(e -> {
    		VBox qrisLayout = new VBox(10);
//    		qrisLayout.setStyle("-fx-background-color: #85c1e9;");
    		qrisLayout.setStyle("-fx-background-color: #85c1e9;");
    		qrisLayout.setPadding(new Insets(20));
    		
    		if (orderTable.getItems().isEmpty()) {
    			showAlert("Message", "Cart is Empty");
    			return;
    		}    		           
            
            //Tampilkan Instruksi
            Text instructionText = new Text("Scan The Code Below!!");
            instructionText.setFont(Font.font(20));
            
            //Tambahkan Total Price
            Label totalPriceLabel = new Label("Total Price: Rp 0.0");
            totalPriceLabel.setFont(Font.font(20));
            totalPriceLabel.setStyle("-fx-font-weight: bold;");
            totalPriceLabel.setText("Total Price: " + OrderData.getTotalPrice());

            Image barcodeImage = new Image(getClass().getResource("/image/BARCODE.png").toExternalForm());
            ImageView barcodeView = new ImageView(barcodeImage);
            barcodeView.setFitHeight(400);
            barcodeView.setFitWidth(300);
           
            
            Button backButton = new Button("Back");
            backButton.setFont(Font.font(16));
            backButton.setPrefHeight(50);
            backButton.setPrefWidth(100);
            backButton.setOnAction(event -> {
                // Tutup stage qrisStage
                Stage stage = (Stage) backButton.getScene().getWindow();
                stage.close();             
            });
            backButton.setStyle(
        		    "-fx-background-color: #FF5722; " +
        		    "-fx-background-radius: 25px; " +
        		    "-fx-text-fill: white; "         	    		            
        		);
            backButton.setOnMouseEntered(e1 -> backButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
            backButton.setOnMouseExited(e1 -> backButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
            
        
            qrisLayout.getChildren().addAll(instructionText, barcodeView, totalPriceLabel, orderTable,  backButton);
            qrisLayout.setAlignment(Pos.TOP_CENTER);
            
            Stage qrisStage = new Stage();
            Scene qrisScene = new Scene(qrisLayout, 500, 800);
            qrisStage.setScene(qrisScene);
            qrisStage.setTitle("Qris Payment");
            qrisStage.show();
            
            AudioClip paymentSuccess = new AudioClip(getClass().getResource("/sound/success.mp3").toString());
			paymentSuccess.play();
			
			
            
            saveOrder("QRIS");
            
    	});
    	
    	HBox paymentBtn = new HBox(20, cashBtn, qrisBtn);
    	paymentBtn.setAlignment(Pos.CENTER);
    	layout.getChildren().add(paymentBtn);
    }
    
    private void initTable() {
    	
        TableColumn<Product, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(200);

        TableColumn<Product, Integer> qtyColumn = new TableColumn<>("Qty");
        qtyColumn.setCellValueFactory(new PropertyValueFactory<>("qty"));
        qtyColumn.setPrefWidth(100);

        TableColumn<Product, Double> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
        priceColumn.setPrefWidth(150);
        
        
        orderTable.getColumns().addAll(nameColumn, qtyColumn, priceColumn);
        
    	orderTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // Batasi kolom sesuai ukuran tabel
        
        //Atur tinggi setiap baris
        orderTable.setFixedCellSize(30); // Set tinggi setiap baris (30 piksel)

        // Hitung tinggi tabel untuk 6 baris + header
        double headerHeight = 26; // Tinggi header tabel
        double rowHeight = 30;    // Tinggi setiap baris
        int visibleRows = 6;      // Jumlah baris yang ingin ditampilkan
        double totalHeight = headerHeight + (rowHeight * visibleRows);

        // Atur tinggi tabel
        orderTable.setPrefHeight(totalHeight);
        orderTable.setMinHeight(totalHeight);
        orderTable.setMaxHeight(totalHeight);
    }
    
    private void updateTable() {
        ObservableList<Product> observableProducts = FXCollections.observableArrayList(OrderData.getProducts());        
        orderTable.setItems(observableProducts);
//        orderTable.refresh();
    }

    public TableView<Product> getTable() {
        return orderTable;
    }
    
    private Button backButton() {
    	Button backBtn = new Button("Back");
        backBtn.setPrefHeight(20);
        backBtn.setPrefWidth(80);
        backBtn.setOnAction(event -> {
        	Stage stage = (Stage) backBtn.getScene().getWindow();
        	stage.close();     
        	
        });
        
        return backBtn;
    }   
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }  
    
    private void saveOrder(String paymentMethod) {
        Connection con = null;
        PreparedStatement pstmtHeader = null;
        PreparedStatement pstmtDetail = null;

        try {         
            con = DbConnection.getConnection(); 
            con.setAutoCommit(false);
           
            // Insert into orderHeader
            String sqlInsertHeader = "INSERT INTO orderHeader (orderDate) VALUES (NOW())";
            pstmtHeader = con.prepareStatement(sqlInsertHeader, Statement.RETURN_GENERATED_KEYS);
            pstmtHeader.executeUpdate();

            // Get generated orderID
            ResultSet generatedKeys = pstmtHeader.getGeneratedKeys();
            String orderId = null; // Change to String to match char(5)
            if (generatedKeys.next()) {
                orderId = generatedKeys.getString(1); // Assuming orderID is a char(5)
            }

            // Insert into orderDetail
            String sqlInsertDetail = "INSERT INTO orderDetail (orderID, snackID, drinkID, quantity, paymentMethod) VALUES (?, ?, ?, ?, ?)";
            pstmtDetail = con.prepareStatement(sqlInsertDetail);

            for (Product product : OrderData.getProducts()) {
                pstmtDetail.setString(1, orderId); // orderID from orderHeader
                pstmtDetail.setString(2, product.getSnackID()); // Assuming product has a method getSnackID()
                pstmtDetail.setString(3, product.getDrinkID()); // Assuming product has a method getDrinkID()
                pstmtDetail.setInt(4, product.getQty()); // Quantity of the product
                pstmtDetail.setString(5, paymentMethod); // Payment method (Cash or QRIS)
                pstmtDetail.addBatch(); // Add to batch
            }

            pstmtDetail.executeBatch(); // Execute batch insert

            // Commit transaction
            con.commit();
            showAlert("Success", "Thank You For Using VenZ!");

            OrderData.clearProducts(); // Clear the order data after saving
            updateTable(); // Update the table view

        } catch (SQLException e) {
            if (con != null) {
                try {
                    con.rollback(); // Rollback if there's an error
                } catch (SQLException rollbackEx) {
                    rollbackEx.printStackTrace();
                }
            }
            e.printStackTrace();
            showAlert("Error", "Failed to place order!");

        } finally {
            try {
                if (pstmtHeader != null) pstmtHeader.close();
                if (pstmtDetail != null) pstmtDetail.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public VBox getLayout() {
        return layout;
    }
    
    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Order List");
        Scene scene = new Scene(getLayout(), 500, 750);
        stage.setScene(scene);
        stage.show();
    }
}