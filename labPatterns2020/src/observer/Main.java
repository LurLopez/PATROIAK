package observer;

import java.util.Observable;

import domain.Covid19Pacient;

public class Main {

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		Observable pacient1=new Covid19Pacient("Lur", 35);
		new PacientObserverGUI(pacient1);
		new PacientThermometerGUI(pacient1);
		new PacientSymptomGUI((Covid19Pacient)pacient1);
		
		
		Observable pacient2=new Covid19Pacient("Ander", 35);
		new PacientObserverGUI(pacient2);
		new PacientThermometerGUI(pacient2);
		new PacientSymptomGUI((Covid19Pacient)pacient2);
	}


}
