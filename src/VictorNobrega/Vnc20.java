package VictorNobrega;

import java.util.Scanner;

public class Vnc20 {

	public static void NumeroFibonacci(int numero) {
		int a = 1;
		int b = 1;

		System.out.println("\nOs " + numero + " primeiros termos de Fibonacci são:");

		for (int i = 1; i <= numero; i++) {
			if (i == 1) {
				System.out.print(a);
			} else if (i == 2) {
				System.out.print(", " + b);
			} else {
				int proximo = a + b;
				System.out.print(", " + proximo);
				a = b;
				b = proximo;
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {

		System.out.println("**************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418   *");
		System.out.println("* Classe VNC20 - Números de Fibonacci (n termos) *");
		System.out.println("**************************************************");

		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Digite um número: ");
			int numero = sc.nextInt();
			NumeroFibonacci(numero);
		}
	}

}
