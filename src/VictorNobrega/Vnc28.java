package VictorNobrega;

public class Vnc28 {
	
	public static void SomaNumerosPares() {
		
		int contador = 0;
		int soma = 0;
		
		while(contador <= 100) {
			contador++;
			if (contador % 2 == 0) {
				soma += contador;
			}
		}
		System.out.println("Soma dos pares entre 1 e 100: " + soma);
	}

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC28 -  Soma dos pares entre 1 e 100           *");
		System.out.println("**********************************************************");	

		SomaNumerosPares();
	}

}
