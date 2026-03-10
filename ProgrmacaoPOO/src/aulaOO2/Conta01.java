package aulaOO2;

public class Conta01 {
	
	//atributos
			 int agencia;        //marcação booleana, forma fácil e simples se deu certo 
			 int numero;
			 String nome;
			 double saldo;
			 double limite;
			
			//metodos
			
			 void sacar (double valor ) {   //metodo tem assinatura esta fora das chaves
				                            //dentro das chaves o algoritmo 
				 double saldoAlterado=saldo-valor;
				 saldo=saldoAlterado;
				 //ou somente em uma linha :saldo=saldo-valor
				 //ou saldo -= valor;
			 }
			 void depositar (double valor) {  //tipo de retorno é obrigatorio. A consequencia do void, 
				 //ele faz e pronto não tem retorno
				 this.saldo=this.saldo+valor;
			 }	


}
