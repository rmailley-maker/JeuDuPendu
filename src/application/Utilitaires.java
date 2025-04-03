package application;

import javafx.scene.Parent;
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
}
