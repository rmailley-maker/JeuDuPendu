package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import metier.Options;
import metier.codeclient.GestionJeu;

public class Fin {
	private GestionJeu gestionJeu;
	private Options options;
	private Stage primaryStage;
	private boolean gagne;
	@FXML
	private Label message;
	
	public Fin(GestionJeu gestionJeu, Options options, Stage primaryStage, boolean gagne) {
		this.gestionJeu = gestionJeu;
		this.options = options;
		this.primaryStage = primaryStage;
		this.gagne = gagne;
	}
	
	@FXML public void initialize() {
		
	}
	
	
}
