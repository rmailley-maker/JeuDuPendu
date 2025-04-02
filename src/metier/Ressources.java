package metier;

import java.net.URL;

import application.Main;

/**
 * Classe de méthodes statiques permettant de trouver les chemins
 * des différentes ressources nécessaires au bon fonctionnement du
 * programme et utilisant le module Main comme chemin de recherche de base.
 * <p>
 * Note: toutes les méthodes de cette classe peuvent renvoyer null ou
 *       échouer avec une RuntimeException, ce qui n'est pas un
 *       problème car le manque d'une ressource doit entrainer un arrêt
 *       du programme de toute façon. Une gestion des erreurs plus
 *       poussée alourdirait le code pour rien.
 */
final public class Ressources {
	private Ressources() {
	}

	public static URL trouveFXML(String nom) {
		return Main.class.getResource("vues/" + nom);
	}

	public static String trouveCSS(String nom) {
		return Main.class.getResource(nom).toExternalForm();
	}

	public static String trouveDictionnaire(String nom) {
		return Main.class.getResource("../../dictionnaires/" + nom).getPath();
	}
}
