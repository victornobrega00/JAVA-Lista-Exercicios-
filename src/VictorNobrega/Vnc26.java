package VictorNobrega;

import java.util.Scanner;

public class Vnc26 {

	public static boolean PrimoWhile(int numero) {

		if (numero <= 1) {
			return false;
		}
		int i = 2;
		while (i < numero) {
			if (numero % i == 0) {
				return false;
			}
			i++;
		}
		return true;
	}

	public static void main(String[] args) {

		System.out.println("****************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418     *");
		System.out.println("* Classe VNC26 - Número primo com while            *");
		System.out.println("****************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			System.out.print("Digite um número inteiro positivo: ");
			int numeroTeste = sc.nextInt();
			boolean resultado = PrimoWhile(numeroTeste);

			if (resultado) {
				System.out.println("O número " + numeroTeste + " é PRIMO.");
			} else {
				System.out.println("O número " + numeroTeste + " NÃO é primo.");
			}
		}

	}
}
