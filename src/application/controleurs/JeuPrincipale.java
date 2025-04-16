package application.controleurs;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import application.Utilitaires;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToolBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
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
		this.gestionJeu = gestionJeu;
		this.options = options;
	}
	

	@FXML
	protected void initialize() {
		super.initialize();
		primaryStage.setTitle("Jeu du pendu - Partie en cours");
		
		ImageView premierCoeur = (ImageView)barreDeVie.getChildren().getLast();
		for(int i=1;i<=gestionJeu.getNbMaxErreurs();i++) {
			ImageView nouveauCoeur = new ImageView();
			nouveauCoeur.setFitHeight(premierCoeur.getFitHeight());
			nouveauCoeur.setFitWidth(premierCoeur.getFitWidth());
			barreDeVie.getChildren().add(nouveauCoeur);
			nouveauCoeur.setImage(premierCoeur.getImage());
			
		}
		try {
			gestionJeu.ChangerDico(Ressources.trouveDictionnaire(
					options.getDictionnaire().getNomDeFichier()));
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		zoneDeNotification.setText("");
		gestionJeu.InitialiserPartie();
		afficherConseilSiEllipse();
		Utilitaires.changerTailleDePolice(labelMotADeviner, options.getTailleDePoliceDuMot());
		actualiserAffichageMot();
		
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
				traitementSiLettreCorrecte(boutonLettre, positionsLettre, nbOccurenceLettre);
			} else {
				traitementSiLettreIncorrecte(boutonLettre);
			}

		}

	}

	private void traitementSiLettreIncorrecte(Button boutonAppuye) {
		gestionJeu.MAJNbErreurs();
		if (gestionJeu.MaxErreursDepasse()) {
			chargerEcranDeFin(false);
		} else {
			actualiserBarreDeVie();
			actualiserDessinPendu();
			String messageLettreIncorrecte = "Ho non " + gestionJeu.getNomJoueur() + ", la lettre que tu as entrée n'est pas dans le mot.";
			zoneDeNotification.setText(messageLettreIncorrecte);
			gestionJeu.MemoriserLettreChoisie(boutonAppuye.getText().charAt(0));
			boutonAppuye.setStyle("-fx-background-color: #e51400;");
		}

	}

	private void traitementSiLettreCorrecte(Button boutonAppuye, Vector<Integer> positionsLettreEntree,
			int nbOccurenceLettre) {

		char caractereEntree = boutonAppuye.getText().charAt(0);
		gestionJeu.MemoriserLettreChoisie(caractereEntree);

		if (gestionJeu.ToutTrouve()) {
			chargerEcranDeFin(true);
		} else {
			actualiserAffichageMot();
			String messageLettreCorrecte = "Tu as trouvé une lettre qui est correcte dans le mot, continue ainsi " + gestionJeu.getNomJoueur() + " !!";
			zoneDeNotification.setText(messageLettreCorrecte);
			boutonAppuye.setStyle("-fx-background-color: #60a917;");
		}

	}

	private void chargerEcranDeFin(boolean aGagne) {
		try {
			FXMLLoader loader = new FXMLLoader(Ressources.trouveFXML("Fin.fxml"));
			loader.setController(new Fin(gestionJeu, options, primaryStage, aGagne));
			BorderPane borderPane = loader.load();
			
			BorderPane racineActuelle = (BorderPane)(primaryStage.getScene().getRoot());
			ToolBar toolBar = (ToolBar)racineActuelle.getTop();
			borderPane.setTop(toolBar);
			primaryStage.getScene().setRoot(borderPane);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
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
			nouvelAffichage += " ";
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
		String nomImage = (getPointDeVie() - 1) + "_erreurs_restantes.png";
		
		Image dessinPendu = new Image(Ressources.trouveImage(nomImage));
		imageViewPendu.setImage(dessinPendu);
	}

	private void afficherConseilSiEllipse() {
		if (options.getTailleDePoliceDuMot() > options.TAILLE_DE_POLICE_PAR_DEFAUT &&
			gestionJeu.getMotMystere().length() > 7) {
			zoneDeNotification.setText(
					"Conseil: si vous voyez des ellipses('...') dans le mot à trouver, " +
					"redimensionnez votre fenêtre pour afficher pleinement celui-ci."
			);
		}
	}
}
