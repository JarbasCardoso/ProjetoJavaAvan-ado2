package aulaOO;

    public class TestaContaCliente2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            ContaCliente2 cc2= new ContaCliente2();
//           Cliente cliente2 =new Cliente ();
          // cc1.cliente=cliente2;                     //a classe que esta sendo chamada não
           cc2.cliente.nome="Lucas Alves";                // foi instanciada cc1.cliente
           System.out.println("O Titular da conta cc2 é o:"  +cc2.cliente.nome);
	}

}
