package view;


import javafx.animation.FillTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets; 
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class HomePage {
	HBox root;
	VBox mainPanel;
	Image vendingImage;
	Image logoImage;
	ImageView vendingImageView, logoImageView;
	Text choiceText, venzText;
	Button snackButton, drinkButton;
	Hyperlink adminLink;

	public HomePage() {
		init();
		addAdminLink();
		routing();
	}
	
	public void init() {		
		logoImage = new Image(getClass().getResource("/image/venz logo .png").toExternalForm());
	    logoImageView = new ImageView(logoImage);
		
		mainPanel = new VBox(20);
		mainPanel.setAlignment(Pos.CENTER);
        mainPanel.setPadding(new Insets(20));    
        mainPanel.setStyle("-fx-background-color: #f8c471;");
        	
		vendingImage = new Image(getClass().getResource("/image/LOGO.png").toExternalForm());
	    vendingImageView = new ImageView(vendingImage);
	    vendingImageView.setFitWidth(450);
	    vendingImageView.setFitHeight(300);

	    choiceText = new Text("Choose Product Category ");
	    choiceText.setFont(Font.font("Arial", 26));
	    choiceText.setStyle("-fx-text-fill: green;");
	     	    
	    snackButton = new Button("Snack");
	    snackButton.setFont(Font.font("Arial",20));
	    snackButton.setPrefWidth(150);
	    snackButton.setPrefHeight(50);
	    snackButton.setStyle(
	    		    "-fx-background-color: #FF5722; " +
	    		    "-fx-background-radius: 25px; " +
	    		    "-fx-text-fill: white; " +        
	    		    "-fx-border-radius: 50px; "     	    		            
	    		);
	     
	     drinkButton = new Button("Drink");
	     drinkButton.setFont(Font.font("Arial",20));	          
	     drinkButton.setPrefWidth(150);
	     drinkButton.setPrefHeight(50);
	     drinkButton.setStyle(
	    		    "-fx-background-color: #FF5722; " +
	    		    "-fx-background-radius: 25px; " +
	    		    "-fx-text-fill: white; " +        
	    		    "-fx-border-radius: 50px; "     	    		            
	    		);
	     
	     snackButton.setOnMouseEntered(e -> snackButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
         snackButton.setOnMouseExited(e -> snackButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
         
         drinkButton.setOnMouseEntered(e -> drinkButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
         drinkButton.setOnMouseExited(e -> drinkButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
         
	     mainPanel.getChildren().addAll(logoImageView,vendingImageView, choiceText, snackButton, drinkButton);
	}
	
	private void addAdminLink() {
		adminLink = new Hyperlink("Login as Admin");
		adminLink.setFont(Font.font(16));
        HBox rightWrapperLink = new HBox(adminLink);
        rightWrapperLink.setAlignment(Pos.CENTER);
		AdminLoginPage adminPage = new AdminLoginPage();
		
		adminLink.setOnAction(e -> {
			Stage stage = (Stage) adminLink.getScene().getWindow();
			stage.setTitle("Admin Login Page");
			Scene scene = new Scene(adminPage.getLayout(), 500, 800);
			stage.setScene(scene);
		});
		mainPanel.getChildren().add(rightWrapperLink);
	}
	
	private void routing() {
		DrinkPage dPage = new DrinkPage();
		SnackPage sPage = new SnackPage();
		
		drinkButton.setOnAction(e -> {
			 Stage stage = (Stage) drinkButton.getScene().getWindow();
			 stage.setTitle("Drink Page");
	            
	         // Ganti scene ke halaman DrinkPage
	         Scene scene = new Scene(dPage.getLayout(), 500, 750);
	         stage.setScene(scene);  // Set scene baru
		});
		
		snackButton.setOnAction(e -> {
			 Stage stage = (Stage) snackButton.getScene().getWindow();
			 stage.setTitle("Snack Page");
	            
	         // Ganti scene ke halaman DrinkPage
	         Scene scene = new Scene(sPage.getLayout(), 500, 750);
	         stage.setScene(scene);  // Set scene baru
	         
		});
	}
	
	public VBox getLayout() {
		return mainPanel;
	}
}
