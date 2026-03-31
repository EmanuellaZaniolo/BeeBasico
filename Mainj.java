
import java.util.Scanner;

class Funcionario {
    private String nome;
    private double valorS;
    private double valorVenda;

    public Funcionario(String nome, double valorS, double valorVenda) {
        this.nome=nome;
        this.valorS=valorS;
        this.valorVenda = valorVenda;
    }

    public String getNome() {
        return nome;
    }

    public double calcularSalario() {
        return (this.valorVenda * 0.15) + valorS;
    }
}

public class Mainj {

    public static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {

        String nome = ler.nextLine();
        double valorS = ler.nextDouble();
        double valorVenda = ler.nextDouble();

        Funcionario trabalhador = new Funcionario(nome, valorS, valorVenda);
        System.out.printf("TOTAL = R$%.2f\n", trabalhador.calcularSalario());

    }
}