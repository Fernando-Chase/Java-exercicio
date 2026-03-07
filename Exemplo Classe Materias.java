import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Materias aluno1 = new Materias("Python", 120, 59);
		Materias aluno2 = new Materias("Java", 80, 109);

		aluno1.nomeMateria = "Algebra";
		aluno1.quantidadeHoras = 40;		
		
		System.out.println(aluno1.nomeMateria);
		System.out.println(aluno1.quantidadeHoras);

		Scanner objeton = new Scanner(System.in);

		int qtdHoras, qtdAlunos;

		for(int i = 1; i <= 3; i++){

			System.out.println("Digite a carga horaria do curso " + i);
			qtdHoras = objeton.nextInt();
			System.out.println("Digite a quantidade de Alunos ");
			qtdAlunos = objeton.nextInt();

			aluno1.soma(i, qtdHoras, qtdAlunos);

		}
		
	}

}

public class Materias {
	
	//Atributos
	//public - Modificador de acesso
	//private - So pode ser lido ou alterado dentro da propria classe
	public String nomeMateria;
	public int quantidadeHoras = 0;
	public int quantidadeAlunos = 0;
	
	public Materias(String nMateria, int qtdeHoras, int qtdAlunos) {
		
		System.out.println("Materia: " + nMateria);
		System.out.println("Carga Horaria: " + qtdeHoras);
		System.out.println("Alunos Matriculados: " + qtdAlunos);
		System.out.println("------------------------\n");
		
	}
	
	int somaHoras = 0;
	int somaAlunos = 0;
	
	//Metodo para somar a quantidade de alunos e carga hor�ria
	//de todos os cursos
	public void soma(int turma, int qtdHoras, int qtdAlunos) {
		
		somaHoras = somaHoras + qtdHoras;
		somaAlunos = somaAlunos + qtdAlunos;
		
		System.out.println("Turma: " + turma);
		System.out.println("Horas: " + qtdHoras + " - Alunos: " + qtdAlunos);
		System.out.println("Acumulado Horas: " + somaHoras + " - Acumulado Alunos: " + somaAlunos);
		System.out.println("------------------------\n");

		
		
	}

}
