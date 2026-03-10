

package escola;

public class SistemaEscolar {

	public static void main(String[] args) {
		//1.Primeiro criamos o ser humano (Aluno)
		Aluno novoAluno=new Aluno();
		novoAluno.nome="Ricardo Santos";
		novoAluno.ra="1234-x";
		
		//2.Depois criamos a matricula
		Matricula mat=new Matricula();
		mat.numeroMatricula=2026001;
		mat.turma="Java Avançado-Manhã Ciclo3";
		//3.CONEXÃO Vinculamos o aluno a essa matricula especifica
		
		mat.aluno=novoAluno;
		
		//4 Agora podemos acessar o nome do aluno ATRAVÉS da matricula
		
	   System.out.println("Matricula confirmada");
	   System.out.println("Aluno:"  +mat.aluno.nome);
	   System.out.println("RA:"  + mat.aluno.ra);
	   
	   //usando metodo matricula
	   mat.registrarNota (9.5);

	}

}
