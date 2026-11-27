package es27nov;

public class ClienteTest {

	public static void main(String[] args) {
		Cliente mioCliente = new Cliente();
		mioCliente.clienteID = 1234;
		mioCliente.nuovoCliente = true;
		mioCliente.importoTotale = 0.0;
		
		mioCliente.mostra();
		

	}

}
