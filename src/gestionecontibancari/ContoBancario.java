package gestionecontibancari;

public class ContoBancario {

	double saldo;

	// costruttore: stampo il saldoIniziale
	public ContoBancario(double saldoIniziale) {
		saldo = saldoIniziale;
		System.out.println("Saldo iniziale: " + saldo + " euro");
	}

	// metodoVersamento
	public void versa(double importo) {
		saldo = saldo + importo;
		System.out.println("Versamento: " + importo + " euro");
		System.out.println("Saldo aggiornato: " + saldo + " euro");
	}

	// metodoPrelievo
	public void preleva(double importo) {
		saldo = saldo - importo;
		System.out.println("Prelievo: " + importo + " euro");
		System.out.println("Saldo aggiornato: " + saldo + " euro");
	}

	// metodoInteressi
	public void calcolaInteresse(int tasso) {
		double interesse = (saldo * tasso) / 100;
		saldo = saldo + interesse;
		System.out.println("Saldo con interesse del " + tasso + "%: " + saldo + " euro");
	}
}



