package dic03_esercizi;

public class Vacanze {
	
	public int[] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		
		giorniVacanze = new int[7];
		
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 15;
		giorniVacanze[3] = 15;
		giorniVacanze[4] = 20;
		giorniVacanze[5] = 20;
		giorniVacanze[6] = 25;
		
	}
	
	public void mostraGiorniVacanze() {
		
		int indice = anniDiServizio;
		
		if (indice < 0) {
			
			System.out.println("Anni inseriti non correttamente");
			
		}	else if (indice <= 5) {
			
				System.out.println(giorniVacanze[indice]);
			
			}	else {
				
					System.out.println(giorniVacanze[6]);
				
				}
		
	}

}
