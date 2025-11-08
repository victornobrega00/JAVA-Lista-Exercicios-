package VictorNobrega;

import java.util.Scanner;

public class Vnc07 {
	
	public static void TrianguloValido(double ladoA, double ladoB, double ladoC) {
		
		if ((ladoA + ladoB > ladoC) && (ladoA + ladoC > ladoB) && (ladoB + ladoC > ladoA)){
			System.out.println("É um Triângulo Válido");
		} else {
			System.out.println("Nâo é um Triângulo Válido");
		}
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC07 - Triângulo válido              *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			System.out.println("Digite 3 Lados de um Triângulo: ");
			double ladoA = sc.nextDouble();
			double ladoB = sc.nextDouble();
			double ladoC = sc.nextDouble();
			
			TrianguloValido(ladoA, ladoB, ladoC);
		}
	}

}
