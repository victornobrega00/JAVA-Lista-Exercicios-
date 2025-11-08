package VictorNobrega;

import java.util.Scanner;

public class Vnc15 {
	
	public static void Fatorial(int a){
		
		long resultadoFatorial = 1;
		
		for (int i = 1; i <= a; i++) {
			resultadoFatorial = resultadoFatorial * i;
		}
		
		System.out.println("O fatorial de " + a + " (" + a + "!) é: " + resultadoFatorial);
	}

	public static void main(String[] args) {
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418   *");
		System.out.println("* Classe VNC15 -  Fatorial de um número          *");
		System.out.println("**************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.print("Digite um número que irei fatoriar: ");
			int numero = sc.nextInt();
			
			Fatorial(numero);
		}
	}

}
