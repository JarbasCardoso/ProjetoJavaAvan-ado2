package escola;

public class Matricula {
	
	int numeroMatricula; //identificador da matriculaem si
	String turma; //Ex "3º Ano A"
	Aluno aluno; //Aqui esta o desacoplamento a matricula NÃO é o aluno, ela possui um aluno
	double notaFinal;  //Nota Acumulada
	boolean ativo;  //Stattus da matricula( Trancada ou Ativa )
	
	//metodo registrar nota
	
	void registrarNota (double valor) {
		this.notaFinal=valor;
		System.out.println("Nota registrada para o aluno!");
	}

}
