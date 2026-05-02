package back;

public class Contador {
    public double salarioB;
    public double aumento;
    public double taxa;

    public void salario (){
        Double salario = (salarioB *(1 + aumento / 100)) - taxa;
        System.out.printf( "Salário liquido R$%.2f%n", salario);
    }
}
