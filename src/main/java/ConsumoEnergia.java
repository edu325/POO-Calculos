public class ConsumoEnergia extends Calculos {
    private double consumoKWh;
    private double valorKWh;

    public ConsumoEnergia(double consumoKWh, double valorKWh) {
        super("Cálculo de Consumo de Energia");
        this.consumoKWh = consumoKWh;
        this.valorKWh = valorKWh;
    }

    @Override
    public double calcular() {
        return consumoKWh * valorKWh;
    }
}
