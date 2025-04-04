package application.controleurs;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToolBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import metier.*;
import metier.codeclient.GestionJeu;

public class JeuPrincipale extends ControleurAvecFondDeCouleur {

	private Stage primaryStage;
	private GestionJeu gestionJeu;
	private Options options;

	@FXML private Label zoneDeNotification;
	@FXML private HBox barreDeVie;
	@FXML private Label labelMotADeviner;
	@FXML private CheckBox checkBoxNbVieRestante;
	@FXML private ImageView imageViewPendu;

	public JeuPrincipale(GestionJeu gestionJeu, Options options, Stage primaryStage) {
		super(options);
		this.primaryStage = primaryStage;
		if(gestionJeu == null) {
			try {
				gestionJeu = new GestionJeuTest(null);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.gestionJeu = gestionJeu;
		this.options = options;
	}
	
	private class GestionJeuTest extends GestionJeu {

		public GestionJeuTest(String nomDico) throws IOException {
			super(nomDico);
			
		}
		
		@Override
		public void ConstruireDico(String nomDico) {
			
		}
		
	}

	@FXML
	protected void initialize() {
		super.initialize();
		if(zoneDeNotification == null) {
			System.out.println("zone de notification null");
		}
		
		if(barreDeVie == null) {
			System.out.println("barre de vie null");
		}
		
		if(labelMotADeviner == null) {
			System.out.println("Label mot à deviner null");
		}
		
		
		ImageView premierCoeur = (ImageView)barreDeVie.getChildren().getLast();
		for(int i=1;i<=gestionJeu.getNbMaxErreurs();i++) {
			ImageView nouveauCoeur = new ImageView();
			nouveauCoeur.setFitHeight(premierCoeur.getFitHeight());
			nouveauCoeur.setFitWidth(premierCoeur.getFitWidth());
			barreDeVie.getChildren().add(nouveauCoeur);
			nouveauCoeur.setImage(premierCoeur.getImage());
			
		}
		zoneDeNotification.setText("");
		gestionJeu.setDico(dictionnaireDeTest());
		gestionJeu.InitialiserPartie();
		System.out.println(gestionJeu.getMotMystere());
		actualiserAffichageMot();
		
	}
	
	//Méthode qui sera supprimé plus tard, qui sert juste à créer un dictionnaire à tester
	//le temps qu'on a pas résolu le problème de chargement de dictionnaire
	private ArrayList<String> dictionnaireDeTest() {
		ArrayList<String> dictionnaire = new ArrayList<String>();
		dictionnaire.add("BANANE");
		dictionnaire.add("ORDINATEUR");
		dictionnaire.add("CHAISE");
		return dictionnaire;
	}
	
	@FXML
	private void changerAffichageBarreDeVie(ActionEvent e) {
		CheckBox checkBox = (CheckBox)e.getSource();
		barreDeVie.setVisible(checkBox.isSelected());
	}

	@FXML
	private void envoyerLettre(ActionEvent e) {

		Button boutonLettre = (Button) e.getSource();
		String lettreChoisi = boutonLettre.getText();

		boolean estLettreDejaEntree = gestionJeu.getLettresDejaDonnees().contains(lettreChoisi);

		if (estLettreDejaEntree) {
			traitementSiLettreDejaEntree();
		} else {
			Vector<Integer> positionsLettre = new Vector<Integer>();
			int nbOccurenceLettre = gestionJeu.ChercherLettreDansMot(lettreChoisi.charAt(0), positionsLettre);

			if (nbOccurenceLettre > 0) {
				traitementSiLettreCorrecte(lettreChoisi.charAt(0), positionsLettre, nbOccurenceLettre);
			} else {
				traitementSiLettreIncorrecte();
			}

		}

	}

	private void traitementSiLettreIncorrecte() {
		gestionJeu.MAJNbErreurs();
		if (gestionJeu.MaxErreursDepasse()) {
			chargerEcranDeFin(false);
		} else {
			actualiserBarreDeVie();
			String messageLettreIncorrecte = "Ho non " + gestionJeu.getNomJoueur() + ", la lettre que tu as entrée n'est pas dans le mot.";
			zoneDeNotification.setText(messageLettreIncorrecte);
		}

	}

	private void traitementSiLettreCorrecte(char caractereEntree, Vector<Integer> positionsLettreEntree,
			int nbOccurenceLettre) {

		gestionJeu.MemoriserLettreChoisie(caractereEntree);

		if (gestionJeu.ToutTrouve()) {
			System.out.println("tout trouvé !");
			chargerEcranDeFin(true);
		} else {
			actualiserAffichageMot();
			String messageLettreCorrecte = "Tu as trouvé une lettre qui est correcte dans le mot, continue ainsi " + gestionJeu.getNomJoueur() + " !!";
			zoneDeNotification.setText(messageLettreCorrecte);
		}

	}

	private void chargerEcranDeFin(boolean aGagne) {
		// TODO instanciation du controleur de l'écran de fin
	}

	private void actualiserAffichageMot() {
		String nouvelAffichage = new String();
		String motMystere = gestionJeu.getMotMystere();
		String lettresDejaDonnees = gestionJeu.getLettresDejaDonnees();

		for (int indiceLettre = 0; indiceLettre < motMystere.length(); indiceLettre++) {
			String lettreActuelle = motMystere.substring(indiceLettre, indiceLettre + 1);

			if (lettresDejaDonnees.contains(lettreActuelle)) {
				nouvelAffichage += lettreActuelle;
			} else {
				nouvelAffichage += "_";
			}
		}

		labelMotADeviner.setText(nouvelAffichage);
	}

	private void traitementSiLettreDejaEntree() {
		String nomJoueur = gestionJeu.getNomJoueur();
		zoneDeNotification.setText(nomJoueur + ". Tu as déjà saisie la lettre que tu viens de saisir.");

	}


	private void actualiserBarreDeVie() {
		int pointDeVie = getPointDeVie();
		ObservableList<Node> childrens = barreDeVie.getChildrenUnmodifiable();

		for (int i = 1; i < childrens.size(); i++) {
			childrens.get(i).setVisible(i <= pointDeVie);
		}
		
	}
	
	private int getPointDeVie() {
		return gestionJeu.getNbMaxErreurs() - gestionJeu.getNbErreurs() + 1;
	}
	
	private void actualiserDessinPendu() {
		String nomImage = (getPointDeVie() - 1) + "vie.png";
		
		//Image dessinPendu = new Image(Ressources.trouveImage(nomImage));
		//imageViewPendu.setImage(dessinPendu);
	}

}
