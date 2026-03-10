package aulaOO;

public class ContaClienteConstrutor {
	//atributos
	    int agencia;
	    int numero;
	    Cliente cliente= new Cliente(); // esse cliente se refere -> Cliente.java String nome;
	    double saldo;                                               //String sobreNome
	    double limite;                                                //String cpf
	    
	   ContaClienteConstrutor (){
		   System.out.println("Teste de classe com construtor :");
	   }
	    
	  
	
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
