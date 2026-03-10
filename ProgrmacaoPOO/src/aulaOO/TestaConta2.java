package aulaOO;

public class TestaConta2 {
    public static void main(String[] args) {
		
		
		Conta2 c2= new Conta2();
		
		c2.agencia=050;
		c2.numero=001;
		c2.nome="Clayton";
		c2.saldo=2000.00;
		c2.limite=10000.00;
		
		System.out.println("==================");
		System.out.println("Numero da conta: " + c2.numero);
		System.out.println("Agencia : " + c2.agencia);
		System.out.println("Titular : " +c2.nome);
		System.out.println("Saldo da conta : " +c2.saldo);
		System.out.println("Limite : " +c2.limite);
		
//		c2.sacar(20);
//		System.out.println("Saldo atual : " +c2.saldo);
//		
//		c2.depositar(100);
//		System.out.println("Saldo atual : " +c2.saldo);
//		
		double valorSaque=20000;
		boolean resultado = c2.sacar(valorSaque);
		if (resultado) {
			System.out.println("Voce sacou R$ "+valorSaque+ "e seu valor atual é R$"+c2.saldo);
		} else {
            System.out.println("Saque NÃO efetuado, valor acima do permitido");
		}
		
		
		
		System.out.println("Saldo atual : " +c2.saldo);
		
    }		
}

