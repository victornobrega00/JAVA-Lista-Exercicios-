package VictorNobrega;

import java.util.Scanner;

public class Vnc08 {
	
	public static void VerificarLogin(String name, String UsuarioName, String senha, String UsuarioSenha) {
		
		if((name.equalsIgnoreCase(UsuarioName)) && (senha.equalsIgnoreCase(UsuarioSenha)))  {
			System.out.println("ACESSADO!");
		} else {
			System.out.println("ACESSO NEGADO!");
		}
	}

	public static void main(String[] args) {
		
		System.out.println("************************************************");
		System.out.println("* Aluno: Víctor Nóbrega Carvalho - RA: 0024418 *");
		System.out.println("* Classe VNC08 - Login simples                 *");
		System.out.println("************************************************");
		
		try (Scanner sc = new Scanner(System.in)){
			
			System.out.println("===============CADASTRO==============");
			System.out.print("Digie o nome de Usuário: ");
			String UsuarioName = sc.next();
			System.out.print("Digite a senha: ");
			String UsuarioSenha = sc.next();
			System.out.println("Cadstro feito!");
			
			System.out.println("========Login========");
			System.out.print("Digite o nome de Usuário:");
			String name = sc.next();
			System.out.print("Digite a senha de Usuário: ");
			String senha = sc.next();
			
			VerificarLogin(UsuarioName, name, UsuarioSenha, senha);
		}
	}

}
