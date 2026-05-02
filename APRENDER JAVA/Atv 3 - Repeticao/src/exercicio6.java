
void main() {
    Scanner sc = new Scanner( System.in );

    System.out.println(" Digite quantas notas serao colocadas ?");
    int casos = sc.nextInt();
    System.out.println( " Digite as notas ");

     Double [] notas = new Double[casos];
    for (int i=0 ;i<casos; i++ ){
          notas[i] = sc.nextDouble();
    }
        double soma = 0;
    for (int i =0; i<casos; i++){
        soma += notas[i];
    }
    double media = soma/casos;
      System.out.println( " Média: " + media);

}