package VictorNobrega;

import java.util.Scanner;

public class Vnc10 {
	
	public static void VerificarAnoBissexto(int ano) {
		
		if (((ano % 4 == 0) && (ano % 100 != 0)) || (ano % 400 == 0)) {
			System.out.println("O ano " + ano + " É um ano Bissexto ");
		} else {
			System.out.println("O ano " + ano + " Não é um ano Bissexto");
		}
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC10 - Ano Bissexto                  *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.print("Digite um ano e direi se é bissexto ou não: ");
			int ano = sc.nextInt();
			
			VerificarAnoBissexto(ano);
		}

	}

}
