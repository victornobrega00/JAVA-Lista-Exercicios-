package VictorNobrega;

import java.util.Scanner;

public class Vnc01 {
	
	public static void PositivoNegativo (int numero) {
	
		if (numero >= 0) {
			System.out.println("O seu número é Positivo: " + numero);
		} else {
			System.out.println("O seu número é Negativo: " + numero);
		}
	}
	
	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC01 - Número positivo ou negativo   *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
        
			System.out.print("Digite um número e direi se é positivo ou negativo: ");	
			int numero = sc.nextInt();
			
			PositivoNegativo(numero);
		}
	}
}
