
public class Exercicio01 {
	
	public static void main (String [] args) {
		
		int x, y, soma;
		x=10;
		y=30;
		soma=x+y;
		System.out.println("Valor de soma é :" +soma );
		
		
		int x1, y1, soma1;
		x1=10;
		y1=-30;
		soma1=x1+y1;
		System.out.println("Valor de soma é :" + soma1 );
		
		int x2, y2, soma2;
		x2=0;
		y2=-0;
		soma2=x2+y2;
		System.out.println("Valor de soma é :" + soma2 );
		
		int x3, y3, operacao;
		x3=8;
		y3=3;
		operacao=x3*y3;
		System.out.println("Valor de soma é :" + operacao );
		
		double x4 ,y4, operacao1;
		x4=8;
		y4=3;
		operacao1= (int)Math.pow(x4,y4);
		System.out.println("Valor de soma é :" + operacao1 );
		
		
		double x5 , operacao2;
		x5=10;
	
		operacao2= (double)Math.sqrt(x5);
		System.out.printf("Valor  é : %.2f\n", operacao2);
		
		double x6 , operacao3;
		x6=9998899;
	
		operacao3= (double)Math.cbrt(x6);
		System.out.printf("Valor  é : %.2f\n",operacao3);
		
		
		double x7, y7, operacao4;
		x7=111;
		y7=13;
		operacao4=x7/y7;
		
		System.out.printf("Valor é : %.2f\n", operacao3);
		System.out.printf("Valor é : %.2f\n", operacao4);
		System.out.printf("Valor  é : %.2f\n" , operacao4 );
		
		int x8,y8, soma8;
		
		x8=10;
		y8=20;
		
		soma8= x8++ + y8;
		System.out.println("O valor de soma :"  + soma8);
		
int x9,y9, soma9;
		
		x9=10;
		y9=20;
		
		soma9= ++x9 + y9;
		System.out.println("O valor de soma :"  + soma9);
		
		double x10 , raizcubica;
		x10=9998899988899888.989988;
	
		raizcubica= (double)Math.cbrt(x10);
		System.out.printf("Valor  é : %.6f\n",raizcubica);
		
		 
//		Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste círculo com quatro 
//		casas decimais conforme exemplos. 
//		 
//		Fórmula da área: area = π . raio2 
//		 
//		Considere o valor de π = 3.14159 
//		
		double x11,x12,x13 ,x14,area1,area2,area3,area4;
		 x11=2;
		 x12=100.64;
		 x13=150.0;	
		 x14=189.98;
		area1= Math.PI*Math.pow(x11,2);	
		area2= Math.PI*Math.pow(x12,2);
		area3= Math.PI*Math.pow(x13,2);	
		area4=Math.PI*Math.pow(x14,2);
	    System.out.printf("A Area da circunfrencia é : %.4f\n", area1);
	    System.out.printf("A Area da circunfrencia é : %.4f\n", area2);
	    System.out.printf("A Area da circunfrencia é : %.4f\n", area3);
	    System.out.printf("A Area da circunfrencia é : %.4f\n", area4);
	    
	    
	    
//	    Fazer um programa para ler quatro valores inteiros A, B, C e D. A seguir, 
//	    calcule e mostre a diferença do produto 
//	    de A e B pelo produto de C e D segundo a fórmula: DIFERENCA = (A * B - C * D).
	    
//	
	    
	    int A,B,C,D, DIFERENÇA;
	    
	    A=5;
	    B=6;
	    C=7;
	    D=8;
	    DIFERENÇA=  (A*B)- (C*D);
	    
	    System.out.println("O Valor da operaçãO é :"+DIFERENÇA);
	    
        int A1,B1,C1,D1, DIFERENÇA1;
	    
	    A1=5;
	    B1=6;
	    C1=-7;
	    D1=8;
	    DIFERENÇA1=  (A1*B1)- (C1*D1);
	    
	    System.out.println("O Valor da operação é :"+DIFERENÇA1);
	    
	    
//	    Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas,
//	    o valor que recebe por 
//	    hora e calcula o salário desse funcionário. A seguir, mostre o número 
	    //e o salário do funcionário, com duas casas 
//	    decimais.
//	    
	    
	    int Num_funcionario1,Num_funcionario2, Num_funcionario3;
	    double horas_trabalhadas1, valor_por_hora1,salario1;
	    double horas_trabalhadas2, valor_por_hora2,salario2;
	    double horas_trabalhadas3, valor_por_hora3,salario3;
	    
	         Num_funcionario1=25;
	         horas_trabalhadas1=100;
	         valor_por_hora1= 5.5;
	         
	         Num_funcionario2=01;
	         horas_trabalhadas2=200;
	         valor_por_hora2= 20.50;
	         
	         Num_funcionario3=6;
	         horas_trabalhadas3=145;
	         valor_por_hora3= 15;
	        salario1 = horas_trabalhadas1*valor_por_hora1;
	        salario2 = horas_trabalhadas2*valor_por_hora2;
	        salario3 = horas_trabalhadas3*valor_por_hora3;	 
	        
	        System.out.println("Numero do funcionário:" +Num_funcionario1);
	        System.out.printf("Salário total é : R$ %.2f\n", salario1);
	        System.out.println("Numero do funcionário:" +Num_funcionario2);
	        System.out.printf("Salário total é : R$ %.2f\n", salario2);
	        System.out.println("Numero do funcionário:" +Num_funcionario3);
	        System.out.printf("Salário total é : R$ %.2f\n", salario3);
	}

	    }


