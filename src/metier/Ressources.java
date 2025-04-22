package metier;

import java.io.IOException;
import java.net.URL;

import application.Main;
import application.Utilitaires;

/**
 * Classe de méthodes statiques permettant de trouver les chemins
 * des différentes ressources nécessaires au bon fonctionnement du
 * programme et utilisant le module application.Main comme
 * chemin de recherche de base.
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

	/**
	 * Trouve l'URL utilisée par FXMLLoader pour charger une vue.
	 *
	 * @param nom nom de la vue à charger, avec son extension .fxml
	 * @return l'URL de la vue
	 */
	public static URL trouveFXML(String nom) throws IOException {
		return Utilitaires.lancerIoExceptionSiNull(
				Main.class.getResource("vues/" + nom),
				"impossible de charger la ressource: " + nom);
	}

	/**
	 * Trouve le chemin d'un fichier CSS à charger.
	 *
	 * @param nom nom du fichier CSS à charger, avec son extension .css
	 * @return le chemin du fichier CSS
	 */
	public static String trouveCSS(String nom) throws IOException {
		return Utilitaires.lancerIoExceptionSiNull(
				Main.class.getResource(nom).toExternalForm(),
				"impossible de charger la ressource: " + nom);
	}

	/**
	 * Trouve le chemin du dictionnaire à charger.
	 *
	 * @param nom nom du fichier à charger, avec son extension .txt
	 * @return le chemin du fichier de dictionnaire
	 */
	public static String trouveDictionnaire(String nom) throws IOException  {
		return Utilitaires.lancerIoExceptionSiNull(
				Main.class.getResource("../dictionnaires/" + nom).getPath(),
				"impossible de charger la ressource: " + nom);
	}

	/**
	 * Trouve le chemin de l'image à charger.
	 *
	 * @param nom nom du fichier d'image à charger, avec son extension
	 * @return le chemin du fichier d'image
	 */
	public static String trouveImage(String nom) throws IOException  {
		return Utilitaires.lancerIoExceptionSiNull(
				Main.class.getResource("../images/" + nom).toExternalForm(),
				"impossible de charger la ressource: " + nom);
	}
}
