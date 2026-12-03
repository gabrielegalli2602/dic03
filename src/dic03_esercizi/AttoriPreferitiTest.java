package dic03_esercizi;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		
		mieiAttori.attori.add("Johnny Depp");
		mieiAttori.attori.add("Keanue Reeves");
		mieiAttori.attori.add("Robert Downey Junior");
		mieiAttori.attori.add("Robert De Niro");
		mieiAttori.attori.add("George Clooney");
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.remove("George Clooney");
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.add(1,"George Clooney");
		mieiAttori.stampaLista();

	}

}
