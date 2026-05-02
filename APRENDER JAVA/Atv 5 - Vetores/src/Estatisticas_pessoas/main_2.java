void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println("Quantas pessoas serão digitadas ?");
    int p = sc.nextInt();

    String[] nomes = new String[p];
    int[] idades = new int[p];
    double[] alturas = new double[p];
    int i;

    for (i=0; i<p;i++){
        sc.nextLine();
        System.out.println("Digite o nome da pessoa: ");
        nomes[i] = sc.nextLine();
        System.out.println("Digite a idade: ");
        idades[i] = sc.nextInt();
        System.out.println("Digite a altura: ");
        alturas[i] = sc.nextDouble();
    }

    double somaA = 0;
    for (i =0; i<p ; i++){
        somaA += alturas[i];
    }
     System.out.printf("Média das Alturas: %.2f%n ", somaA);

    int somaI = 0;
    for (i=0; i<p;i++){
        if (idades[i] < 18) {
            somaI += 1;
        }
    }
    Double porcentagem = somaI * 100.0 / p ;
    System.out.printf("Menores de Idade: %.1f%%%n", porcentagem);

    for (i=0; i<p; i++ ){
        if (idades[i] < 18){
            System.out.println(nomes[i]);
        }
    }

}