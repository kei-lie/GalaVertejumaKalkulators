package pakotne;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class Metodes {
	
	//man ar tām sūda metodēm nekas neiet argh krc nebūs
	//klases man ir vismaz divas jebkurā gadījumā,
	//MĒGINĀJU JĒGPILNI BET MAN TIE NESANĀK UN UZ ŠĪ DATORA KAĶU TANTES NAV ES NEVARU UZ TO SKATĪTIES >:(
	
	public int Studenti() {
		int studSk;
		DecimalFormat df = new DecimalFormat("0.#");
		
		// Audzēkņu skaita ievade
		studSk = GalvenaKlase.skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 
				1, 20);
		
		return studSk;
	}
	
	public int Kriteriji() {
		int kritSk;
		kritSk = GalvenaKlase.skaitlaParbaude("Cik būs kritēriji?", 
				1, 5);
		
		return kritSk;
	}
	
	public	String[] studenti = new String[Studenti()];
	public String[] kriteriji = new String[Kriteriji()];
	public	int[] kriterijaSvars = new int[Kriteriji()];
	public	int[][] kriterijaVertejums = new int[Studenti()][Kriteriji()];
	public	double[] semestraVertejums = new double[Studenti()];
	
	public static void StudentuIevade() {
	//	int st = Studenti();
		// Ievada audzēkņu vārdus, uzvārdus
	//	for(int i=0; i<studenti; i++) {
	//		do {
	//			studenti[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". studenta vārdu");
	//		} while(!studenti[i].matches("^[\\p{L} ]+$"));
	//	}
	}
	
}
