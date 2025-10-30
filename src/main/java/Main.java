import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int opcao;
        Scanner sc = new Scanner(System.in);
        Pessoa pessoa = new Pessoa();
        pessoa.informarDados();

        do {
            System.out.println("\nEscolha o tipo de cálculo:");
            System.out.println("1 - Salário Líquido");
            System.out.println("2 - IMC");
            System.out.println("3 - Conversão de Moedas");
            System.out.println("4 - Juros (Simples e Compostos)");
            System.out.println("5 - Consumo de Energia");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            Calculos calculadora = null;

            switch (opcao) {
                case 1 -> {
                    System.out.print("Salário bruto: ");
                    double salario = sc.nextDouble();
                    System.out.print("Descontos: ");
                    double descontos = sc.nextDouble();
                    System.out.print("Benefícios: ");
                    double beneficios = sc.nextDouble();

                    calculadora = new CalculoSalario(salario, descontos, beneficios);
                    System.out.println("Salário Líquido: R$ " + calculadora.calcular());
                }

                case 2 -> {
                    System.out.print("Peso (kg): ");
                    double peso = sc.nextDouble();
                    System.out.print("Altura (m): ");
                    double altura = sc.nextDouble();

                    CalculoIMC imc = new CalculoIMC(peso, altura);
                    double valorIMC = imc.calcular();
                    System.out.println("IMC: " + valorIMC);
                    System.out.println("Classificação: " + imc.classificarIMC());
                }

                case 3 -> {
                    System.out.print("Valor em moeda original: ");
                    double valor = sc.nextDouble();
                    System.out.print("Cotação da moeda convertida: ");
                    double cotacao = sc.nextDouble();

                    calculadora = new ConversorMoedas(valor, cotacao);
                    System.out.println("Valor convertido: " + calculadora.calcular());
                }

                case 4 -> {
                    System.out.print("Capital inicial: ");
                    double capital = sc.nextDouble();
                    System.out.print("Taxa (em decimal, ex: 0.05): ");
                    double taxa = sc.nextDouble();
                    System.out.print("Tempo (em meses ou anos): ");
                    int tempo = sc.nextInt();

                    CalculoJuros juros = new CalculoJuros(capital, taxa, tempo);
                    System.out.println("Juros simples: " + juros.calcularJurosSimples());
                    System.out.println("Juros compostos: " + juros.calcularJurosCompostos());
                }

                case 5 -> {
                    System.out.print("Consumo (kWh): ");
                    double consumo = sc.nextDouble();
                    System.out.print("Valor por kWh: ");
                    double valorKWh = sc.nextDouble();

                    calculadora = new ConsumoEnergia(consumo, valorKWh);
                    System.out.println("Custo total: R$ " + calculadora.calcular());
                }

                case 0 -> {}

                default -> System.out.println("Opção inválida!");
            }

            pessoa.exibirResultados();

        } while (opcao != 0);

        sc.close();
    }
}
