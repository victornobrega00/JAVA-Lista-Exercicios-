package VictorNobrega;

import java.util.Scanner;

public class Vnc04 {

	public static void AnalisarVoto(int idade) {

		if (idade >= 18) {
			System.out.println("Você pode Votar ");
		} else {
			System.out.println("Você ainda não pode votar");
		}
	}

	public static void main(String[] args) {

		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC04 - Pode votar?                   *");
		System.out.println("************************************************");

		try (Scanner sc = new Scanner(System.in)) {
			
			System.out.print("Digite a sua idade: ");
			int idade = sc.nextInt();
			
			AnalisarVoto(idade);
		}
	}

}
