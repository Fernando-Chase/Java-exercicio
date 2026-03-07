import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		
		Conta operacao = new Conta();
		
		operacao.nome = "Fernando";
		operacao.saldo = 1000.0;		
		
		System.out.println("Cliente " + operacao.nome);
		System.out.println("Saldo Atual " + operacao.saldo);
		System.out.println("\n--------------------------------");

        operacao.depositar(2000);	
		
		System.out.println("Cliente " + operacao.nome);
		System.out.println("Saldo Atual " + operacao.saldo);
		System.out.println("\n--------------------------------");

        operacao.sacar(1000);		
		
		System.out.println("Cliente " + operacao.nome);
		System.out.println("Saldo Atual " + operacao.saldo);
		System.out.println("\n--------------------------------");

	}

}

public class Conta {
	
	//Atributos
	public String nome;
	public double saldo;
	
	void sacar(double valor) {
		
		//Apontar para o atributo da classe
		this.saldo -= valor ;
		
	}
	
	void depositar (double valor) {
		
		this.saldo = saldo + valor;
		
	}

}