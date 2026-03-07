public class Main {

    public static void main(String[] args) {
        
        int[][] n = new int [3][4];

         for( int j = 0; j < 3; j++ ) {
			
			//Percorre as colunas
			for(int i = 0; i < 4; i++ ) {
				
				//Estou colando o valor 5 em cada item da Matriz
				n[j][i] = 5;
				
			}
		} 
        for( int j = 0; j < 3; j++ ) {
					
			//Percorre as colunas
			for(int i = 0; i < 4; i++ ) {
						
				//Estou colando o valor 5 em cada item da Matriz
				System.out.print(n[j][i] + "  "); 
						
			}

			System.out.println("");			
		}
    }
}

public class Main {

    public static void main(String[] args) {
        
        int linhas = 3;
		int colunas = 4;

        String[][] matrizLetras = new String[linhas][colunas];
		String[] array_1 = {"A", "B", "C", "D"};
		String[] array_2 = {"E", "F", "G", "H"};
		String[] array_3 = {"I", "J", "K", "L"};

        matrizLetras[0] = array_1;
		matrizLetras[1] = array_2;
		matrizLetras[2] = array_3;
		
		System.out.println("");
		
		//Imprimindo a matriz
		//for - para
		//Percorre as linhas
		for( int i = 0; i < linhas; i++ ) {
							
			//Percorre as colunas
			for(int j = 0; j < colunas; j++ ) {
								
				//Estou colando o valor 5 em cada item da Matriz
				System.out.print(matrizLetras[i][j] + "  "); 
								
			}
					
			System.out.println("");
							
		}
    }
}