package VictorNobrega;

import java.util.Scanner;

public class Vnc37 {
	
	public static int somarAteMultiploDeDez(Scanner sc) {
        
	    int somaTotal = 0;
	    int numero; 
	    
	    System.out.println("------------------------------------");
	    System.out.println(" Soma de Números (Parada no Múltiplo de 10) ");
	    System.out.println("------------------------------------");

	    do {
	        System.out.print("Digite um número (Múltiplos de 10 encerram o programa): ");

	        if (sc.hasNextInt()) {
	            numero = sc.nextInt();
	      
	            somaTotal += numero; 
	            
	        } else {
	            System.out.println("Erro: Entrada inválida. Digite apenas números inteiros.");
	            sc.next(); 
	            numero = 1; 
	        }
	    } while (numero % 10 != 0); 
	    
	    return somaTotal;
	}

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC37 - Contagem regressiva de 10 até 1         *");
		System.out.println("**********************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
            
            int resultado = somarAteMultiploDeDez(sc);
            
            System.out.println("\n------------------------------------");
            System.out.println("Múltiplo de 10 digitado. Loop encerrado.");
            System.out.println("SOMA TOTAL DOS NÚMEROS: " + resultado);
            System.out.println("------------------------------------");
		}
	}

}
