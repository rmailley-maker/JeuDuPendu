package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import metier.Ressources;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader1=new FXMLLoader(Ressources.trouveFXML("BarreOutils.fxml"));
			Pane root=loader1.load();
			
			GridPane grid=(GridPane) root.lookup("#intro");
			
			FXMLLoader loader2=new FXMLLoader(Ressources.trouveFXML("Introduction.fxml"));
			VBox vbox=loader2.load();
			
			vbox.getChildren().add(grid);
			Scene scene = new Scene(vbox,700,400);
			
			scene.getStylesheets().add(Ressources.trouveCSS("application.css"));
			primaryStage.setScene(scene);
			primaryStage.show();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
