package pakotne;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class Metodes {
	
	//man ar tām sūda metodēm nekas neiet argh krc nebūs
	//klases man ir vismaz divas jebkurā gadījumā,
	//MĒGINĀJU JĒGPILNI BET MAN TIE NESANĀK UN UZ ŠĪ DATORA KAĶU TANTES NAV ES NEVARU UZ TO SKATĪTIES >:(
	static int studSk;
	static int kritSk;
	static double atlSvars;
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
	
	public static void VertejumaIevade() {
		// Norāda vērtējumu kādu ieguvis katrs audzēknis par katru kritēriju
		for(int i=0; i<kriterijaVertejums.length; i++) {
			for(int j=0; j<kriterijaVertejums[i].length; j++) {
				do {
					kriterijaVertejums[i][j] = GalvenaKlase.skaitlaParbaude("Kāds ir "+studenti[i]+" vērtējums par "+kriteriji[i]+"?", 
							1, 10);
				}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
			}
		}
	}
	
	public static void Labot() {
		for(int i=0; i<kriteriji.length; i++) {
			do {
				kriteriji[i] = JOptionPane.showInputDialog(null, "Jaunais "+kriteriji[i]+ " nosaukums");
			} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
		}
	}
	
	public static void LabotSvaru() {
		int max = 100, skaits = 1;
		for(int i=0; i<kriteriji.length; i++) {
			
			// Norāda katra kritērija svaru
			do {
				kriterijaSvars[i] = GalvenaKlase.skaitlaParbaude("Kāds ir "+kriteriji[i]+" kritērija jaunais svars? Pieejams: "+max, 
						5, 90);
				
				
				/* Minimālā KATRA ATLIKUŠĀ kritērija svars ir 5
				 * kopējai svaru vērtībai ir jābūt 100 (ne mazāk, ne vairāk)
				*/
				atlSvars = (max - kriterijaSvars[i]) / (double)(kriteriji.length - skaits);
			} while(kriterijaSvars[i]>max || kriterijaSvars[i]<5 || 
				  (i != kriteriji.length-1 && kriterijaSvars[i] == max) ||
				  (i == kriteriji.length-1 && (max - kriterijaSvars[i])  > 0) 
				  || atlSvars < 5);
			max -= kriterijaSvars[i];
			skaits++;
		}
	}
	
	public static void LabotVertejumu() {
		for(int i=0; i<kriterijaVertejums.length; i++) {
			for(int j=0; j<kriterijaVertejums[i].length; j++) {
				do {
					kriterijaVertejums[i][j] = GalvenaKlase.skaitlaParbaude("Kāds ir "+studenti[i]+" izlabotais vērtējums par "+kriteriji[i]+"?", 
							1, 10);
				}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
			}
		}
	}
	
	public static void GalaVert() {
		// Gala vērtējuma aprēķināšana
		double rezultats;
		for(int i=0; i<studenti.length; i++) {
			rezultats=0;
			for(int j=0; j<kriteriji.length; j++) {
				rezultats += ((double) kriterijaSvars[j]/100)*kriterijaVertejums[i][j];
			}
			semestraVertejums[i] = rezultats;
		}
		// Gala vērtējumu izvadīšana
		for(int i=0; i<studenti.length; i++) {	
			for(int j=0; j<kriteriji.length; j++) {
				JOptionPane.showMessageDialog(null, "Studenta "+studenti[i]+" vērtējums par kritēriju "+kriteriji[j]+
						" ir "+kriterijaVertejums[i][j]+
						", kura svars ir "+kriterijaSvars[j], "Informācija", JOptionPane.INFORMATION_MESSAGE);
			}
			JOptionPane.showMessageDialog(null, "Semestra vērtējums ir "+df.format(semestraVertejums[i])+" balles\n", 
					"Informācija", JOptionPane.INFORMATION_MESSAGE);
		}
	}
	
}
