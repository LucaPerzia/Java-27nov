package es27nov;

public class Cliente {
	public int clienteID;
	boolean nuovoCliente;
	public double importoTotale;
	
	//cambia stato cliente
	public void cambiaStatoCliente() {
	nuovoCliente = !nuovoCliente;
	}
//metodo di stampa delle caratteristiche del cliente
		public void mostra() {
			System.out.println("ID del cliente: " + clienteID);
			System.out.println("L'account è di un nuovo cliente" + nuovoCliente);
			System.out.println("Importo totale: " + importoTotale + " euro");
		}
}
