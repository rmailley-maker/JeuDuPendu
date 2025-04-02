package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader1=new FXMLLoader(getClass().getResource("./vues/BarreOutils.fxml"));
			Pane root=loader1.load();
			
			GridPane grid=(GridPane) root.lookup("#intro");
			
			FXMLLoader loader2=new FXMLLoader(getClass().getResource("./vues/Introduction.fxml"));
			VBox vbox=loader2.load();
			
			vbox.getChildren().add(grid);
			Scene scene = new Scene(vbox,700,400);
			
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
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
