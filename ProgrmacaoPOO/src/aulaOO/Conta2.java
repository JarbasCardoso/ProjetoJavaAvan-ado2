package aulaOO;

public class Conta2 {
	//atributos
	    int agencia;
	    int numero;
	    String nome;
	    double saldo;
	    double limite;
	
	//metodos
	
	    boolean sacar (double valor ) {  //boolean requer retorno ( true ou false)
		  if ((this.saldo+this.limite) < valor) { //se valor do saque for superior ao disponivel
			                                      //na conta ( saldo+limte)  falso, o saque é 
		   return false;                          //bloqueado
		  } else {  //então 
			  
		    
	    	this.saldo =this.saldo-valor;
		    return true;                  //limite para sacar limite+saldo
		  }
	 }
	   void depositar (double valor) {
		 this.saldo=this.saldo+valor;
	 }

}
