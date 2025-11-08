package VictorNobrega;

import java.util.Scanner;

public class Vnc35 {
	public static int solicitarPositivo(Scanner sc) {
        
		int numero = 0; 
	    boolean lidoComSucesso;
	    
	    System.out.println("------------------------------------");
	    System.out.println("    Validação de Número Positivo    ");
	    System.out.println("------------------------------------");

	    do {
	        System.out.print("Digite um número POSITIVO (maior que zero): ");
	        lidoComSucesso = true; 

	        if (sc.hasNextInt()) {
	            numero = sc.nextInt();
	            
	            if (numero <= 0) {
	                System.out.println("Erro: O número deve ser maior que zero");
	            }
	            
	        } else {
	    
	            System.out.println("Erro: Por favor, digite um número inteiro");
	            sc.next(); 
	            numero = 0; 
	            lidoComSucesso = false;
	        }
	    } while (numero <= 0); 

	    return numero;
	}
	public static void main(String[] args) {

		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC35 - Número positivo obrigatório             *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)) {

			int numeroPositivo = solicitarPositivo(sc);

			System.out.println("\n--- VALIDAÇÃO CONCLUÍDA ---");
			System.out.println("O número POSITIVO digitado foi: " + numeroPositivo);
		}
	}

}
