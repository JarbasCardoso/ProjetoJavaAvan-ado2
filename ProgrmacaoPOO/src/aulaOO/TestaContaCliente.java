package aulaOO;

public class TestaContaCliente {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           ContaCliente cc1= new ContaCliente();
           Cliente cliente2 =new Cliente ();
           cc1.cliente=cliente2;                     //a classe que esta sendo chamada não
           cc1.cliente.nome="Jarbas";                // foi instanciada cc1.cliente
           System.out.println("O Titular da conta cc1 é o:"  +cc1.cliente.nome);
	}

}
