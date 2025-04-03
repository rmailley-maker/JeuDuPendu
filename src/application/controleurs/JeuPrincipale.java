package application.controleurs;

import java.util.Vector;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import metier.*;
import metier.codeclient.GestionJeu;

public class JeuPrincipale extends ControleurAvecFondDeCouleur {

	
	private Stage primaryStage;
	private GestionJeu gestionJeu;
	private Options options;
	
	@FXML private Label zoneDeNotification;
	
	
	
	public JeuPrincipale(GestionJeu gestionJeu, Options options, Stage primaryStage) {
		super(options);
		this.primaryStage = primaryStage;
		this.gestionJeu = gestionJeu;
		this.options = options;
	}
	
	@FXML private void envoyerLettre(ActionEvent e) {
		
		Button boutonLettre = (Button)e.getSource();
		String lettreChoisi = boutonLettre.getText();
		
		boolean estLettreDejaEntree = gestionJeu.getLettresDejaDonnees().contains(lettreChoisi);
		
		if(estLettreDejaEntree) {
			traitementLettreDejaEntree();
		} else {
			Vector<Integer> positionsLettre = new Vector<Integer>();
			gestionJeu.ChercherLettreDansMot(lettreChoisi.charAt(0), positionsLettre);
			boolean estLettreCorrecte = gestionJeu.ChercherLettreDansMot(lettreChoisi.charAt(0), positionsLettre) > 0;
			if(estLettreCorrecte) {
				traitementSiLettreCorrecte(lettreChoisi.charAt(0));
			} else {
				traitementSiLettreIncorrecte();
			}
		
		}
		
	}
	
	private void traitementSiLettreIncorrecte() {
		// TODO Auto-generated method stub
		
	}

	private void traitementSiLettreCorrecte(char caractereEntree) {
	
		
	}

	private void traitementLettreDejaEntree() {
		String nomJoueur = gestionJeu.getNomJoueur();
		zoneDeNotification.setText(nomJoueur + ". Tu as déjà saisie la lettre que tu viens de saisir.");
		
	}

	@FXML protected void initialize() {
		super.initialize();
	}
	
	
	
	
	
}
