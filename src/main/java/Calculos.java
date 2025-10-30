public abstract class Calculos {
    protected String tipoCalculo;

    public Calculos(String tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }

    public String getTipoCalculo() {
        return tipoCalculo;
    }

    public void setTipoCalculo(String tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }

    public abstract double calcular();
}
