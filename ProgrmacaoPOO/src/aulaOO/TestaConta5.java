package aulaOO;

public class TestaConta5 {
	
	
	
    public static void main(String[] args) {
    	Conta c1;  //quando cria c1 cria ponteiro da classe
    	c1=new Conta(); // cria new cria area de memoria 
    	c1.nome="Thiago";
    	
    	
    	Conta c2;
    	
    	c2= new Conta();
    	c2.nome="Thiago";
    	
    	if (c1.nome==c2.nome) {
			 System.out.println("As contas são iguais:");
		} else {
             System.out.println("As contas são diferentes");
		}
    }		
}

