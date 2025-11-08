package VictorNobrega;

import java.util.Scanner;

public class Vnc22 {

	public static int SomaNumeros(Scanner sc) {

		int numero = 1;
		int somaTotal = 0;

		while (numero != 0) {
			System.out.println("Digite um número (Digite 0 para PARAR a soma):");
			numero = sc.nextInt();
		
			if (numero != 0) {
				somaTotal += numero;
			} 
			
		}
		return somaTotal;
	}

	public static void main(String[] args) {

		System.out.println("***************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418    *");
		System.out.println("* Classe VNC22 - Soma de números até digitar zero *");
		System.out.println("***************************************************");

		try (Scanner sc = new Scanner(System.in)){

			int resultado = SomaNumeros(sc);
			
			System.out.println("Soma Final: " + resultado);
		}
	}

}
