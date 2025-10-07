package pakotne;

import java.text.DecimalFormat;

import javax.swing.JOptionPane;

public class GalvenaKlase {
	//lai nevarētu ievadīt nederīgus intervālus
		public static int skaitlaParbaude(String zinojums, int min, int max) {
			String ievade;
			int skaitlis;
			
			while (true) {
				ievade = JOptionPane.showInputDialog(null, zinojums,
						"Datu ievade", JOptionPane.INFORMATION_MESSAGE);
				
				if(ievade == null)
					return -1;
				
				try {
					skaitlis = Integer.parseInt(ievade);
					if(skaitlis < min || skaitlis > max) {
						JOptionPane.showMessageDialog(null,
								"Norādīts nederīgs intervāls",
								"Nekorekti dati", JOptionPane.WARNING_MESSAGE);
						continue;
					}
					return skaitlis;
					
				} catch(NumberFormatException e) {
					JOptionPane.showMessageDialog(null,
							"Netika ievadīts vesels skaitlis",
							"Nepareizi ievadīts", JOptionPane.WARNING_MESSAGE);
				}
			}
			
		}
		
		public static void main(String[] args) {
			
			JOptionPane.showMessageDialog(null, "Es padodos, es centos izdarīt ko vajag >:(", "Brīdinājums", JOptionPane.ERROR_MESSAGE);
			
			int studSk, kritSk;
			DecimalFormat df = new DecimalFormat("0.#");
			
			// Audzēkņu skaita ievade
			studSk = skaitlaParbaude("Cik studentiem aprēķināsi gala vērtējumu?", 
					1, 20);
			
			String[] studenti = new String[studSk];
			
			// Vērtēšanas kritēriju skaita ievade
			kritSk = skaitlaParbaude("Cik būs kritēriji?", 
					1, 5);
			String[] kriteriji = new String[kritSk];
			int[] kriterijaSvars = new int[kritSk];
			int[][] kriterijaVertejums = new int[studSk][kritSk];
			double[] semestraVertejums = new double[studSk];
			
			String izvele;
			String[] darbibas = {"Ievadīt studentus", "Ievadīt kritērijus", "Ievadīt kritēriju svaru", "Ievadīt vērtējumu", 
					"Labot kritērijus", "Labot kritērija svaru", "Labot iegūto vērtējumu", "Aprēķināt gala vērtējumu", 
					"Saglabāt rezultātu failā", "Nolasīt rezultātu no faila", "Apturēt"};
			do {
				izvele = (String)JOptionPane.showInputDialog(null,
						"Izvēlies darbību", "Darbību izvēle",
						JOptionPane.QUESTION_MESSAGE, null,
						darbibas, darbibas[0]);
				
				if(izvele == null)
					izvele = "Apturēt";
			switch(izvele) {
			
			case "Ievadīt studentus":
				// Ievada audzēkņu vārdus, uzvārdus
				for(int i=0; i<studenti.length; i++) {
					do {
						studenti[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". studenta vārdu");
					} while(!studenti[i].matches("^[\\p{L} ]+$"));
				}
				break;
				
			case "Ievadīt kritērijus":
				//definē kritērijus
				for(int i=0; i<kriteriji.length; i++) {
					do {
						kriteriji[i] = JOptionPane.showInputDialog(null, "Ievadi "+(i+1)+". kritēriju");
					} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
				}
				break;
				
			case "Ievadīt kritēriju svaru":
				int maxSvars = 100, sk = 1;
				double atlSvars;
				for(int i=0; i<kriteriji.length; i++) {
					
					// Norāda katra kritērija svaru
					do {
						kriterijaSvars[i] = skaitlaParbaude("Kāds ir "+kriteriji[i]+" kritērija svars? Pieejams: "+maxSvars, 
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
				break;
				
			case "Ievadīt vērtējumu":
				// Norāda vērtējumu kādu ieguvis katrs audzēknis par katru kritēriju
				for(int i=0; i<kriterijaVertejums.length; i++) {
					for(int j=0; j<kriterijaVertejums[i].length; j++) {
						do {
							kriterijaVertejums[i][j] = skaitlaParbaude("Kāds ir "+studenti[i]+" vērtējums par "+kriteriji[i]+"?", 
									1, 10);
						}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
					}
				}
				break;
				
			case "Labot kritērijus":
				for(int i=0; i<kriteriji.length; i++) {
					do {
						kriteriji[i] = JOptionPane.showInputDialog(null, "Jaunais "+kriteriji[i]+ " nosaukums");
					} while(!kriteriji[i].matches("^[\\p{L} ]+$"));
				}
				break;
				
			case "Labot kritērija svaru":
				int max = 100, skaits = 1;
				for(int i=0; i<kriteriji.length; i++) {
					
					// Norāda katra kritērija svaru
					do {
						kriterijaSvars[i] = skaitlaParbaude("Kāds ir "+kriteriji[i]+" kritērija jaunais svars? Pieejams: "+max, 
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
				break;
				
			case "Labot iegūto vērtējumu":
				for(int i=0; i<kriterijaVertejums.length; i++) {
					for(int j=0; j<kriterijaVertejums[i].length; j++) {
						do {
							kriterijaVertejums[i][j] = skaitlaParbaude("Kāds ir "+studenti[i]+" izlabotais vērtējums par "+kriteriji[i]+"?", 
									1, 10);
						}while(kriterijaVertejums[i][j]<0 || kriterijaVertejums[i][j]>10);
					}
				}
				break;
				
			case "Aprēķināt gala vērtējumu":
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
				break;
				
			case "Saglabāt rezultātu failā":
				break;
				
			case "Nolasīt rezultātu no faila":
				break;
				
			case "Apturēt":
				JOptionPane.showMessageDialog(null, "Programma apturēta!", "Informācija", JOptionPane.INFORMATION_MESSAGE);
				break;
			}
			} while(!izvele.equals("Apturēt"));
			
		}
	}