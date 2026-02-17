public class Main {

    public static void main(String[] args) {


        int i = 1;

		while(i <= 10){

            System.out.println(i);
            i++;

        }

    }
}

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner objetoi = new Scanner(System.in);

        int i, n;
        i = 1;

        System.out.println("Digite um numero inteiro");
        n = objetoi.nextInt();

		while(i <= n){

            if(i % 2 == 0){

                System.out.println("par: " + i);
                i++;

            } else(i % 2 == 1){
                
                System.out.println("par: " + i);
                i++;

            }

            if(n < 0){

                break;

            }

        }

    }
}

import java.util.Scanner;
import java.util.Random;
public class Main {

    public static void main(String[] args) {

        Scanner objetoi = new Scanner(System.in);
        Random gerador = new Random();

        int p, t = 0;
        int n;
        boolean acerto = false;

        n = gerador.nextInt(101);

        System.out.println(n);

		while(acerto == false){

            System.out.println("Digite um numero de 0 a 100: ");
            p = objetoi.nextInt();
            t++;

            if(p == n){

                acerto = true;

                System.out.println("Você acertou, o numero era: " + n);

            } else if(p > n){
                
                System.out.println("O numero digitado é MAIOR");

            } else{

                System.out.println("O numero digitado é MENOR");

            }

        }

        System.out.println("Numero de tentativas: " + t);

    }
}

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner objetoi = new Scanner(System.in);
        double n;

        do {

            System.out.println("digite um numero de 1 a 5");
            n = objetoi.nextInt();

            if(n < 1|| n > 5){
                System.out.println("Numero incorreto, tente novamente");
            }

        } while(n < 1|| n > 5);

        System.out.println("Muito bem, algoritmo finalizado");

    }
}

