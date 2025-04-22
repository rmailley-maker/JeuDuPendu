package application;

import java.io.IOException;

import application.controleurs.BarreOutils;
import application.controleurs.Introduction;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import metier.Options;
import metier.Ressources;
import metier.codeclient.GestionJeu;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;


public class Main extends Application {
	private GestionJeu gestionJeu;
	private Options options;

	@Override
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loaderBarreOutils=new FXMLLoader(
					Ressources.trouveFXML("BarreOutils.fxml"));
			loaderBarreOutils.setController(new BarreOutils(gestionJeu,options,primaryStage));
			Pane root=loaderBarreOutils.load();

			GridPane grid=(GridPane) root.lookup("#intro");

			FXMLLoader loaderIntroduction = new FXMLLoader(
					Ressources.trouveFXML("Introduction.fxml"));
			loaderIntroduction.setController(new Introduction(options, gestionJeu));
			VBox vbox = loaderIntroduction.load();

			vbox.getChildren().add(grid);
			Scene scene = new Scene(vbox,800,600);

			scene.getStylesheets().add(Ressources.trouveCSS("application.css"));
			primaryStage.setTitle("Jeu du pendu");
			primaryStage.setScene(scene);
			primaryStage.setMinWidth(500);
			primaryStage.setMinHeight(500);
			primaryStage.show();

		} catch(Exception e) {
			Utilitaires.afficherErreurChargementRessourceEtQuitterApplication("BarreOutils.fxml ou Introduction.fxml");
		}
	}

	public static void main(String[] args) {
		launch(args);
	}

	public void init() {
		options=new Options();
		try {
			gestionJeu = new GestionJeu(
					Ressources.trouveDictionnaire(options.getDictionnaire().getNomDeFichier()));
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
}
