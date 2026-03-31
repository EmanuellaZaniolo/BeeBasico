
import java.util.Scanner;
class Automovel {
    private int distanciaPercorrida;
    private double combustivelGasto;

    public Automovel(int distanciaPercorrida, double combustivelGasto) {
        this.distanciaPercorrida = distanciaPercorrida;
        this.combustivelGasto = combustivelGasto;
    }

    public double calcularConsumoMedio() {
        return this.distanciaPercorrida / this.combustivelGasto;
    }
}

public class Maink {
    public static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {
   
        int distancia = ler.nextInt();
        double combustivel = ler.nextDouble();
       
        Automovel carro = new Automovel(distancia, combustivel);
        System.out.printf("%.3f km/l\n", carro.calcularConsumoMedio());

    }
}