package VictorNobrega;

import java.util.Scanner;

public class Vnc12 {
	
	public static void Tabuada(int numero) {
		
		for (int i = 0; i <= 10; i++) {
			int resultado = numero * i;
			
			System.out.println(numero + " x " + i + " = " + resultado);
		}
	}

	public static void main(String[] args) {
	
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC12 - Tabuada de um número          *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.print("Digite um número que eu farei a tabuada: ");
			int numero = sc.nextInt();
			
			Tabuada(numero);
		}
	}

}
