import java.util.Locale;
import java.util.Scanner;

public class Amizade4 {
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   Locale.setDefault(Locale.US);
           Scanner sc=new Scanner (System.in);
           double x;
           x=sc.nextDouble();
           double y;
           y=sc.nextDouble();
           double k;
           k=sc.nextDouble();
           System.out.printf("Você digitou :%.4f%n" ,x);
           System.out.printf("Você digitou :%.5f%n" ,y);
           System.out.printf("Você digitou :%.7f%n" ,k);
           
           sc.close();
	}

}
