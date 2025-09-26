package main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.HomePage;

public class Main extends Application{

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		HomePage page = new HomePage();
        Scene scene = new Scene(page.getLayout(), 500, 750);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Vending Machine");
        primaryStage.show();
        primaryStage.setResizable(false);
	}

}
