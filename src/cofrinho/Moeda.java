package cofrinho;

import java.util.Objects;

// Moeda é a classe mãe
public abstract class Moeda {
    
	// Atributo protegido só é acessado pela própria classe
	protected double valor;
	
	// construtor usado pelas classes filhas
	public Moeda (double valor) {
		this.valor = valor;
	}
	
	// método para acessar o valor
	public double getValor() {
		return valor;
	}
	
	//modificação do valor
	public void setValor(double valor) {
		this.valor = valor;
	}
	
	// método para converter usado pelas classes filhas 
	public abstract double converter();
	
    public abstract void info();
	

	@Override
	public int hashCode() {
	
		// Regra para identificar o objeto (baseada no valor)
		return Objects.hash(valor); 
	}
	
  
	@Override
	public boolean equals(Object obj) {
		
		// Verifica se os objetos são o mesmo
		if(this == obj)
			return true;
		// Verifica a igualdade comparando o valor dos objetos
		if (obj == null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		Moeda other = (Moeda) obj;
		
		return Double.doubleToLongBits(valor) == Double.doubleToLongBits(other.valor);
	}

}