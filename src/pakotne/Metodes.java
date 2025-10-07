package pakotne;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class Metodes {
	
	//man ar tām sūda metodēm nekas neiet argh krc nebūs
	//klases man ir vismaz divas jebkurā gadījumā,
	//MĒGINĀJU JĒGPILNI BET MAN TIE NESANĀK UN UZ ŠĪ DATORA KAĶU TANTES NAV ES NEVARU UZ TO SKATĪTIES >:(
	static int studSk;
	static int kritSk;
	public int Studenti() {
		DecimalFormat df = new DecimalFormat("0.#");
		
		// Audzēkņu skaita ievade
		studSk = GalvenaKlase.skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 
				1, 20);
		
		return studSk;
	}
	
	public int Kriteriji() {
		kritSk = GalvenaKlase.skaitlaParbaude("Cik būs kritēriji?", 
				1, 5);
		
		return kritSk;
	}
	
	static	String[] studenti = new String[studSk];
	static String[] kriteriji = new String[kritSk];
	static	int[] kriterijaSvars = new int[kritSk];
	static	int[][] kriterijaVertejums = new int[studSk][kritSk];
	static	double[] semestraVertejums = new double[studSk];
	
	public static void StudentuIevade() {
		// Ievada audzēkņu vārdus, uzvārdus
		for(int i=0; i<studenti.length; i++) {
			do {
				studenti[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". studenta vārdu");
			} while(!studenti[i].matches("^[\\p{L} ]+$"));
		}
	}
	
	public static void KriterijuIevade() {
		//definē kritērijus
		for(int i=0; i<kriteriji.length; i++) {
			do {
				kriteriji[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". kritēriju");
			} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
		}
	}
	
	public static void KrSvars() {
		int maxSvars = 100, sk = 1;
		double atlSvars;
		for(int i=0; i<kriteriji.length; i++) {
			
			// Norāda katra kritērija svaru
			do {
				kriterijaSvars[i] = GalvenaKlase.skaitlaParbaude("Kāds ir "+kriteriji[i]+" kritērija svars? Pieejams: "+maxSvars, 
						5, 90);
				
				
				/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
				 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
				*/
				atlSvars = (maxSvars - kriterijaSvars[i]) / (double)(kriteriji.length - sk);
			} while(kriterijaSvars[i]>maxSvars || kriterijaSvars[i]<5 || 
				  (i != kriteriji.length-1 && kriterijaSvars[i] == maxSvars) ||
				  (i == kriteriji.length-1 && (maxSvars - kriterijaSvars[i])  > 0) 
				  || atlSvars < 5);
			maxSvars -= kriterijaSvars[i];
			sk++;
		}
	}
	
}
