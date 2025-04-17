package application.controleurs;

import java.util.ArrayList;

import java.util.Arrays;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import metier.Options;
import metier.codeclient.GestionJeu;

/**
 * Contrôleur de la scène de fin du jeu
 */
public class Fin extends ControleurAvecFondDeCouleur{
	private GestionJeu gestionJeu;
	private Stage primaryStage;
	//Ce booléen permet de savoir si le joueur a gagné ou perdu.
	//On pourra ainsi charger le message correspondant.
	private boolean gagne;
	@FXML
	private Label message;
	private ArrayList<String> differentsMessagesVictoires=new ArrayList<String>(Arrays.asList(
			" ! Mais seras-tu capable de gagner la prochaine partie ?"
			,".\n Penses-tu revenir jouer dans la journée ?"
			,".\n Crois-tu être le meilleur ?"));
	private ArrayList<String> differentsMessagesPertes=new ArrayList<String>(Arrays.asList(
			" ;(. Mais ne te décourage pas !\n Tu peux toujours gagner la prochaine partie;)"
			,".\n Mais n'oublie jamais que ceux qui ont gagné sont ceux qui ont tenté "
					+ "plusieurs fois leur chance ;)."
					,".\n Tu ne pourras que réussir la prochaine fois !"));

	public Fin(GestionJeu gestionJeu, Options options, Stage primaryStage, boolean gagne) {
		super(options);
		this.gestionJeu = gestionJeu;
		this.primaryStage = primaryStage;
		this.gagne = gagne;
	}

	private String getCommentaire() {
		int indice=(int)(Math.random()*3);
		if(gagne) {
			return "Félicitations " + gestionJeu.getNomJoueur() 
			+ differentsMessagesVictoires.get(indice);
		}else {
			return "Oh non ! Tu as perdu " + gestionJeu.getNomJoueur()
			+ differentsMessagesPertes.get(indice)
			+ "\n Le mot à deviner était "
			+ gestionJeu.getMotMystere()+".";
		}
	}

	@FXML protected void initialize() {
		super.initialize();
		primaryStage.setTitle("Jeu du pendu - Fin de Partie");
		message.setWrapText(true);
		message.setText(getCommentaire());
	}
}
