package VictorNobrega;

import java.util.Scanner;

public class Vnc27 {

	public static int contarImpares(Scanner sc) {

		int limite = 10;
		int contador = 1;
		int impares = 0;

		System.out.println("=====Contador de Números Ímpares=====");

		while (contador <= limite) {

			System.out.print("Digite o " + contador + "º número: ");
			int numero = sc.nextInt();

			if (numero % 2 != 0) {
				impares++;
			}
			contador++;
		}
		return impares;
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC27 - Quantidade de números ímpares digitados *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			int totalImpares = contarImpares(sc);

			System.out.println("\n====RESULTADO====");
			System.out.println("Dez números digitados. Total de Ímpares: " + totalImpares);
		}
	}
}
