package VictorNobrega;

import java.util.Scanner;

public class Vnc02 {

	public static void parOuImpar(int numero) {

		if (numero % 2 == 0) {
			System.out.println("O número é par: " + numero);
		} else {
			System.out.println("O número é ímpar: " + numero);
		}
	}

	public static void main(String[] args) {

		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC02 - Par ou Ímpar                  *");
		System.out.println("************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			System.out.print("Digite um número e direi se é ímpar ou par: ");
			int numero = sc.nextInt();
			
			parOuImpar(numero);
		}
	}
}