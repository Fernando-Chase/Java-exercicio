public class Main {

	public static void main(String[] args) {
		//Instancionando - usando todas as propriedades e tudp que tem na classe
		Pao pao1 = new Pao("Francês", 20, "Pequeno");
		Pao pao2 = new Pao("Pão de centeio", 50, "Médioo");
		Pao pao3 = new Pao("Pão Australiano", 35, "Grande");
		
		Pao.quantidadePao = 67;
		System.out.println("------------------- \n");
		pao1.imprimir();
		pao2.imprimir();
		pao3.imprimir();
	}
}

public class Pao {
	
	//public - Modificador de acesso
	public String nomePao;
	static int quantidadePao = 5;
	public String tipoPao;
	
	public Pao(String nPao, int qtdPao, String tPao) {
		
		//this - referencia / aponta para o atributo na classe
		this.nomePao = nPao;
		this.quantidadePao = qtdPao;
		this.tipoPao = tPao;
		
		System.out.println("Nome: " + nPao);
		System.out.println("Quantidade: " + qtdPao);
		System.out.println("Tipo: " + tPao);
		System.out.println("------------------- \n");
		
	}
	
	public void imprimir() {
		
		System.out.println("Nome: " + this.nomePao);
		System.out.println("Quantidade: " + this.quantidadePao);
		System.out.println("Tipo: " + this.tipoPao);
		System.out.println("------------------- \n");
		
	}

}