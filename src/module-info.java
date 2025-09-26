module VenZ {
//opens main;
//requires javafx.graphics;
//requires javafx.controls;
//requires java.sql;
//requires javafx.base;
	opens main;
	requires javafx.graphics;
	requires javafx.controls;
	requires javafx.fxml;
	requires java.sql;
	requires javafx.media;

	opens view to javafx.fxml;
	opens model to javafx.base;

	exports view;
	exports model;
}