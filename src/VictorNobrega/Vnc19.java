package VictorNobrega;

import java.util.Scanner;

public class Vnc19 {

	public static void VerificarNumeroPrimo(int numero) {

		boolean ehPrimo = true;

		if (numero <= 1) {
			ehPrimo = false;

		} else {
			for (int i = 2; i < numero; i++) {
				if (numero % i == 0) {
					ehPrimo = false;
					break;
				}
			}
			if (ehPrimo) {
				System.out.println("O número " + numero + " é PRIMO.");
			} else {
				System.out.println("O número " + numero + " NÃO é primo.");
			}
		}
	}

	public static void main(String[] args) {

		System.out.println("**************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418   *");
		System.out.println("* Classe VNC19 - Verificar se um número é primo  *");
		System.out.println("**************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			System.out.print("Digite um número inteiro e falarei se é primo: ");
			int numero = sc.nextInt();

			VerificarNumeroPrimo(numero);

		}
	}
}
