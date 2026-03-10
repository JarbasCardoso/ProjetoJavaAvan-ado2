package comparacao_logica;

import java.util.Scanner;

public class primeiro_caso2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         int hora; //usuario responde com um valor de hora que será usado pelo java
         
         System.out.println("Quantas horas por favor?");
         hora=sc.nextInt();
         
         if (hora <=12) {  //se o valoor for menor de 12 bom dia
        	 System.out.println("Bom dia");
			
		} //se for maior entra no else, mas com 2 possibilidades
         else{
        	 if (hora <18) {
        		 System.out.println("Bom tarde");	
			}
			
         
         else {
			System.out.println("Boa Noite");
		}
         }
    sc.close();
      
}
}