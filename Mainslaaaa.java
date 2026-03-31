
import java.util.Scanner;

class Viagem {
    private int tempoGasto;
    private int velocidadeMedia;
    private static final double CONSUMO_KM_POR_LITRO = 12.0;

    
    public Viagem(int tempoGasto, int velocidadeMedia) {
        this.tempoGasto = tempoGasto;
        this.velocidadeMedia = velocidadeMedia;
    }

    private int calcularDistancia() {
        return this.tempoGasto * this.velocidadeMedia;
    }

    public double calcularLitrosGastos() {

        return calcularDistancia() / CONSUMO_KM_POR_LITRO;
    }
}

public class Mainslaaaa {

       public static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {

        int tempo = ler.nextInt();
        int velocidade = ler.nextInt();

        Viagem viagemDoJoaozinho = new Viagem(tempo, velocidade);

        System.out.printf("%.3f\n", viagemDoJoaozinho.calcularLitrosGastos());

    }
}