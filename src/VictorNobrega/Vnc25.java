package VictorNobrega;

import java.util.Scanner;

public class Vnc25 {
	
public static void gerarTabuadaWhile(int numero) {
        
        System.out.println("\n--- Tabuada de " + numero + " ---");
        
        int i = 1; 
        
        while (i <= 10) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
            i++;
        }
    }

	public static void main(String[] args) {
		
		System.out.println("****************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418     *");
		System.out.println("* Classe VNC25 - Tabuada com while                *");
		System.out.println("****************************************************");
		
		try (Scanner sc = new Scanner(System.in)) {
            
            System.out.print("Digite o número para a tabuada: ");
            int numeroBase = sc.nextInt();
            
            gerarTabuadaWhile(numeroBase);
		}         
	}

}
