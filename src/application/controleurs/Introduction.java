package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import metier.Options;

public class Introduction extends ControleurAvecFondDeCouleur {
	@FXML 
	private TextField nomJoueur;
	
	public Introduction(Options options) {
		super(options);
	}
	
	@FXML protected void initialize() {
		super.initialize();
	}
	
	public String getNomJoueur() {
		return nomJoueur.getText();
	}
	
	
	
}
