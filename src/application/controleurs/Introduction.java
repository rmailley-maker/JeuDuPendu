package application.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Introduction {
	@FXML 
	private TextField nomJoueur;
	
	public Introduction() {
		
	}
	
	@FXML public void initialize() {
		
	}
	
	public String getNomJoueur() {
		return nomJoueur.getText();
	}
	
	
	
}
