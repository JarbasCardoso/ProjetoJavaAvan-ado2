package aulaOO2;

  

   public class TesteConta01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Conta01 c1= new Conta01(); //instanciação
		
		Conta01 c2= new Conta01 ();
		
		
		c1.agencia=030;
		c1.numero=001;
		c1.nome="Clayton";
		c1.saldo=2000.00;
		c1.limite=10000.00;
		
		c2.agencia= 10;
		c2.numero=200;
		c2.nome="Jarbas";
		c2.saldo=22000.00;
		c2.limite=530000.00;
		
		
		System.out.println("==================");
		System.out.println("Numero da conta: " + c1.numero);
		System.out.println("Agencia : " + c1.agencia);
		System.out.println("Titular : " +c1.nome);
		System.out.println("Saldo da conta : " +c1.saldo);
		System.out.println("Limite : " +c1.limite);
		
		c1.sacar(20);
		System.out.println("Saldo atual : " +c1.saldo);
		
		c1.depositar(100);
		System.out.println("Saldo atual : " +c1.saldo);
		
		System.out.println("==================");
		System.out.println("Numero da conta: " + c2.numero);
		System.out.println("Agencia : " + c2.agencia);
		System.out.println("Titular : " +c2.nome);
		System.out.println("Saldo da conta : " +c2.saldo);
		System.out.println("Limite : " +c2.limite);
		
		c2.sacar(95000);
		System.out.println("Saldo atual : " +c2.saldo);
		
		c2.depositar(9898100);
		System.out.println("Saldo atual : " +c2.saldo);

	}

}
