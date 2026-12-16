package guiFSMIO;

//Here to test both main
import javax.swing.*;
import javax.swing.plaf.nimbus.NimbusLookAndFeel;

public class TestViewer {
	
	 //First main of test (open interfaces)
	public static void main(String argv[]) throws Exception{
		//Classe principale de test
		//Ouvre chaque version de l'application
		
		UIManager.setLookAndFeel(new NimbusLookAndFeel());
		FSMIOViewerEditable<Character, Integer> testGeneriqueEditable = new FSMIOViewerEditable<>();
	}
}

