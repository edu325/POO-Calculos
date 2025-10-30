import java.util.Scanner;

public class Pessoa {
    private String nome;
    private int idade;

    public void informarDados(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        idade = sc.nextInt();
    }

    public void exibirResultados(){
        System.out.println("Nome: " + nome + ", Idade: " + idade);
    }
}
