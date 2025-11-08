package VictorNobrega;

import java.util.Scanner;

public class Vnc38 {
	
	public static void confirmarSaida(Scanner sc) {
        
	    char resposta; 
	    
	    System.out.println("------------------------------------");
	    System.out.println("     Confirmação de Saída   ");
	    System.out.println("------------------------------------");

	    do {
	        
	        System.out.println("\n--- Ações do Programa ---");
	        System.out.println("Programa em execução...");
	  
	        System.out.print("Deseja sair do sistema? Digite 's' para confirmar: ");
	    
	        String linha = sc.next();
	      
	        if (linha.length() > 0) {

	            resposta = linha.charAt(0);
	        } else {
	          
	            resposta = ' '; 
	        }
	  
	        if (Character.toLowerCase(resposta) != 's') {
	             System.out.println("Ação cancelada. O programa continua...");
	        }
	
	    } while (Character.toLowerCase(resposta) != 's'); 
	    
	    System.out.println("\n***************************");
	    System.out.println("   Saída confirmada. Fim do programa.   ");
	    System.out.println("***************************");
	}

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC38 - Confirmar saída com 's'                 *");
		System.out.println("**********************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
            
            confirmarSaida(sc);
            
        }
	}

}
