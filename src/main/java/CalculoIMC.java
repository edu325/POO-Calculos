public class CalculoIMC extends Calculos {
    private double peso;
    private double altura;

    public CalculoIMC(double peso, double altura) {
        super("Cálculo de IMC");
        this.peso = peso;
        this.altura = altura;
    }

    @Override
    public double calcular() {
        return peso / (altura * altura);
    }

    public String classificarIMC() {
        double imc = calcular();
        if (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25) return "Peso normal";
        else if (imc < 30) return "Sobrepeso";
        else return "Obesidade";
    }
}
