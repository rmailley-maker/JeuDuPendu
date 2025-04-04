package application.controleurs;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.util.Callback;
import metier.Options;


/**
 * Contrôleur de la fenêtre modale personnalisée d'Options paramétrables.
 */
public class DialogueOptions extends ControleurAvecFondDeCouleur {
	private Options options;
	/*
	 * Scenebuilder ne permet pas la création d'un ToggleGroup sans
	 * le placement d'au moins un Toggle (un RadioButton par exemple).
	 * Les RadioButtons sont générés à partir d'une énumération de la
	 * classe métier Option donc on placera manuellement ce ToggleGroup
	 * dans l'interface et on lui ajoutera les RadioButtons générés.
	 */
    private ToggleGroup groupeBoutonsCouleurDeFond;
	@FXML private Label labelMAJOptions;
	@FXML private Slider tailleDePoliceDuMot;
	@FXML private ChoiceBox<Options.Dictionnaire> dictionnaire;
	@FXML private VBox vboxBoutonsRadio;
	@FXML private VBox pane;

	public DialogueOptions(Options options) {
		super(options);
		this.options = options;
	}

	@Override
	@FXML
	protected void initialize() {
		super.initialize();
		this.tailleDePoliceDuMot.setValue(this.options.getTailleDePoliceDuMot());
		this.tailleDePoliceDuMot.setMax(Options.TAILLE_DE_POLICE_MAXIMALE);
		this.tailleDePoliceDuMot.setMin(Options.TAILLE_DE_POLICE_MINIMALE);

		// Remplissage des Controls JavaFX en fonction des valeurs possibles
		// que peuvent prendre les énumérations de Options.
		int j=0;
        this.groupeBoutonsCouleurDeFond = new ToggleGroup();
		for (Options.Couleur couleur: Options.Couleur.values()) {
			j++;
			RadioButton boutonRadio = new RadioButton(couleur.getTexte());
			boutonRadio.setUserData(couleur);
			boutonRadio.setId("id"+j);
			boutonRadio.setToggleGroup(groupeBoutonsCouleurDeFond);
			if (this.options.getCouleurDuFond().equals(couleur)) {
				boutonRadio.setSelected(true);
			} else {
				boutonRadio.setSelected(false);
			}
			this.vboxBoutonsRadio.getChildren().add(boutonRadio);
		}

		this.dictionnaire.setItems(
				FXCollections.observableArrayList(Options.Dictionnaire.values()));
		int i = 0;
		for (Options.Dictionnaire dictionnaire: Options.Dictionnaire.values()) {
			if (dictionnaire.equals(this.options.getDictionnaire())) {
				break;
			}
			i++;
		}
		dictionnaire.getSelectionModel().clearAndSelect(i);
	}
	
	@FXML private void selectionInterface() {
		this.labelMAJOptions.setText("");
	}

	@FXML private void selectionJeu() {
		this.labelMAJOptions.setText(
				"Note: ces changements seront appliqués lors " +
				"de la prochaine partie");
	}

	public Options.Couleur getCouleurDeFond() {
		return (Options.Couleur) this.groupeBoutonsCouleurDeFond.getSelectedToggle().getUserData();
	}

	public int getTailleDePoliceDuMot() {
		return (int) this.tailleDePoliceDuMot.getValue();
	}

	public Options.Dictionnaire getDictionnaire() {
		return this.dictionnaire.getSelectionModel().getSelectedItem();
	}
}