package VictorNobrega;

import java.util.Scanner;

public class Vnc09 {
	
	public static void OrdemCrescente(double a, double b, double c) {
		
		double temp; 

		if (a > b) {
			temp = a; 
			a = b;    
			b = temp; 
		}
		if (a > c) {
			temp = a;
			a = c;
			c = temp;
		}
		if (b > c) {
			temp = b;
			b = c;
			c = temp;
		}
		System.out.println("A ordem Crescente é: ");
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC09 - Ordem crescente (três números)*");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			System.out.println("Digite 3 números e direi a sua ordem crescente: ");
			double n1 = sc.nextDouble();
			double n2 = sc.nextDouble();
			double n3 = sc.nextDouble();
			
			OrdemCrescente(n1, n2, n3);
		}
		
	}

}
