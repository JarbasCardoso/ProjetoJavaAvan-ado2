package comparacao_logica;

import java.util.Scanner;

public class primeiro_caso {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         int hora;
         
         System.out.println("Quantas horas por favor?");
         hora=sc.nextInt();
         
         if (hora<12) {
        	 System.out.println("Bom dia");
			
		}
         else {
			System.out.println("Boa Tarde");
		}
    
    sc.close();
}
}