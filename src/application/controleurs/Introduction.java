package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import metier.Options;
import metier.codeclient.GestionJeu;

public class Introduction extends ControleurAvecFondDeCouleur {
	@FXML 
	private TextField fieldNomJoueur;
	private GestionJeu gestionJeu;
	
	public Introduction(Options options, GestionJeu gestionJeu) {
		super(options);
		this.gestionJeu = gestionJeu;
	}
	
	@FXML protected void initialize() {
		super.initialize();
        fieldNomJoueur.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (!fieldNomJoueur.getText().trim().equals("")) { 
                gestionJeu.setNomJoueur(fieldNomJoueur.getText());
            } else {
            	fieldNomJoueur.setText("David");
            	gestionJeu.setNomJoueur("David");
            }
        });    
    }
	
	
}
