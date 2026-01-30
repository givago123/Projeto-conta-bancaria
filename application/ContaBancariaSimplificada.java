package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Movimentacao;

public class ContaBancariaSimplificada {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Movimentacao saldo;
		
		System.out.print("Digite o Numero da Conta: ");
		int numeroConta = sc.nextInt();
		System.out.print("Digite o Nome do Titular: ");
		sc.nextLine();
		String nomeDoCorrentista = sc.nextLine();
		System.out.print("Terá deposito inicial (s/n)? ");
		char resposta = sc.next().charAt(0);
		
		if (resposta == 's') {
			
			System.out.print("Deposito inicial: ");
			double depositoInicial = sc.nextDouble();
			
			saldo = new Movimentacao(nomeDoCorrentista, numeroConta, depositoInicial);
			
			
		}
		else {	
			saldo = new Movimentacao(nomeDoCorrentista, numeroConta);
			
		}
		
		System.out.println();
		System.out.println("Conta Bancaria: ");
		System.out.println(saldo);
		
		System.out.println();
		System.out.println("Conta Bancaria: ");
		System.out.print("Entre com valor do Deposito: ");
		double deposito = sc.nextDouble();
		saldo.deposito(deposito);
		System.out.println("Dados da conta atualizado: ");
		System.out.println(saldo);
		System.out.println();
		
		System.out.println("Conta Bancaria: ");
		System.out.print("Entre com o valor da Retirada: ");
		double retirada = sc.nextDouble();
		saldo.retirada(retirada);
		System.out.println("Dados da conta atualizado: ");
		System.out.println(saldo);

		sc.close();
	}

}
