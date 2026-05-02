import java.util.Scanner;
public class exercicio2 {
  public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        double x = 0, y = 0;
        System.out.println(" Digite as cordenadas X e Y");
        x = sc.nextDouble();
        y = sc.nextDouble();

     while (x != 0 || y != 0) {
         if (x > 0 && y > 0)
             System.out.println(" Primeiro ");
         else if (x > 0 && y < 0)
             System.out.println(" Quarto");
         else if (x < 0 && y < 0)
             System.out.println(" Terceiro ");
         else if (x < 0 && y > 0)
             System.out.println(" Segundo ");
          x = sc.nextDouble();
          y = sc.nextDouble();
        }
    }
}

