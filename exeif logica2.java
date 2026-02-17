import java.util.Scanner;
public class Exercicio_If_Ordem_Decrescente {
	
	public static void main(String[] args) {
		
		Scanner objn = new Scanner(System.in);
		int n1, n2;
		
		//Recebe os numeros e armazena nas variaveis
		System.out.println("Digite o primeiro numero: ");
		n1 = objn.nextInt();
		System.out.println("Digite o segundo numero: ");
		n2 = objn.nextInt();
		
		//if - Se
		if(n1 >= n2) {
			
			System.out.println(n1 + "\n" + n2);
		
		//else - senão
		}else {
			
			System.out.println(n2 + "\n" + n1);
			
		}
		
	}

}

import java.util.Scanner;

public class Exercicio_If_Login_Senha {
	
	public static void main(String[] args) {
		
		Scanner objetoLogin = new Scanner(System.in);
		
		//Login / nome
		System.out.println("Digite seu nome: ");
		String nome = objetoLogin.nextLine();
		
		//Senha
		System.out.println("Digite sua senha: ");
		String senha = objetoLogin.nextLine();
		
		//&& - E
		//if - se
		if(nome.equals("Roger") && senha.equals("123")) {
			
			System.out.printf("Usuario %s logado com sucesso!", nome);
			
		//else - senão
		}else {
			
			System.out.println("Usuario ou senha invalidos!");
			
		}
		
	}

}