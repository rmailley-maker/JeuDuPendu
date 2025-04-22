package application.controleurs;

import java.io.IOException;

import application.Utilitaires;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import metier.Options;
import metier.Ressources;
import metier.codeclient.GestionJeu;

/**
 * Contrôleur de la barre d'outils
 */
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

	/**
	 * Action correspondant au clic sur le bouton "jouer".
	 * <p>
	 * Cette méthode permet de charger la vue du jeu et d'initialiser
	 * le contrôleur de cette vue.
	 */
	@FXML void jouer() {
		try {
			FXMLLoader loader = new FXMLLoader(Ressources.trouveFXML("JeuPrincipale.fxml"));
			loader.setController(new JeuPrincipale(gestionJeu,options,primaryStage));
			BorderPane borderPane = loader.load();
			borderPane.setTop(barre);
			primaryStage.getScene().setRoot(borderPane);
		}catch(IOException e) {
			Utilitaires.afficherErreurChargementRessourceEtQuitterApplication(e.getMessage());
		}
	}

	/**
	 * Action correspondant au clic sur le bouton "quitter".
	 */
	@FXML void quitter() {
		Platform.exit();
	}

	/**
	 * Action correspondant au clic sur le bouton "paramètres".
	 * <p>
	 * Cette méthode permet de charger la fenêtre modale permettant
	 * de modifier les options.
	 */
	@FXML void ouvrirDialogueOptions() {
		Dialog<ButtonType> dialog = new Dialog<>();
		Utilitaires.changerCouleurDeFondAPartirDOptions(dialog.getDialogPane(), options);

		dialog.setTitle("Jeu du pendu - Configurer les options paramétrables");
		dialog.setHeaderText("");

		try {
			FXMLLoader loader = new FXMLLoader(Ressources.trouveFXML("DialogueOptions.fxml"));
			DialogueOptions controleurDialogueOptions = new DialogueOptions(this.options);
			loader.setController(controleurDialogueOptions);
			VBox racine = loader.load();
			dialog.getDialogPane().setContent(racine);

			ButtonType typeBoutonValider = new ButtonType("Valider", ButtonData.OK_DONE);
			ButtonType typeBoutonAnnuler = new ButtonType("Annuler", ButtonData.CANCEL_CLOSE);
			ButtonType typeBoutonReinitialiser =
					new ButtonType("Réinitialiser", ButtonData.OTHER);
			dialog.getDialogPane().getButtonTypes()
					.addAll(typeBoutonValider, typeBoutonAnnuler, typeBoutonReinitialiser);
			dialog.setResultConverter(new Callback<ButtonType, ButtonType>() {
				@Override
				public ButtonType call(ButtonType typeBoutton) {
					if (typeBoutton == typeBoutonValider) {
						options.setCouleurDuFond(
								controleurDialogueOptions.getCouleurDeFond());
						options.setTailleDePoliceDuMot(
								controleurDialogueOptions.getTailleDePoliceDuMot());
						options.setDictionnaire(
								controleurDialogueOptions.getDictionnaire());
					} else if (typeBoutton == typeBoutonReinitialiser) {
						options.reinitialiser();
					} else {
						typeBoutton = null;
					}
					if (typeBoutton != null) {
						Utilitaires.changerCouleurDeFondAPartirDOptions(
								primaryStage.getScene().getRoot(),
								options);
					}

					return typeBoutton;
				}
			});
			dialog.getDialogPane().getStylesheets().add(Ressources.trouveCSS("dialog.css"));
			dialog.showAndWait();
		} catch (Exception e) {
			Utilitaires.afficherErreurChargementRessourceEtQuitterApplication(e.getMessage());
		}
	}

	/**
	 * Action correspondant au clic sur le bouton "support".
	 * <p>
	 * Cette méthode permet de charger la fenêtre modale permettant d'accéder
	 * aux règles du jeu et au support.
	 */
	@FXML void ouvrirSupport() {
		Alert support = new Alert(AlertType.INFORMATION);
		support.setTitle("Règles et support");
		support.setHeaderText("Règles et support");
		support.setContentText("Règles : bla, bla ... \n Support : bla, bla ...");
		support.showAndWait();
	}

}
