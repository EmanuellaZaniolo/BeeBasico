
import java.util.Scanner;

class Peca {
    private int codigo;
    private int quantidade;
    private double valorUnitario;

   
    public Peca(int codigo, int quantidade, double valorUnitario) {
        this.codigo = codigo;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
    }

    public double calcularValorTotal() {
        return this.quantidade * this.valorUnitario;
    }
}

public class Mains {
      
    public static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
     
        int cod1 = ler.nextInt();
        int qtd1 = ler.nextInt();
        double valor1 = ler.nextDouble();
        Peca peca1 = new Peca(cod1, qtd1, valor1);

        int cod2 = ler.nextInt();
        int qtd2 = ler.nextInt();
        double valor2 = ler.nextDouble();
        Peca peca2 = new Peca(cod2, qtd2, valor2);

        double valorAPagar = peca1.calcularValorTotal() + peca2.calcularValorTotal();

        System.out.printf("VALOR A PAGAR: R$ %.2f\n", valorAPagar);
    }
}