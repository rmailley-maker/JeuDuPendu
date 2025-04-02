package application.controleurs;

import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import metier.Options;
import metier.Ressources;
import metier.codeclient.GestionJeu;

public class BarreOutils {
	private GestionJeu gestionJeu;
	private Options options;
	private Stage primaryStage;
	@FXML
	private ToolBar barre;
	public BarreOutils(GestionJeu gestionJeu, Options options,Stage primaryStage) {
		this.gestionJeu = gestionJeu;
		this.options = options;
		this.primaryStage = primaryStage;
	}
	
	@FXML void jouer() {
		try {
			FXMLLoader loader = new FXMLLoader(Ressources.trouveFXML("JeuPrincipale.fxml"));
			loader.setController(new JeuPrincipale(gestionJeu,options,primaryStage));
			BorderPane borderPane = loader.load();
			borderPane.setTop(barre);
			primaryStage.getScene().setRoot(borderPane);
		}catch(IOException e) {
			e.printStackTrace();
		}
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
