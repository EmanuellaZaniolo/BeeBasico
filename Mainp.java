
import java.util.Scanner;

class Ponto {
    private double x;
    private double y;

    public Ponto(double x, double y) {
        this.x = x;
        this.y = y;
    }

 
    public double calcularDistancia(Ponto outroPonto) {
   
        double diferencaX = outroPonto.x - this.x;
        double diferencaY = outroPonto.y - this.y;
       
        return Math.sqrt(Math.pow(diferencaX, 2) + Math.pow(diferencaY, 2));
    }
}

public class Mainp {
    public static Scanner ler = new Scanner(System.in);
    public static void main(String[] args) {
    

        double x1 = ler.nextDouble();
        double y1 = ler.nextDouble();
        Ponto p1 = new Ponto(x1, y1);

        double x2 = ler.nextDouble();
        double y2 = ler.nextDouble();
        Ponto p2 = new Ponto(x2, y2);
        
        double distancia = p1.calcularDistancia(p2);

        System.out.printf("%.4f\n", distancia);

    }
}