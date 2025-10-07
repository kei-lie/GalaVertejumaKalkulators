package pakotne;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class Metodes {
	
	public static void Studenti() {
		int studSk, kritSk;
		DecimalFormat df = new DecimalFormat("0.#");
		
		// Audzēkņu skaita ievade
		studSk = GalvenaKlase.skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 
				1, 20);
		
		String[] studenti = new String[studSk];
		
		// Vērtēšanas kritēriju skaita ievade
		kritSk = GalvenaKlase.skaitlaParbaude("Cik būs kritēriji?", 
				1, 5);
		String[] kriteriji = new String[kritSk];
		int[] kriterijaSvars = new int[kritSk];
		int[][] kriterijaVertejums = new int[studSk][kritSk];
		double[] semestraVertejums = new double[studSk];
	}
	
	
	public static void StudentuIevade() {
		// Ievada audzēkņu vārdus, uzvārdus
	//	for(int i=0; i<studenti.length; i++) {
	//		do {
	//			studenti[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". studenta vārdu");
	//		} while(!studenti[i].matches("^[\\p{L} ]+$"));
	//	}
	}
	
}
