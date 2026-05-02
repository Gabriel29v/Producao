package back;
public class Estudante {

    public double not1;
    public double not2;
    public double not3;
    static double PI = 3.14;

    public void nota() {
        double nota = not1 + not2 + not3;
        double contar = 60 - nota;
        if (nota >= 60)
            System.out.println(" PASS, NOTA FINAL: " + nota);
        else {
            System.out.println(" FAILED");
            System.out.printf(" Faltam %.2f pontos", contar);
        }
    }
    public void media(){
        do {
        }while (not1 < 0 || not1 > 30);

        do {
        }while (not2 < 0 || not2 > 35);

        do {
        }while (not3 < 0 || not3 > 35);
    }
}
