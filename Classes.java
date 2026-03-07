/*
 Tudo em Java é uma classe
 
 Classe são um conjunto de regras que um valor / objeto / imagem / vídeo vai seguir
 Quando instanciamos dentro de outros programas vamos usar esse conjunto
 de regras para tratar alguma coisa (API)
 
 Dentro da classe temos:
 
 Métodos - São as funcionalidades
 Atributos - Caracteristas (Variaveis)
 
 */

public class Classes {

	public static void main(String[] args) {
		
		Escola aluno1 = new Escola(1);
		Escola aluno2 = new Escola(2);
		Escola aluno3 = new Escola(3);
		Escola aluno4 = new Escola(4);
		Escola aluno5 = new Escola(5);
		
		aluno1.imprimirNumeros(10, 100);
		
	}

}

//Classe
//public - Modificador de acesso - public / privat / protected
//class - Indentifica para o Java que é uma classe
//Nome - Escola
public class Escola {
	
	/*
	 Dentro da classe eu posso criar quantos objetos / atributos eu quiser
	 
	 Exemplo:
	 
	 - Posso criar outras escolas com objetos e cada objeto será
	 um objeto separado possuindo suas próprias caracteristicas
	 só todos vão seguir as regras da classe
	 */
	
	public Escola(int aluno) {
		
		System.out.println("Aluno: " + aluno);
		
	}
	
	public void imprimirNumeros(int valorInicio, int valorFinal) {
		
		//for - para
		for(int contador = valorInicio; contador <= valorFinal; contador+=20) {
			
			System.out.println("Numero: " + contador);
			
		}
		
	}

}
