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
		
		/*
		Atstāju to kas bija iepriekš izdarīts, jo vēlējos lai kaut kas vismaz strādā,
		un tad strādāt ar metodēm un censties saprast kā taisīt bet kaut kā nesanāca galīgi šoreiz
		*/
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
				Metodes.StudentuIevade();
				break;
				
			case "Ievadīt kritērijus":
				Metodes.KriterijuIevade();
				break;
				
			case "Ievadīt kritēriju svaru":
				Metodes.KrSvars();
				break;
				
			case "Ievadīt vērtējumu":
				Metodes.VertejumaIevade();
				break;
				
			case "Labot kritērijus":
				Metodes.Labot();
				break;
				
			case "Labot kritērija svaru":
				Metodes.LabotSvaru();
				break;
				
			case "Labot iegūto vērtējumu":
				Metodes.LabotVertejumu();
				break;
				
			case "Aprēķināt gala vērtējumu":
				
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