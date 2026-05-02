void main() {

    // parte 2
     /* Scanner sc = new Scanner( System.in);
    double  pi, raio, r;
    double resultado;
        pi = 3.14159;

        System.out.println(" Dígite o raio :");
        raio = sc.nextDouble();
        r = Math.pow (raio , 2);
        resultado = pi * r;
        System.out.printf(  " A área = %.4f",  resultado  );


    // parte 3
   /* Scanner sc = new Scanner(System.in);
     int A,B,C,D;

     System.out.println( " Digíte um valor para A");
    System.out.println( " Digíte um valor para B");
    System.out.println( " Digíte um valor para C");
    System.out.println( " Digíte um valor para D");
    A = sc.nextInt();
    B = sc.nextInt();
    C = sc.nextInt();
    D = sc.nextInt();
     System.out.println( " Diferença = " + (A-B) * ( C-D));


    // Parte 4
    Scanner sc = new Scanner(System.in);

    System.out.println(" Digite o número do funcionário : ");
    int funcionario = sc.nextInt();
    double horasTrabalhadas, valorHora;
     switch ( funcionario){
         case  25  :
             horasTrabalhadas = 100;
             valorHora = 5.50;
             System.out.println( " Salário = R$" + horasTrabalhadas * valorHora);
             break;
         case  1  :
             horasTrabalhadas = 200;
             valorHora = 20.50;
             System.out.println( " Salário = R$" + horasTrabalhadas * valorHora);
             break;
         case  6  :
             horasTrabalhadas = 145;
             valorHora = 15.55;
             System.out.println( " Salário =R$" + horasTrabalhadas * valorHora);
             break;
         default: { System.out.println( " Funcionário não encontrado ");}

  // parte 5
   Scanner sc = new Scanner(System.in);

    System.out.println( " Digíte o código 1:");
    int codigo1 = sc.nextInt();
    System.out.println( " Digíte a quantidade:");
    int quant1 = sc.nextInt();
    System.out.println( " Digíte o valor:");
    double valor1 = sc.nextDouble();

       System.out.println(" Digíte o codigo 2:");
       int codigo2 = sc.nextInt();
    System.out.println(" Digíte a quantidade:");
    int quant2 = sc.nextInt();
    System.out.println(" Digíte o valor:");
    double valor2= sc.nextDouble();

    double resultado = (quant1 * valor1 ) + ( quant2 * valor2 );
    System.out.println( " Valor a Pagar: R$" + resultado);

    // Parte 6
    Scanner sc = new Scanner(System.in);
    String area;
    double A, B, C;
    double pi = 3.14159;

    while (true) {
        System.out.println(" Qual área voçê quer calcular ?");
        System.out.println(" triangulo, circulo, trapezio, quadrado ou retangulo");
        area = sc.nextLine().toLowerCase();
        if (area.equals("sair")) {
            System.out.println(" Programa encerrado.");
            break;
        }

        switch (area) {
            case "triangulo":
                System.out.println(" Digíte a A=base e C=altura");
                A = sc.nextDouble();
                B = sc.nextDouble();
                sc.nextLine(); // limpa o ENTER
                System.out.println(A * B / 2);
                break;
            case "circulo":
                System.out.println(" Digíte o C=raio");
                C = sc.nextDouble();
                sc.nextLine();
                double resultado = (C * C) * pi;
                System.out.printf(" %.3f ", resultado);
                break;
            case "trapezio":
                System.out.println(" Digíte A=base1, B=base2 e C=altura");
                A = sc.nextDouble();
                B = sc.nextDouble();
                C = sc.nextDouble();
                sc.nextLine();
                System.out.println((A + B) * C / 2);
                break;
            case "quadrado":
                System.out.println(" Digíte o valor B=lado");
                B = sc.nextDouble();
                sc.nextLine();
                System.out.println(B * B);
                break;
            case "retangulo":
                System.out.println(" Digite o valor de A=lado1 e B=lado2");
                A = sc.nextDouble();
                B = sc.nextDouble();
                sc.nextLine();
                System.out.println(A * B);
                break;
            default:
                System.out.println(" Fígura não encontrada ");
        }
    }
    sc.close(); /* */

    int num = 27;

    if (num %2 ==0 ){
        System.out.println( " Par"); }

    else {
        System.out.println(" Impar "); }


}


















































