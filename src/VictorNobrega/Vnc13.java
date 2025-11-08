package VictorNobrega;

public class Vnc13 {

	public static void SomaNumerosNaturais() {

		int somaTotal = 0;

		for (int i = 1; i <= 100; i++) {

			somaTotal = somaTotal + i;

			System.out.println("Soma até " + i + " é: " + somaTotal);
		}

		System.out.println("RESULTADO FINAL: " + somaTotal);
	}

	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC13 - Soma dos 100 primeiros números naturais *");
		System.out.println("**********************************************************");

		System.out.println("Ireia fazer a soma dos 100 primeiros números naturais");

		SomaNumerosNaturais();
	}

}
