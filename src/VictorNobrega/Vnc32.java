package VictorNobrega;

import java.util.Scanner;

public class Vnc32 {

	public static void Tabuada(int numero) {

		System.out.println("\n--- Tabuada de " + numero + " ---");

		int i = 1;
		do {

			int resultado = numero * i;
			System.out.println(numero + " x " + i + " = " + resultado);

			i++; 

		} while (i <= 10); 
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC32 - Tabuada de um número                    *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)){
			
			System.out.print("Digite um número da Tabuada: ");
			int numero = sc.nextInt();
			
			Tabuada(numero);
		}
	}

}
