package VictorNobrega;

import java.util.Scanner;

public class Vnc39 {

	public static int validarNumeroEntreUmECinco(Scanner sc) {

		final int MIN = 1;
		final int MAX = 5;
		int numero;

		System.out.println("------------------------------------");
		System.out.println("  Validação de Número (1 a 5)  ");
		System.out.println("------------------------------------");

		do {
			System.out.print("Digite um número entre " + MIN + " e " + MAX + ": ");

			if (sc.hasNextInt()) {
				numero = sc.nextInt();
				if (numero < MIN || numero > MAX) {
					System.out.println("Erro: Número fora do intervalo. Tente novamente.");
				}

			} else {

				System.out.println("Erro: Entrada inválida. Digite um número inteiro.");
				sc.next();
				numero = MIN - 1;
			}
		} while (numero < MIN || numero > MAX);

		return numero;
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC39 - Validar número entre 1 e 5              *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			int numeroValidado = validarNumeroEntreUmECinco(sc);

			System.out.println("\n--- VALIDAÇÃO CONCLUÍDA ---");
			System.out.println("O número digitado, " + numeroValidado + ", está no intervalo de 1 a 5.");
		}
	}

}
