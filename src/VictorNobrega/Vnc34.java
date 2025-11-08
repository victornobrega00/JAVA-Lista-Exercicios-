package VictorNobrega;

import java.util.Scanner;

public class Vnc34 {
	
public static void ConferirSenha(Scanner sc) {
        
        final String SENHA_CORRETA = "1111";
        String senhaDigitada;
        
        System.out.println("-------------------------------------");
        System.out.println("   Sistema de Verificação de Senha   ");
        System.out.println("-------------------------------------");
        
        do {
            
            System.out.print("Digite a senha (Dica: é " + SENHA_CORRETA + " para testes): ");
           
            if (sc.hasNext()) {
                senhaDigitada = sc.next();
            } else {

                senhaDigitada = ""; 
            }

            if (!senhaDigitada.equals(SENHA_CORRETA)) {
                 System.out.println("Senha incorreta. Tente novamente.\n");
            }
            
        } while (!senhaDigitada.equals(SENHA_CORRETA));
        System.out.println("\n***************************");
        System.out.println("   ACESSO LIBERADO! ");
        System.out.println("***************************");
    }

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC34 - Pedir senha até acertar                 *");
		System.out.println("**********************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			ConferirSenha(sc);
		}
		
	}

}
