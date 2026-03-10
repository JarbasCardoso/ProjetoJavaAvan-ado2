package aulaOO;

public class Conta {
	//atributos
	  public int agencia;
	  public  int numero;
	  public  String nome;
	  public   double saldo;
	  public  double limite;
	
	//metodos
	
	  public  void sacar (double valor ) {   //metodo tem assinatura esta fora das chaves
		                            //dentro das chaves o algoritmo 
		 double saldoAlterado=saldo-valor;
		 saldo=saldoAlterado;
		 //ou somente em uma linha :saldo=saldo-valor
		 //ou saldo -= valor;
	 }
	  public  void depositar (double valor) {
		 this.saldo=this.saldo+valor;
	 }

}
