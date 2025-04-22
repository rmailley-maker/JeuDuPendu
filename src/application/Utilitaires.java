package application;

import java.io.IOException;

import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import metier.Options;

/**
 * Classe de méthodes statiques utilitaires pour code JavaFX.
 */
public class Utilitaires {
	private Utilitaires() {
	}

	public static void changerCouleurDeFondAPartirDOptions(Parent parent, Options options) {
		parent.setStyle(
				"-fx-background-color: " +
				options.getCouleurDuFond().getCouleurHexadecimale() +
				";");
	}

	public static void changerTailleDePolice(Parent parent, int tailleDePolice) {
		parent.setStyle("-fx-font-size: " + tailleDePolice + "px;");
	}

	public static void afficherErreurChargementRessourceEtQuitterApplication(String message) {
		Alert support = new Alert(AlertType.ERROR);
		support.setTitle("Erreur fatale");
		support.setHeaderText("");
		support.setContentText(message);
		support.showAndWait();
		Platform.exit();
	}
	
	public static <T> T lancerIoExceptionSiNull(T t, String message) throws IOException {
		if (t == null) {
			throw new IOException(message);
		}
		return t;
	}
}
