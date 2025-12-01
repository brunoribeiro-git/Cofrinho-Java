package cofrinho;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
	

	private static Scanner teclado = new Scanner(System.in);
	private static Cofrinho cofre = new Cofrinho();

	public static void main(String[] args) {
		
		int opcao = -1;
		
		System.out.println("--- BEM-VINDO AO COFRINHO DE MOEDAS ---");
		
		do {
			exibirMenu(); // Chama o menu auxiliar
			
			try {
				// Leitura da opção
				opcao = teclado.nextInt();
				teclado.nextLine(); 

				switch(opcao) {
				
				case 1:
					adicionarMoeda(); // Método para adicionar moeda
					break;
					
				case 2:
					removerMoeda(); // Método para remover moedas
					break;
					
				case 3:
					System.out.println("Opção 3 selecionada: Listar moedas");
					cofre.listagemMoedas();
					break;
					
				case 4:
					System.out.println("Opção 4 selecionada: Total em Reais");
                    // Recebe o valor de retorno do Cofrinho e imprime.
					double total = cofre.totalConvertido(); 
					System.out.printf("Total em Real: R$%.2f%n", total);
					break;
					
				case 0:
					System.out.println("Encerrando...");
					break;
					
				default:
					System.out.println("Opção Inválida");
				}
				
			} catch (InputMismatchException e) {
				System.out.println("ERRO: Por favor, digite um número válido para a opção.");
				teclado.nextLine();
				opcao = -1; // Garante que o loop continue
			}
			
		} while (opcao != 0);
		
		teclado.close();
	}
	
	// Menu Cofrinho
	private static void exibirMenu() {
		System.out.println("\n------------------------");
		System.out.println("Menu do Cofrinho");
		System.out.println("------------------------");
		System.out.println("1 - Adicionar Moedas");
		System.out.println("2 - Remover Moedas");
		System.out.println("3 - Listar Moedas");
		System.out.println("4 - Total em Reais");
		System.out.println("0 - Sair");
		System.out.println("------------------------");
		System.out.print("Digite a opção desejada: ");
	}

    // Para adicionar moedas
	private static void adicionarMoeda() {
		int tipo = 0;
		double valor = 0;
		Moeda novaMoeda = null; // A variável é do tipo Moeda

		try {
			// Loop para garantir que o usuário digite um tipo válido
			while (tipo < 1 || tipo > 3) { 
				System.out.println("Qual moeda deseja adicionar?");
				System.out.println("1 - Real | 2 - Dólar | 3 - Euro");
				System.out.print("Tipo: ");
				tipo = teclado.nextInt();
			}
			
			System.out.print("Digite o valor a ser adicionado: ");
            // Para ler valores decimais
			valor = teclado.nextDouble();
			teclado.nextLine(); 

			switch (tipo) {
				case 1:
                    // Construtor da moeda Real
					novaMoeda = new Real(valor); 
					break;
				case 2:
                    // Construtor da moeda Dolar
					novaMoeda = new Dolar(valor);
					break;
				case 3:
                    // Construtor da moeda Euro
					novaMoeda = new Euro(valor);
					break;
			}
            
            // Adiciona a moeda ao cofrinho
			if (novaMoeda != null) {
				cofre.adicionar(novaMoeda);
			}
		} catch (InputMismatchException e) {
			System.out.println("ERRO: Valor ou tipo inválido. Tente novamente.");
			teclado.nextLine();
		}
	}
    
    // para remover moedas 
	private static void removerMoeda() {
		int tipo = 0;
		double valor = 0;
		Moeda moedaRemover = null;

		try {
			// Listagem para o usuário ver o que remover
			cofre.listagemMoedas();
			
			if (cofre.getListaMoedas().isEmpty()) {
				return;
			}
			
			// Loop para garantir que o usuário digite um tipo válido
			while (tipo < 1 || tipo > 3) { 
				System.out.println("Qual tipo de moeda deseja remover?");
				System.out.println("1 - Real | 2 - Dólar | 3 - Euro");
				System.out.print("Tipo: ");
				tipo = teclado.nextInt();
			}
			
			System.out.print("Digite o valor da moeda a ser removida: ");
			valor = teclado.nextDouble();
			teclado.nextLine(); 
			switch (tipo) {
				case 1:
					moedaRemover = new Real(valor); 
					break;
				case 2:
					moedaRemover = new Dolar(valor);
					break;
				case 3:
					moedaRemover = new Euro(valor);
					break;
			}
			
            // Se a moeda foi criada, tenta remover do cofrinho
			if (moedaRemover != null) {
				cofre.remover(moedaRemover);
			}
			
		} catch (InputMismatchException e) {
			System.out.println("ERRO: Valor ou tipo inválido. Tente novamente.");
			teclado.nextLine(); 
		}
	}
}