package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import metier.Options;
import metier.codeclient.GestionJeu;
/**
 * Contrôler de la scène d'introduction
 */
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
		//Cet observable permet de mettre à jour le nom du joueur selon la chaîne de caractères 
		//renseignée dans le TextField. Cette mise à jour a lieu dès que le TextField n'a plus
		//le focus.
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
