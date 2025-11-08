package VictorNobrega;

import java.util.Scanner;

public class Vnc06 {
	
	public static void MultiplosDe3e5(int numero) {
		
		if ((numero % 3 == 0) && (numero % 5 == 0)){
			System.out.println(numero + " é Múltiplo de 3 e 5");
		} else if (numero % 3 == 0) {
			System.out.println(numero + " é Múltiplo de 3");
		} else if (numero % 5 == 0){
			System.out.println(numero + " é Múltiplo de 5");
		} else {
			System.out.println(numero + " nâo é Múltiplo de 3 ou 5");
		}
		
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC06 - Múltiplo de 3 e/ou 5          *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.print("Digite um número: ");
			int numero = sc.nextInt();
			MultiplosDe3e5(numero);
		}
		
	}

}
