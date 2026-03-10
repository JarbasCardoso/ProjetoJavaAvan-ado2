package teste_processamento_poo;

public class Programa {

	public static void main(String[] args) {
		Funcionario f1=new Funcionario ();
		f1.numero=25;
		f1.horas=500;
		f1.valorHora=5.5;
		
		
		System.out.println("Funcionario:" +f1.numero);
		System.out.printf("Salario:%.2f\n", f1.calcularSalario());
		System.out.printf("Hora Extras:%.2f\n", f1.calcularHoraExtra(10));
		System.out.printf("Férias:%.2f\n", f1.calcularFerias());
		System.out.printf("Demissão:%.2f\n, ", f1.calcularDemissao());
        
		
		
		
		
		
         
	}
	}


