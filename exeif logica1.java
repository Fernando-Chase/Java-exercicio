import java.util.Scanner;
public class Main {

	public static void main(String[] args){

		Scanner objn = new Scanner(System.in);
		int n;

		System.out.println("Digite um numero");
		n = objn.nextInt();
		
		if(n % 2 == 0){

			System.out.println("O numero é par");

		} else{

			System.out.println("O numero é impar");

		}


	}
}

public class Main {

	public static void main(String[] args){

		Scanner objn = new Scanner(System.in);
		int n1, n2, d;

		System.out.println("Digite o primeiro numero");
		n1 = objn.nextInt();

		System.out.println("Digite o segundo numero");
		n2 = objn.nextInt();
		
		if(n1 >= n2){

			d = n1 - n2;

		} else{

			d = n2 - n1;

		}
	
		System.out.println("Primeiro numero: " + n1);
		System.out.println("Segundo numero: " + n2);
		System.out.println("Diferenca " + d);

	}\
}