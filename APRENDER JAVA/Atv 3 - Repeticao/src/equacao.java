void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println( " Digite os valores da função ( a,b,c ):");
    double a = sc.nextDouble();
    double b = sc.nextDouble();
    double c = sc.nextDouble();
    System.out.println( a +"x² + "+b+"x + "+ c);
    double delta = Math.sqrt(b*b - 4*a*c);

    double x1 = (-b + delta) / 2*a;
    double x2 = (-b - delta) / 2*a;

    System.out.println( " x1= "+ x1 + " x2= "+ x2 );




}