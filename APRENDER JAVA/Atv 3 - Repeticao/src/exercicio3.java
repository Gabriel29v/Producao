void main() {
    Scanner sc = new Scanner(System.in);
    double a=0,g=0,d=0;
    int codigo;
     System.out.println( " Digite o código: 1-Álcool, 2- Gasolina, 3- Diesel");
     System.out.println( " Quando terminar aperte ' 4 '");
     codigo = sc.nextInt() ;

     while ( codigo != 4 ) {
         if ( codigo == 1) {
             a++;
         }
         else if ( codigo == 2) {
             g++;
         }
         else if ( codigo == 3){
             d++;
         }
       codigo = sc.nextInt();
     }
      System.out.println( " Álcool :" + a);
      System.out.println( " Gasolina :" + g);
      System.out.println( " Diesel :" + d);
      System.out.println( " Muito Obrigado ");


}