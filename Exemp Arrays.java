public class Main {

    public static void main(String[] args) {

        int [] n = new int [5];

        n[0] = 19;
        n[1] = 25;
        n[2] = 39;
        n[3] = 43;
        n[4] = 90;


        System.out.println("Exemplo com variaveis");
        System.out.println("Numero 0 " + n[0]);
        System.out.println("Numero 1 " + n[1]);
        System.out.println("Numero 2 " + n[2]);
        System.out.println("Numero 3 " + n[3]);
        System.out.println("Numero 4 " + n[4]);

        String[] l = {"A", "B", "C", "D", "E"};

        System.out.println("Exemplo com Letras");
        System.out.println("Letra 0 " + l[0]);
        System.out.println("Letra 1 " + l[1]);
        System.out.println("Letra 2 " + l[2]);
        System.out.println("Letra 3 " + l[3]);
        System.out.println("Letra 4 " + l[4]);

    }
}

public class Main {

    public static void main(String[] args) {

        String[] a = {"Aves", "Macacos", "Cachorro", "Felinos", "Elefantes"};

        for(int i = 0; i <= 4; i++){

            System.out.println("Animal posição: " + i + " : " + a[i]);

        }
    

    }
}

public class Main {

    public static void main(String[] args) {
        //final é uma constante costante/fixo que pode ser usado em muitas partes
        final int t = 3;
        int[] p = new int [t];

        p[0] = 18;
        p[1] = 45;
        p[2] = 90;

        System.out.println("Imprimindo preços: ");
        //length - Atributo do Array que retorno a tamanho do array
        for(int i = 0; i <= p.length; i++){

            System.out.println("Preços: " + i + " : " + p[i]);

        }

        String[] l = {"A", "B", "C", "D", "E", "F", "G", "H"};

        System.out.println("For Array Letras");

        for(String i:l){

            System.out.println(i);

        }  
    
    }
}

public class Main {

    public static void main(String[] args) {
        
        int[] n = {18, 22, 37, 44, 51, 67, 78, 86, 91, 150};

        System.out.println("For Array com numeroa");

        for(int i : n){

            System.out.println(i);

        }  

    }
}
//muda todos os itens da variavel n para 5
import java.util.Arrays;
public class Main {

    public static void main(String[] args) {
        int[] n = {18, 22, 37, 44, 51, 67, 78, 86, 91, 150};

        System.out.println("For Array com numeroa");
        //fill muda arrys com valores já determinados
        Arrays.fill (n, 5);
        for(int i : n){

            System.out.println(i);

        }   
    
    }
}