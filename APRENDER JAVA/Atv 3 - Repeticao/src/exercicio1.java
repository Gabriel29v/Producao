void main() {
 Scanner sc = new Scanner(System.in);
 System.out.println( " Digite a senha ");
  double senha = sc.nextDouble();

  while ( senha !=2002 ) {
    System.out.println(" Senha invalida ");
    senha = sc.nextDouble();
  }
 System.out.println(" Acesso Permitido ");
  sc.close();
}
