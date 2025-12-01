package cofrinho;

public class Real extends Moeda {


	public Real(double valor) {
		super(valor); 
	}

   // Implementação do método abstrato info() da classe Moeda.
    @Override 
    public void info() {
        System.out.printf("Real (BRL): R$%.2f%n", this.valor);
    }
    
	@Override // Indica que estamos implementando o método da classe mãe.
   
	public double converter() {
        // Conversão de Real para Real é o próprio valor.
		return getValor(); 
	}
	
	@Override 
 
	public String toString() {
		return String.format("Real (BRL) - Valor: %.2f", this.valor);
	}
    

}