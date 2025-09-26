package view;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import repository.AdminRepository;

public class AdminLoginPage {

	Label loginLabel, idLabel, passwordLabel;
	TextField idTF;
	PasswordField passwordTF;
	Button loginButton;
	Image vendingImage;
	ImageView vendingImageView;
	Alert loginFailedAlert;
	VBox layoutvb;
	BorderPane borderPane;
	GridPane gridContainer;
	FlowPane flowContainer;
	Stage primaryStage;
		
	public AdminLoginPage() {
		init();
		addComponent();
		validateAdmin();
	}
	
	private void init() {
		
		layoutvb = new VBox();
		layoutvb.setStyle("-fx-background-color: #f8c471;");
		borderPane = new BorderPane();
		
		loginLabel = new Label("VENZ ADMIN LOGIN");
		loginLabel.setStyle("-fx-font-size: 40px; -fx-font-weight: bold;");
		idLabel = new Label("AdminID     : ");
		idLabel.setFont(Font.font(20));
		
		passwordLabel = new Label("Password    : ");
		passwordLabel.setFont(Font.font(20));
		
		idTF = new TextField();
		idTF.setPromptText("StaffID");
		idTF.setPrefHeight(40);
		passwordTF = new PasswordField();
		passwordTF.setPromptText("Password");
		passwordTF.setPrefHeight(40);
		
		loginButton = new Button("Login");
		loginButton.setPrefSize(150, 50);
		loginButton.setStyle(
    		    "-fx-background-color: #FF5722; " +
    		    "-fx-background-radius: 20px; " +
    		    "-fx-text-fill: white; " +        
    		    "-fx-border-radius: 50px; "     	    		            
    		);
		loginButton.setOnMouseEntered(e -> loginButton.setStyle("-fx-background-color: #FFA07A; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
		loginButton.setOnMouseExited(e -> loginButton.setStyle("-fx-background-color: #FF5722; " +"-fx-background-radius: 25px; " +"-fx-text-fill: white; " +"-fx-border-radius: 50px; "));
        
		
		gridContainer = new GridPane();
		
		gridContainer.setHgap(10);
        gridContainer.setVgap(10);
        gridContainer.setAlignment(Pos.CENTER);
	}

	private void addComponent () {
		
		gridContainer.add(idLabel, 0, 0);
		gridContainer.add(passwordLabel, 0, 1);
		gridContainer.add(idTF, 1, 0);
		gridContainer.add(passwordTF, 1, 1);
		gridContainer.add(loginButton, 1, 2);
		gridContainer.setAlignment(Pos.CENTER);
		
		layoutvb.setPadding(new Insets(20));
		layoutvb.setSpacing(70);
		layoutvb.getChildren().addAll(loginLabel,gridContainer, loginButton);
		layoutvb.setAlignment(Pos.CENTER);
		
		borderPane.setCenter(layoutvb);
		layoutvb.setMargin(loginLabel, new Insets(10));
			
	    }
	
	private void validateAdmin() {
		loginButton.setOnAction(event -> {
			String adminID = idTF.getText().trim();
			String password = passwordTF.getText().trim();
			AdminHomePage adminHome =  new AdminHomePage();
			
			boolean isValid = AdminRepository.validateAdmin(adminID, password);
			
			if (isValid) {
				Stage stage = (Stage) loginButton.getScene().getWindow();
				stage.setTitle("Admin Login Page");
				Scene scene = new Scene(adminHome.getLayout(), 500, 800);
				stage.setScene(scene);
			}
			else {
				Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Failed");
                alert.setHeaderText(null);
                alert.setContentText("ID or Password is incorrect!");
                alert.showAndWait();
			}
		});
	}
	
	private void showAlert(String message) {
		// TODO Auto-generated method stub
		loginFailedAlert = new Alert(AlertType.ERROR);
		loginFailedAlert.setTitle("Login Failed");
		loginFailedAlert.setHeaderText("Error");
		loginFailedAlert.setContentText("Wrong credentials");
		loginFailedAlert.showAndWait();	
	}
	
	public BorderPane getLayout () {
		return borderPane;
	}

}