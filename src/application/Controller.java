package application;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class Controller implements Initializable {
	
	@FXML
	private TextField txtWeight, txtHeight;
	
	@FXML
	private RadioButton radioMetric, radioImperial;
	
	@FXML
	private Button btnCalculate;
	
	@FXML 
	private ProgressBar progressBar;
	
	@FXML
	private Label lblResult;
	
	private double bmi;
	
	public double bmiMetric(double weight, double height) {
		return (weight / (height * height)) * 10000;
	}
	
	public double bmiImperial(double weight, double height) {
		return (weight / (height * height)) * 703;
	}
	
	public void calculateBMI() {
		
		try {
			double weight = Double.parseDouble(txtWeight.getText().trim());
			double height = Double.parseDouble(txtHeight.getText().trim());
			
			if (radioMetric.isSelected()) {
				bmi = bmiMetric(weight, height);
			} else if (radioImperial.isSelected()) {
				bmi = bmiImperial(weight, height);
			} else {
				lblResult.setText("Select units.");
				return;
			}
			
			lblResult.setText(String.format("BMI: %.2f", bmi));
			if (bmi < 18.5) {
				progressBar.setProgress(0.2);
				progressBar.setStyle("-fx-accent: red;");
			} else if (bmi < 25) {
				progressBar.setProgress(0.5);
				progressBar.setStyle("-fx-accent: green;");
			} else if (bmi < 30) {
				progressBar.setProgress(0.7);
				progressBar.setStyle("-fx-accent: yellow;");
			} else {
				progressBar.setProgress(1);
				progressBar.setStyle("-fx-accent: red;");
			}
			
		}
		catch (NumberFormatException e) {
			// TODO: handle exception
			lblResult.setText("Invalid format.");
		}
		
		
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		radioMetric.setSelected(true);
		
	}
	
}
