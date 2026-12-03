package dic03_esercizi;

public class Vacanze {
	
	public int[] giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		
		giorniVacanze = new int[4];
		
		giorniVacanze[0] = 10;
		giorniVacanze[1] = 15;
		giorniVacanze[2] = 20;
		giorniVacanze[3] = 25;
		
	}
	
	public void mostraGiorniVacanze() {
		
		int[] range = {0,3,5};
		
		if (anniDiServizio < 0) {
			
			System.out.println("Anni inseriti non correttamente");
			
		}	else {
			
				int indice = 3;
			
				for (int i=0;i<3;i++) {
				
					if (anniDiServizio<=range[i]) {
					
						indice = i;
						break;
					
					}
				
				}
				
				System.out.println(giorniVacanze[indice]);
			
			}
		
	}

}
