public class CalculoJuros extends Calculos {
    private double capital;
    private double taxa;
    private int tempo;

    public CalculoJuros(double capital, double taxa, int tempo) {
        super("Cálculo de Juros");
        this.capital = capital;
        this.taxa = taxa;
        this.tempo = tempo;
    }

    @Override
    public double calcular() {
        return calcularJurosSimples();
    }

    public double calcularJurosSimples() {
        return capital * taxa * tempo;
    }

    public double calcularJurosCompostos() {
        return capital * Math.pow(1 + taxa, tempo) - capital;
    }
}
