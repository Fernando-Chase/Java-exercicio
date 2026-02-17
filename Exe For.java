public class Main {
	
	public static void main(String[] args) {
		
		for(int i = 1; i <= 10; i++){

			System.out.println(i);

		}
		
	}

}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner objetom = new Scanner(System.in);

        String aluno;
        float n1, n2, m, sm, mt;

        sm = 0;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Digite o nome do aluno:");
            aluno = objetom.nextLine();

            System.out.println("Digite a primeira nota do aluno:");
            n1 = objetom.nextFloat();

            System.out.println("Digite a segunda nota do aluno:");
            n2 = objetom.nextFloat();

            objetom.nextLine(); // limpa o ENTER do buffer

            m = (n1 + n2) / 2;
            sm += m;

            System.out.println("Aluno(a): " + aluno);
            System.out.println("Média: " + m);

            if (m >= 6) {
                System.out.println("Aluno aprovado");
            } else {
                System.out.println("Aluno reprovado");
            }

            System.out.println("--------------------");
        }

        mt = sm / 3;
        System.out.println("Média da turma: " + mt);

        objetom.close();
    }
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner objetot = new Scanner(System.in);

        int n, t;

		System.out.println("Digite um numero");
        n = objetot.nextInt();

        for (int i = 1; i <= 10; i++) {

            t = n * i;
			System.out.println(n + " X " + i + " = " + t);

        }

        
    }
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner objetoi = new Scanner(System.in);

        int n;

		System.out.println("Digite um numero inteiro");
        n = objetoi.nextInt();

        for (int i = 1; i <= n; i++) {

            if(i % 2 == 1){

				System.out.println(i);

			}

        }

        
    }
}

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner objetof = new Scanner(System.in);

        int n, f;
        
        f = 1;

		System.out.println("Digite um numero inteiro");
        n = objetof.nextInt();

        for (int i = 1; i <= n; i++) {

           f *= i;

        }

        System.out.println("Fatorial de " + n + " = " + f);

    }
}

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner objeton = new Scanner(System.in);

        String n;
		int nv = 0;

        for (int i = 1; i <= 3; i++) {

           System.out.println("Digite o nome");
        	n = objeton.nextLine();

			if(n.trim().toLowerCase().charAt(0) == 'a' || 
				n.trim().toLowerCase().charAt(0) == 'e' || 
				n.trim().toLowerCase().charAt(0) == 'i'|| 
				n.trim().toLowerCase().charAt(0) == 'o' || 
				n.trim().toLowerCase().charAt(0) == 'u'){

					nv++;

				}

        }

        System.out.println("Nomes com Vogal " + nv);

    }
}