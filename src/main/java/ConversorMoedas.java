public class ConversorMoedas extends Calculos {
    private double valorOriginal;
    private double cotacao;

    public ConversorMoedas(double valorOriginal, double cotacao) {
        super("Conversão de Moedas");
        this.valorOriginal = valorOriginal;
        this.cotacao = cotacao;
    }

    @Override
    public double calcular() {
        return valorOriginal * cotacao;
    }
}
