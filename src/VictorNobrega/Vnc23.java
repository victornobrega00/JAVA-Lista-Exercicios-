package VictorNobrega;

import java.util.Scanner;

public class Vnc23 {
	
	public static void SenhaCorreta(Scanner sc) {
		
		String senhaCorreta = "RaimundoNeto4520";
	    
	    System.out.print("Por Favor, Digite a senha: ");
	    String senhaDigitada = sc.next(); 

	    while (!senhaDigitada.equals(senhaCorreta)) {
	        
	        System.out.println("Senha incorreta. Tente Novamente.");
	        System.out.print("Digite a senha novamente: ");
	        senhaDigitada = sc.next(); 
	    }
	    System.out.println("Acesso Liberado! Senha Correta");
	}

	public static void main(String[] args) {
		
		System.out.println("***************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418    *");
		System.out.println("* Classe VNC23 - Senha correta                    *");
		System.out.println("***************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
            SenhaCorreta(sc);
        }
	}

}
