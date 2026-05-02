package back;

public class Retangulo {
    public double b;
    public double a;

    public void area () {
        double area = a *b;
        System.out.printf("Área = %.2f%n", area);
    }
    public void perimetro(){
        double perimetro =a + a + b + b;
        System.out.printf( "Perimetro = %.2f%n", perimetro);
    }
    public void diagonal(){
        double diagonal = Math.sqrt(a*a + b*b);
        System.out.printf( "Diagonal = %.2f%n", diagonal);
    }


}
