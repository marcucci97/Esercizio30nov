package gestionecontibancari;

public class ContoBancarioTest {

	public static void main(String[] args) {
		      
	ContoBancario conto1 = new ContoBancario(3000.0);
	conto1.versa(700.0);
	conto1.preleva(200.0);
	conto1.calcolaInteresse(3);

	System.out.println("________________________________________");

		        
	ContoBancario conto2 = new ContoBancario(2000.0);
	conto2.preleva(300.0);
	conto2.versa(100.0);
	conto2.calcolaInteresse(5);
	
	System.out.println("________________________________________");

    
	ContoBancario conto3 = new ContoBancario(1000.0);
	conto3.versa(1500.0);
	conto3.calcolaInteresse(2);
	
	}
}
