package application.controleurs;

import application.Utilitaires;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import metier.Options;

/**
 * Classe de base pour les contrôleurs avec une couleur de fond
 * personnalisable dépendante d'un objet Options.
 * <p>
 * Ce contrôleur dépend de l'existence d'un conteneur racine dans la
 * vue nommé "conteneurRacine" dont la couleur de fond sera modifiée.
 * <p>
 * Note: Cette classe n'est pas instanciable et n'est qu'une classe
 * de base dont il faut hériter.
 */
public class ControleurAvecFondDeCouleur {
	protected Options options;
	@FXML private Pane conteneurRacine;

	protected ControleurAvecFondDeCouleur(Options options) {
		this.options = options;
	}

	@FXML protected void initialize() {
		this.MAJFondDeCouleur();
	}

	/**
	 * Met à jour la couleur de fond de la vue.
	 */
	@FXML public void MAJFondDeCouleur() {
		Utilitaires.changerCouleurDeFondAPartirDOptions(this.conteneurRacine, options);
	}
}
