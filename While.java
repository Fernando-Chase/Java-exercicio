/* import java.util.Scanner;
public class Main {

	public static void main(String[] args){

		Scanner objFruta = new Scanner(System.in);
		String fruta;

		System.out.println("o nome de uma Fruta");
		fruta = objFruta.nextLine();
		
		switch(fruta) {

			case "Banana":
				System.out.println("Você digitou Banana");
				break;

			case "Laranja":
				System.out.println("Você digitou Laranja");
				break;

			case "Uva":
				System.out.println("Você digitou Uva");
				break;

			default:

				System.out.println("Você não digitou uma fruta valida");
				break;

		}


	}
}
*/
public class Main {

	public static void main(String[] args){

		Scanner objmes = new Scanner(System.in);
		int mes;

		System.out.println("o numero do mes");
		mes = objmes.nextInt();
		
		switch(mes) {

			case 1: case 2: case 3: case 4: case 5:
				System.out.println("Mês esta entre 1 e 5");
				break;

			case 6:
			case 7:
			case 8:
			case 9:
			case 10:
				System.out.println("Mês esta entre 6 e 10");
				break;

			case 11:
			case 12:
				System.out.println("Mês esta entre 11 e 12");
				break;

			default:
				System.out.println("Mês invalido");
				break;

		}


	}
}