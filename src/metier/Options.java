package metier;


/**
 * Classe métier représentant les options paramétrables du jeu.
 */
public class Options {
	public enum Couleur {
		BRUN_CLAIR("Brun clair") {
			public String getCouleurHexadecimale() {
				return "#FFE6CC";
			}
		},
		BLEU_CLAIR("Bleu clair") {
			public String getCouleurHexadecimale() {
				return "#DAE8FC";
			}
		},
		VERT_CLAIR("Vert clair") {
			public String getCouleurHexadecimale() {
				return "#82B366";
			}
		};

		private final String texte;

		private Couleur(String texte) {
			this.texte = texte;
		}

		public String getTexte() {
			return this.texte;
		}

		public abstract String getCouleurHexadecimale();
	};

	public enum Dictionnaire {
		NOURRITURE("Nourriture") {
			public String getNomDeFichier() {
				return "nourriture.txt";
			}
		},
		ANIMAUX("Animaux") {
			public String getNomDeFichier() {
				return "animaux.txt";
			}
		},
		PRENOMS_FRANCAIS("Prénoms français") {
			public String getNomDeFichier() {
				return "animaux.txt";
			}
		};

		private final String texte;

		private Dictionnaire(String texte) {
			this.texte = texte;
		}

		public String getTexte() {
			return this.texte;
		}

		// Redondance car utilisé par ChoiceBox pour
		// déterminer le texte d'affichage d'un item.
		public String toString() {
			return this.getTexte();
		}

		public abstract String getNomDeFichier();
	};

	private Couleur couleurDuFond;
	private int tailleDePoliceDuMot;
	private Dictionnaire dictionnaire;

	public static int TAILLE_DE_POLICE_MINIMALE = 5;
	public static int TAILLE_DE_POLICE_MAXIMALE = 55;

	public Options() {
		this.reinitialiser();
	}

	public void reinitialiser() {
		this.setCouleurDuFond(Couleur.BRUN_CLAIR);
		this.setTailleDePoliceDuMot(30);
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
