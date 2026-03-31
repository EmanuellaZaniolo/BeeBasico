
import java.util.Scanner;

class Funcionario {
    private int numero;
    private int horasTrabalhadas;
    private double valorPorHora;

    public Funcionario(int numero, int horasTrabalhadas, double valorPorHora) {
        this.numero = numero;
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorPorHora = valorPorHora;
    }

    public int getNumero() {
        return numero;
    }

    public double calcularSalario() {
        return this.horasTrabalhadas * this.valorPorHora;
    }
}

public class Main {

    public static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {

        int numeroId = ler.nextInt();
        int horas = ler.nextInt();
        double valorHora = ler.nextDouble();

        Funcionario trabalhador = new Funcionario(numeroId, horas, valorHora);

        System.out.println("NUMBER = " + trabalhador.getNumero());
        System.out.printf("SALARY = U$ %.2f\n", trabalhador.calcularSalario());

    }
}