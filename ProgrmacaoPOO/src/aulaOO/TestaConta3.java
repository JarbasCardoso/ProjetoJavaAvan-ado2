package aulaOO;

public class TestaConta3 {
    public static void main(String[] args) {
		
    	
    	
    	
		
    	Conta c1;  //quando cria c1 cria ponteiro da classe
    	c1=new Conta(); // cria new cria area de memoria 
    	c1.saldo=100;
    	
    	System.out.println("Valor saldo conta c1:" +c1.saldo);
    	//System.out.println("Valor saldo conta c2:" +c2.saldo);
    	
    	Conta c2;
    	c2=new Conta();
    	c2.saldo=200;
    	
    	System.out.println("Valor saldo conta c1:" +c1.saldo);
    	System.out.println("Valor saldo conta c2:" +c2.saldo);
    }		
}

