package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import metier.Options;
import metier.codeclient.GestionJeu;
/**
 * Contrôleur de la scène de fin du jeu
 */
public class Fin {
	private GestionJeu gestionJeu;
	private Options options;
	private Stage primaryStage;
	//Ce booléen permet de savoir si le joueur a gagné ou perdu.
	//On pourra ainsi charger le message correspondant.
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
