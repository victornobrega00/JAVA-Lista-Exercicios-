package VictorNobrega;

public class Vnc14 {
	
	public static void NumerosPares() {
		
		for (int i = 0; i <= 50; i++) {
			if (i % 2 == 0) {
				System.out.println(i + " ");
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418   *");
		System.out.println("* Classe VNC14 -  Números pares de 0 a 50        *");
		System.out.println("**************************************************");
		
		System.out.println("Vou contar os números pares de 0 a 50:");
		
		NumerosPares();
	}

}
