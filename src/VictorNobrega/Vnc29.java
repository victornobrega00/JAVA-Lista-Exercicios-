package VictorNobrega;

import java.util.Scanner;

public class Vnc29 {

	public static int contarDigitos(int numero) {

		if (numero == 0) {
			return 1;
		}

		if (numero < 0) {
			numero = -numero;
		}

		int contagem = 0;
		while (numero > 0) {
			numero = numero / 10;
			contagem++;
		}

		return contagem;
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC29 - Contar dígitos de um número             *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			System.out.print("Digite um número inteiro: ");
				int numeroLido = sc.nextInt();

				int totalDigitos = contarDigitos(numeroLido);

				System.out.println("O número " + numeroLido + " tem " + totalDigitos + " dígitos.");
		}
	}

}
