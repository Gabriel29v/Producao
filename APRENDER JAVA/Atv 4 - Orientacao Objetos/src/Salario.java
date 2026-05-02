import back.Contador;

void main() {
    Scanner sc = new Scanner(System.in);
    Contador cont = new Contador();

    System.out.print( "Digite o nome do funcionário: " );
    String nome = sc.nextLine();
    System.out.print( "Digite o salário bruto: ");
    cont.salarioB = sc.nextDouble();
    System.out.print( "Digite a desconto sobre o salario: ");
    cont.taxa = sc.nextDouble();
    System.out.print( "Digite a porcentagem de aumento: ");
    cont.aumento = sc.nextDouble();

    cont.salario();


}