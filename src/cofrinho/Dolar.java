package cofrinho;

public class Dolar extends Moeda {
    
    // definição da taxa de conversão como uma constante 
    private static final double TAXA_DOLAR_REAL = 5.40; 


	public Dolar(double valor) {
		super(valor); 
	}

    //  método info() da classe Moeda.
    @Override
    public void info() {
        System.out.printf("Dólar (USD): US$%.2f%n", this.valor);
    }
    
	@Override 

	public double converter() {
        // conversão do Dólar para Real.
		return getValor() * TAXA_DOLAR_REAL; 
	}

 
	@Override
	public String toString() {
		return String.format("Dólar (USD) - Valor: %.2f | Conversão: %.2f", 
                             this.valor, TAXA_DOLAR_REAL);
	}
    

}