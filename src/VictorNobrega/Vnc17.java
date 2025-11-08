package VictorNobrega;

public class Vnc17 {
	
	public static void QuadradoDosNumeros(int inicio, int fim){
		
		for(int i = inicio; i <= fim; i++) {
			int quadrado = i * i;
			
			System.out.println(i + "² = " + quadrado);
		}
	}

	public static void main(String[] args) {
		
		System.out.println("**************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418   *");
		System.out.println("* Classe VNC17 - Quadrado dos números de 1 a 10  *");
		System.out.println("**************************************************");
		
		System.out.println("=======TABELA=======");
		QuadradoDosNumeros(1, 10);
		System.out.println("====================");
	}

}
