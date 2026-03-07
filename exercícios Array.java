import java.util.Scanner;
import java.util.Arrays;
public class Main {

    public static void main(String[] args) {

        Scanner objetoi = new Scanner(System.in);
        int qtdN = 3;
        int[] ArrayN = new int[qtdN];

        for(int i = 0; i < qtdN; i++){

            System.out.println("Digite um numero inteiro");
            ArrayN[i] = objetoi.nextInt();

        }   

        System.out.println("Numeros na ordem digitada");
        for(int i : ArrayN){

            System.out.println(i);

        }

        Arrays.sort(ArrayN);
        System.out.println("Numeros na ordem decrecente");
        for(int i : ArrayN){

            System.out.println(i);

        }
    
    }
}
//media array
import java.util.Scanner;
import java.util.Arrays;
public class Main {

    public static void main(String[] args) {


        double[] n = new double[]{5, 12, 14, 20};

        double SomaArray = 0;

        for(int i = 0; i < n.length; i++){

            SomaArray = SomaArray + n[i];

        }   

        double media = SomaArray / n.length;

        System.out.println("Soma: " + SomaArray);
        System.out.println("Total itens: " + n.length);
        System.out.println("Media: " + media);
    
    }
}
//mostrar os numeros duplicados de uma array
import java.util.Scanner;
import java.util.Arrays;
public class Main {

    public static void main(String[] args) {


        int[] an = {5, 10, 10, 12, 21, 24, 21, 9, 31};

        for(int j = 0; j < an.length - 1; j++){

            for(int i = j + 1; i < an.length; i++){

                if((an[j] == an[i]) && (j != i)){

                    System.out.println("Itens duplicados: " + an[i]);

                }
            }
        }   
    }
}

import java.util.Scanner;
import java.util.Arrays;
import java.util.HashSet;
public class Main {

    public static void main(String[] args) {


        String[] a1 = {"A", "B", "C", "D", "E", "F"};
        String[] a2 = {"A", "G", "H", "I", "C"};

        System.out.println("Array 1: " + Arrays.toString(a1));
        System.out.println("Array 2: " + Arrays.toString(a2));

        //HashSet é uma coleção de item onde cada item é unico e é encontrado no nosso pacote
        HashSet<String> ir = new HashSet<String>();

        for(int j = 0; j <= a1.length - 1; j++){

            for(int i = 0; i <= a2.length - 1; i++){

                if(a1[j].equals(a2[i])){

                    ir.add(a1[j]);
                }
            }
        }   

        System.out.println("Itens: " + ir);

    }
}