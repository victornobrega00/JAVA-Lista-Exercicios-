package VictorNobrega;

import java.util.Scanner;

public class Vnc33 {
	
public static void MenuSystem(Scanner sc) {
        
        final int OPCAO_SAIR = 2; 
        int opcao = 0; 
        
        System.out.println("------------------------------------");
        System.out.println("          Sistema de Menu           ");
        System.out.println("------------------------------------");

        do {

            System.out.println("\n--- MENU ---");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção (1 ou 2): ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.println("Você escolheu a mensagem! Voltando ao menu...");
                        break;
                    case OPCAO_SAIR:
                        System.out.println("Opção 2 escolhida. Saindo do sistema. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, escolha 1 ou 2.");
                        break;
                }

        } while (opcao != OPCAO_SAIR); 
        
    }

	public static void main(String[] args) {
		
		System.out.println("**********************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418           *");
		System.out.println("* Classe VNC33 - Menu com opção de sair                  *");
		System.out.println("**********************************************************");

		try (Scanner sc = new Scanner(System.in)){
			MenuSystem(sc);
		}
		
	}

}
