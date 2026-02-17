/*
import java.util.Scanner;
public class Main {
	
	public static void main(String[] args) {
		Scanner objIdade = new Scanner(System.in);
		
		int idade;
		System.out.println("Digite sua idade");
		idade = objIdade.nextInt();
		
		if(idade >= 18){
		    System.out.println("Maior de idade");
		} else {
		    System.out.println("Menor de idade");
		}
	}

}

*/

/*
import java.util.Scanner;
public class Main {
	
	public static void main(String[] args) {
		Scanner objNota = new Scanner(System.in);
		
		double n1, n2, n3, n4, m;
		
		System.out.println("Digite A nota 1");
		n1 = objNota.nextDouble();
		
		System.out.println("Digite A nota 2");
		n2 = objNota.nextDouble();
		
		System.out.println("Digite A nota 3");
		n3 = objNota.nextDouble();
		
		System.out.println("Digite A nota 4");
		n4 = objNota.nextDouble();
		
		m = (n1 + n2 + n3 + n4) / 4;
		
		if(m >= 7){
		    System.out.println("Media: " + m + " - Situação: passou de ano");
		} else {
		    System.out.println("Media: " + m + " - Situação: reprovou de ano");
		}
	}

}

*/

import java.util.Scanner;
public class Main {

	public static void main(String[] args){

		Scanner objFruta = new Scanner(System.in);
		String fruta_1, fruta_2;

		System.out.println("o nome da primeira Fruta");
		fruta_1 = objFruta.nextLine();
		System.out.println("o nome da segunda Fruta");
		fruta_2 = objFruta.nextLine();

		if(fruta_1.equals("Maça") && fruta_2.equals("Banana")){
			
			System.out.println("A fruta 1 e Maca e a Fruta 2 e Banana");
			
		}else {
			
			System.out.println("Voce nao digitou as duas frutas corretamente!");
			
			
		}

	}
}