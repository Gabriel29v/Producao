import back.Estudante;

void main() {
    Scanner sc = new Scanner(System.in);
    Estudante est = new Estudante();

    System.out.println( " Digite seu nome:");
    String nome = sc.nextLine();
    System.out.println( " Digite suas notas:");
        est.not1 = sc.nextDouble();
        est.not2 = sc.nextDouble();
        est.not3 = sc.nextDouble();

    est.nota();
    System.out.println(" Eu sou Gabriel");
    System.out.println( " Vereda");


}