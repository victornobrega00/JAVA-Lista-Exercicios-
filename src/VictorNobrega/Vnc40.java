package VictorNobrega;

import java.util.Scanner;

public class Vnc40 {

	public static int lerMaiorAteNegativo(Scanner sc) {

		int maiorNumero = 0;
		int numeroLido;

		System.out.println("------------------------------------------------");
		System.out.println(" Maior Número Positivo (Parada no Negativo) ");
		System.out.println("------------------------------------------------");

		do {
			System.out.print("Digite um número (Negativo encerra): ");

			if (sc.hasNextInt()) {
				numeroLido = sc.nextInt();
				if (numeroLido > maiorNumero) {
					maiorNumero = numeroLido;
				}

			} else {
				System.out.println("Erro: Entrada inválida. Digite apenas números inteiros.");
				sc.next();
				numeroLido = 0;
			}
		} while (numeroLido >= 0);

		return maiorNumero;
	}

	public static void main(String[] args) {

		System.out.println("***********************************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418                        *");
		System.out.println("* Classe VNC40 - Ler números e mostrar o maior (até digitar negativo) *");
		System.out.println("***********************************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			int maiorEncontrado = lerMaiorAteNegativo(sc);

			System.out.println("\n------------------------------------");

			if (maiorEncontrado > 0) {
				System.out.println("O maior número POSITIVO digitado foi: " + maiorEncontrado);
			} else {
				System.out.println("Nenhum número positivo foi digitado antes do encerramento.");
			}
		}
	}
}
