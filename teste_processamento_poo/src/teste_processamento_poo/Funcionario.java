package teste_processamento_poo;

public class Funcionario {
	
	int numero;
	double horas;
	double valorHora;
	
	
	double calcularSalario() {
		
		return horas*valorHora;
	}
	
	double calcularHoraExtra (double horasExtras) {
		
		return horasExtras*valorHora*15;
	}
	
	double calcularFerias () {
		
		return calcularSalario ()*1.33;
	}
	
	double calcularDemissao() {
		
		return calcularSalario ()*1.40;
	}

}
