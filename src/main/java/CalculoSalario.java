public class CalculoSalario extends Calculos{
    private double salarioBruto;
    private double descontos;
    private double beneficios;

    public CalculoSalario(double salarioBruto, double descontos, double beneficios) {
        super("Cálculo de Salário Líquido");
        this.salarioBruto = salarioBruto;
        this.descontos = descontos;
        this.beneficios = beneficios;
    }

    @Override
    public double calcular() {
        return salarioBruto - descontos + beneficios;
    }
}
