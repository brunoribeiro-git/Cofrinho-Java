package cofrinho;

public class Euro extends Moeda {
    
    // definir a taxa de conversão como uma constante
    private static final double TAXA_EURO_REAL = 6.30; 

   
	public Euro(double valor) {
		super(valor); 
	}

    // Implementação do método abstrato info()
    @Override
    public void info() {
        System.out.printf("Euro (EUR): €%.2f%n", this.valor);
    }
    
	@Override // Indica que estamos implementando o método da classe mãe.
 
	public double converter() {
        // conversão do Euro para Real.
		return getValor() * TAXA_EURO_REAL; 
	}

   
	@Override
	public String toString() {
		return String.format("Euro (EUR) - Valor: %.2f | Conversão: %.2f", 
                             this.valor, TAXA_EURO_REAL);
	}
    
}