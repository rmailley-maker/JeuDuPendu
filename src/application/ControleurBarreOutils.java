package application;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class ControleurBarreOutils {
	
	public ControleurBarreOutils() {
		
	}
	
	@FXML void jouer() {
		
	}
	
	@FXML void quitter() {
		Platform.exit();
	}
	
	@FXML void ouvrirParametres() {
		
	}
	
	@FXML void ouvrirSupport() {
		Alert support = new Alert(AlertType.INFORMATION);
		support.setTitle("Règles et support");
		support.setHeaderText("Règles et support");
		support.setContentText("Règles : bla, bla ... \n Support : bla, bla ...");
		support.showAndWait();
	}

}
