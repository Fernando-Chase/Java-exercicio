public class Main {

	public static void main(String[] args) {
		//Instancionando - usando todas as propriedades e tudp que tem na classe
		ItensLoja produto1 = new ItensLoja("Celular", 50, "Motorola");
		
		produto1.nomeProduto = "Sapato";
		produto1.quantidadeProduto = 30;		
		
		//podemos altarar os atribudos fora da classe pois estão como publico
		System.out.println(produto1.nomeProduto);
		System.out.println(produto1.quantidadeProduto);

		produto1.setFabricanteProduto("loja");
		System.out.println(produto1.getFabricanteProduto());

	}

}

	public class ItensLoja {
	
	//public - Modificador de acesso
	//private - So pode ser acessado dentro da propria classe ou atravas do Get e Set
	//Quando defino como publico posso acessar de qualquer lugar
	public String nomeProduto;
	public int quantidadeProduto = 0;
	private String fabricanteProduto;
	
	//Get - Obtem os valores das variaveis / atributos de uma classe
	public String getNomeProduto() {
		
		//return - Retorna o valor do atributo nomeProduto 
		return nomeProduto;
		//return this.nomeProduto;
	}

	//Set - Atribuir / Mudar valores de uma vari�vel de uma classe
	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
	}

	public int getQuantidadeProduto() {
		return quantidadeProduto;
	}

	public void setQuantidadeProduto(int quantidadeProduto) {
		this.quantidadeProduto = quantidadeProduto;
	}

	public String getFabricanteProduto() {
		return fabricanteProduto;
	}

	public void setFabricanteProduto(String fabricanteProduto) {
		
		//if - se
		if(fabricanteProduto.equals("Apple")) {
			System.out.println("Nao trabalhamos com os produtos desse fabricante");
		}else {
			this.fabricanteProduto = fabricanteProduto;
		}
		
		
	}

	public ItensLoja(String nProduto, int qtdProdutos, String fProduto) {
		
		System.out.println("Nome: " + nProduto);
		System.out.println("Quantidade: " + qtdProdutos);
		System.out.println("Fabricante: " + fProduto);
		System.out.println("------------------\n");
		
	}

}
