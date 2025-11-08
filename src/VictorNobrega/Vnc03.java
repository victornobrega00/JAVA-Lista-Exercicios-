package VictorNobrega;

import java.util.Scanner;

public class Vnc03 {
	
	public static void MaiorQue(int n1, int n2) {
		
		if (n1 > n2) {
			System.out.println(n1 + " é maior que " + n2);
		} else if (n2 > n1) {
			System.out.println(n2 + " é maior que " + n1);
		} else {
			System.out.println("São números iguais ");
		}
			
		
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC03 - Maior de dois números         *");
		System.out.println("************************************************");

		try (Scanner sc = new Scanner(System.in)){
			
			System.out.println("Digite um número: ");
			int n1 = sc.nextInt();
			System.out.println("Digite outro número: ");
			int n2 = sc.nextInt();
		
			MaiorQue(n1, n2);
		}
	}

}
