package VictorNobrega;

import java.util.Scanner;

public class Vnc30 {

	public static void exibirMenu(Scanner sc) {

		final int OPCAO_SAIR = 4;
		int opcao = 0;

		System.out.println("------------------------------------");
		System.out.println("               MENU                 ");
		System.out.println("------------------------------------");

		while (opcao != OPCAO_SAIR) {

			System.out.println("\n--- MENU ---");
			System.out.println("1. Cadastro de Cliente");
			System.out.println("2. Consulta de Produto");
			System.out.println("3. Configurações");
			System.out.println("4. Sair do Sistema");
			System.out.print("Escolha uma opção: ");

			opcao = sc.nextInt();

			switch (opcao) {
			case 1:
				System.out.println("\n-> Executando Cadastro de Cliente...");
				break;
			case 2:
				System.out.println("\n-> Executando Consulta de Produto...");
				break;
			case 3:
				System.out.println("\n-> Acessando Configurações...");
				break;
			case OPCAO_SAIR:
				System.out.println("\nSaindo do sistema. Até logo!");
				break;
			default:
				System.out.println("\nOpção inválida. Por favor, escolha um número de 1 a 4.");
				break;
			}

		}
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC30 - Menu até escolher sair                 *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			exibirMenu(sc);
		}
	}

}
