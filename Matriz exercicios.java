import java.util.Scanner;
public class Main {
	
	public static void main(String[] args) {
		
		Scanner objetoN = new Scanner(System.in);
		
		//[][] - Matriz inteiros
		int[][] n = new int[3][3];
		
		//for - para
		//Percorre linha por linha
		//Preenchendo os valores da Matriz
		for(int i = 0; i < 3; i++) {
			
			//Percorre coluna por coluna
			for(int j = 0; j < 3; j++) {
				
				System.out.println("Digite um numero na linha: " + i + " - coluna: " + j + ": ");
				n[i][j] = objetoN.nextInt();
				
			}
		}
		
		int sD = 0;
		
		//Imprimindo os valores da Matriz
		for(int i = 0; i < 3; i++) {
					
			//Percorre coluna por coluna e imprime as colunas
			for(int j = 0; j < 3; j++) {
						
				System.out.print( n[i][j] + "  ");
				
				sD = n[0][0] + n[1][1] + n[2][2];
				
			}
			
			//Pulo uma linha
			System.out.println("");
					
				
		}
		
		System.out.println("\nImprimir numeros Diagonal");
		System.out.print(n[0][0] + "  ");
		System.out.print(n[1][1] + "  ");
		System.out.print(n[2][2] + "  ");
		System.out.print("\nSoma da Diagonal: " + sD);
		
	}

}

import java.util.Scanner;
public class Main {
	
	public static void main(String[] args) {
		
		Scanner objetoN = new Scanner(System.in);
		
		double[][] nA = new double[3][3];
	
		for(int i = 0; i < 3; i++) {
			
			for(int j = 0; j < 3; j++) {
				
                int nN = 0;
                nN = j + 1;
				System.out.print("Digite a nota: " + nN + ": " );
				nA[i][j] = objetoN.nextDouble();
				
			}
		}

		for(int i = 0; i < 3; i++) {
					
			//Percorre coluna por coluna e imprime as colunas
			for(int j = 0; j < 3; j++) {
						
				System.out.print( nA[i][j] + "    ");
				
			}
			
			System.out.println("");	
		}
		
		System.out.println("\nCalculando a media dos alunos\n\n");

        double Sn, mA;

        for(int i = 0; i < 3; i++) {
					
			Sn = 0;

			for(int j = 0; j < 3; j++) {
						
				Sn += nA[i][j];

			}
			
            int numAluno = 0;
            numAluno = i + 1;
			mA = Sn / 3;
            System.out.println("Media do Aluno " + numAluno + " = " + mA);	

            if(mA >= 6){    

                System.out.println("Aluno Aprovado(a)");	

            } else if(mA >= 2){    

                System.out.println("Aluno em Recuperação");	
                
            } else {

                System.out.println("Aluno Reprovado");	

            }

            System.out.println("");

		}	
	}
}

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		
		Scanner scannerPessoa = new Scanner(System.in);
		
		int nPE = 0;
		int qtdF = 0;
		
		System.out.println("Digite o numero de pessoas que serao entrevistadas");
		nPE = scannerPessoa.nextInt();
		
		//Matriz com apenas linhas
		String[][] nF = new String[nPE][];
		
		//for - para
		//nF.length - Tamanho da matriz
		for(int i = 0; i < nF.length; i++) {
			
			int nDP = 0;			
			nDP = i + 1;
			
			System.out.println("Digite a quantidade de filhos que a pessoa " + nDP + " tem");
			qtdF = scannerPessoa.nextInt();
			
			//Matriz adiciona na linha atual a quantidade de colunas
			nF[i] = new String[qtdF];
			
			//nF[linha].length - Contando quantas colunas tem na linha
			for(int j = 0; j < nF[i].length; j++) {
				
				int nDF = 0;			
				nDF = j + 1; 
				
				System.out.println("Digite o nome do filho " + nDF + " da pessoa " + nDP);
				nF[i][j] = scannerPessoa.next();
			}
			
		}
		
	
		//Imprimindo os itens da matriz
		for(int i = 0; i < nF.length; i++) {
			
			int nDP = 0;			
			nDP = i + 1;
			
			System.out.println("Pessoa " + nDP + " tem " + nF[i].length + " filhos");
			
			//nF[linha].length - Total de colunas
			for(int j = 0; j < nF[i].length; j++) {
				
				System.out.println(nF[i][j]);
				
			}
			
		}
	}

}
