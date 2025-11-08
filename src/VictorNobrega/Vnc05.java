package VictorNobrega;

import java.util.Scanner;

public class Vnc05 {
	
	public double CalcularMedia(double n1, double n2, double n3, double n4) {
		
		return (n1 + n2 + n3 + n4) / 4.0;
	}
	
	public static void Resultado(double media) {
		
		if (media >= 6) {
			System.out.println("Você está APROVADO! " + media);
		} else {
			System.out.println("Você está REPROVADO! " + media);
		}
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC05 - Notas e Aprovação             *");
		System.out.println("************************************************");

		Vnc05 programa = new Vnc05();
		
		try (Scanner sc = new Scanner(System.in)){
			System.out.println("Digite as suas 4 notas: ");
			double n1 = sc.nextDouble();
			double n2 = sc.nextDouble();
			double n3 = sc.nextDouble();
			double n4 = sc.nextDouble();
			
			Double MediaFinal = programa.CalcularMedia(n1, n2, n3, n4);	
			Resultado(MediaFinal);
			
		}
	}

}
