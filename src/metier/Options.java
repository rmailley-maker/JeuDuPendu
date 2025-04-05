package metier;


/**
 * Classe métier représentant les options paramétrables du jeu.
 */
public class Options {
	/**
	 * Classe représentant une des trois couleurs de
	 * fonds paramétrables dans le jeu.
	 */
	public enum Couleur {
		BRUN_CLAIR("Brun clair", "#FFE6CC"),
		BLEU_CLAIR("Bleu clair", "#DAE8FC"),
		VERT_CLAIR("Vert clair", "#D5E8D4");

		private final String texte;
		private final String couleurHexadecimale;

		private Couleur(String texte, String couleurHexadecimale) {
			this.texte = texte;
			this.couleurHexadecimale = couleurHexadecimale;
		}

		public String getTexte() {
			return this.texte;
		}

		public String getCouleurHexadecimale() {
			return this.couleurHexadecimale;
		}
	};

	/**
	 * Classe représentant un des trois dictionnaires
	 * de mots paramétrables dans le jeu.
	 */
	public enum Dictionnaire {
		NOURRITURE("Nourriture", "nourriture.txt"),
		ANIMAUX("Animaux", "animaux.txt"),
		PRENOMS_FRANCAIS("Prénoms français", "prenoms_francais.txt");

		private final String texte;
		private final String nomDeFichier;

		private Dictionnaire(String texte, String nomDeFichier) {
			this.texte = texte;
			this.nomDeFichier = nomDeFichier;
		}

		public String getTexte() {
			return this.texte;
		}

		// Redondance car utilisé par ChoiceBox pour
		// déterminer le texte d'affichage d'un item.
		public String toString() {
			return this.getTexte();
		}

		public String getNomDeFichier() {
			return this.nomDeFichier;
		}
	};

	private Couleur couleurDuFond;
	private int tailleDePoliceDuMot;
	private Dictionnaire dictionnaire;

	public static int TAILLE_DE_POLICE_MINIMALE = 10;
	public static int TAILLE_DE_POLICE_MAXIMALE = 55;
	public static int TAILLE_DE_POLICE_PAR_DEFAUT = 30;

	public Options() {
		this.reinitialiser();
	}

	public void reinitialiser() {
		this.setCouleurDuFond(Couleur.BRUN_CLAIR);
		this.setTailleDePoliceDuMot(TAILLE_DE_POLICE_PAR_DEFAUT);
		this.setDictionnaire(Dictionnaire.NOURRITURE);
	}

	public Couleur getCouleurDuFond() {
		return couleurDuFond;
	}

	public void setCouleurDuFond(Couleur couleurDuFond) {
		this.couleurDuFond = couleurDuFond;
	}

	public int getTailleDePoliceDuMot() {
		return tailleDePoliceDuMot;
	}

	public void setTailleDePoliceDuMot(int tailleDePoliceDuMot) {
		if (tailleDePoliceDuMot < TAILLE_DE_POLICE_MINIMALE) {
			tailleDePoliceDuMot = TAILLE_DE_POLICE_MINIMALE;
		} else if (tailleDePoliceDuMot > TAILLE_DE_POLICE_MAXIMALE) {
			tailleDePoliceDuMot = TAILLE_DE_POLICE_MAXIMALE;
		}
		this.tailleDePoliceDuMot = tailleDePoliceDuMot;
	}

	public Dictionnaire getDictionnaire() {
		return dictionnaire;
	}

	public void setDictionnaire(Dictionnaire dictionnaire) {
		this.dictionnaire = dictionnaire;
	}
}
