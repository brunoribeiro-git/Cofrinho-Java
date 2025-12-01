package cofrinho;

import java.util.ArrayList;
import java.util.List;

public class Cofrinho {
    // Atributo que armazena a coleção de Moedas 
	private List<Moeda> listaMoedas;
	
   
	public Cofrinho() {
		// Inicializa o ArrayList
		this.listaMoedas = new ArrayList<>();
	}

    // Método que adiciona uma moeda ao cofrinho 
	public void adicionar(Moeda moeda) {
		this.listaMoedas.add(moeda);
		System.out.print("Moeda adicionada: ");
        // chama o info() da moeda específica 
		moeda.info(); 
	}

    // Método que remove uma moeda 
	public void remover(Moeda moeda) {
		if(this.listaMoedas.remove(moeda)) {
			System.out.print("Moeda removida: ");
			moeda.info();
		} else {
			System.out.println("Moeda não encontrada no cofrinho para ser removida.");
		}
	}
    
    // Método que lista todas as moedas 
	public void listagemMoedas() {
		if (this.listaMoedas.isEmpty()) {
			System.out.println("O cofrinho está vazio.");
			return;
		}
		System.out.println("\n--- Moedas no Cofrinho ---");
        // A info() correta é chamada para cada objeto Moeda na lista
		for (Moeda moeda : this.listaMoedas) {
			moeda.info();
		}
		System.out.println("--------------------------");
	}

    // Método que calcula o valor total de todas as moedas convertidas para Real
	public double totalConvertido() {
		double total = 0;
		
        // O converter() correto é chamado para cada moeda
		for (Moeda moeda : this.listaMoedas) {
			total += moeda.converter(); 
		}
		return total; // Apenas retorna o valor total. A impressão será feita na classe Principal.
	}
    

    public List<Moeda> getListaMoedas() {
        return listaMoedas;
    }
    
}