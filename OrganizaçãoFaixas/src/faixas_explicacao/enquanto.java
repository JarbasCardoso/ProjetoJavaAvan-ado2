package faixas_explicacao;

import java.util.Scanner;
public class enquanto {

	public static void main(String[] args) {
	
            Scanner  sc= new Scanner (System.in);
            
           int x=sc.nextInt();
           int soma=0;
           while(x>9) {
        	    soma=soma+x;
        		x= sc.nextInt();
            
           }
        	System.out.println(" O valor da soma é :" +soma);  
            sc.close();

}

}