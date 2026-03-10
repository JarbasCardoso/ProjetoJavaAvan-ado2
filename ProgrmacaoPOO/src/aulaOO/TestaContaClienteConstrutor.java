package aulaOO;

    public class TestaContaClienteConstrutor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           ContaClienteConstrutor cc= new ContaClienteConstrutor();
           cc.cliente.nome="Lucas Alves";                
           System.out.println("O Titular da conta cc é o:"  +cc.cliente.nome);
	}

}
