//indicador de acesso - public static
//tido de retorno - void/nada
//nome - main
public static void main(String[] args) {
    //chama o metodo e executa a instrução que tem nele
    mensagem();
    instrucoes("Continue estudando e treinando");
    instrucoes("Assim você aprende tudo que quiser");
    // faz a passagem de 4 notas e calcula a media 
    // passamos o valores do tipo double
    media(10, 8.5, 9.5, 10);
    // Sobrecarga de metodos, podemos criar mais de um metodo com o mesmo nome
    // mas com tipos diferentes para serem aceitos
    // aqui passamos o valores do tipo double
    media(10, 8, 9, 10);

    int resultado = soma(20, 40);
    System.out.println("Resultado da soma: " + resultado);
    System.out.println("Resultado: " + somaNumero(5, 10, 20, 30, 25, 50, 75));
    
}

public static int somaNumero (int ... numeros){

    int resultado = 0;
    for(int i = 0; i < numeros.length; i++){

        resultado = resultado + numeros[i];
    }

    return resultado;
    
}

public static int soma(int v1, int v2){

    int resultado;
    resultado = v1 + v2;
    //retorno o resultado da operação
    return resultado;
    
}
// public - tem acesso ao metodo fora da classe
// se o motodo main for static os outros também devem ser
public static void media(double n1, double n2, double n3, double n4){

    double media;
    media = (n1 + n2 + n3 + n4) / 4;
    System.out.println("Média final com double: " + media);
}

public static void media(int n1, int n2, int n3, int n4){

    int media;
    media = (n1 + n2 + n3 + n4) / 4;
    System.out.println("Média final com int: " + media);
}

public static void mensagem(){

    System.out.println("Ainda estou apresendendo a fazer isso");
}
//criar um metodo com parametro de entreada
//String texto - recebe o texto que vêm do metodo main(ou outro nome do metodo principal)e exibe na tela com oSystem.out.println
public static void instrucoes (String texto){

    System.out.println(texto);
}