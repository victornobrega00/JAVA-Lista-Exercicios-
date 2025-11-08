package VictorNobrega;

import java.util.Scanner;

public class Vnc24 {
	
	public static void  VerificarNumeroPositivo(Scanner sc) {
		
		System.out.print("Digite um número até que seja positivo: ");
		int numero = sc.nextInt();
		
		while (numero < 0) {
			System.out.print("Digite novemnte um número: ");
			numero = sc.nextInt();
		}
		System.out.println("O " + numero + " é POSITIVO");
	}

	public static void main(String[] args) {

		System.out.println("****************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418     *");
		System.out.println("* Classe VNC24 - Verificar se um número é positivo *");
		System.out.println("****************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			VerificarNumeroPositivo(sc);
		}
		
	}

}
