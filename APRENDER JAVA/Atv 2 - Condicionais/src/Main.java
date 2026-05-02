void main() {
    /*  //// Questao 3 ////


     double num1,num2;
     System.out.println ( "Digite um numero " )
     num1 = sc.nextDouble();
     System.out.println( " Digite o outro número ");
     num2 = sc.nextByte();
    if ( num1%num2 == 0 || num2%num1 == 0){
        System.out.println(" São multiplos ");
    }
    else {
        System.out.println( " Não são multiplos ");
    } */

       // Questao 4 //
   /* double horai,horaf;
    Scanner sc = new Scanner( System.in);
    System.out.println(" Digite a hora inicial ");
    horai = sc.nextDouble();
    if ( horai >= 24){
        System.out.println( " Erro na hora");
    }
    System.out.println(" Digite a hora final ");
    horaf = sc.nextDouble();
    if ( horaf >= 24){
        System.out.println(" Erro na hora "); }


     if ( horai < horaf ) {
         System.out.println( horaf - horai);}
     else {
          System.out.println( 24 - ( horai - horaf) );}
*/
    // Questao 7 //

    double x,y;
    Scanner sc = new Scanner( System.in);
    System.out.println(" Digite o valor de x ");
    x = sc.nextDouble();
    System.out.println(" Digite o valor de y");
    y =sc.nextDouble();
     if ( x>0 && y>0){
         System.out.println( " Q1 ");}
     else if ( x<0 && y>0 ){
         System.out.println( " Q2");}
     else if ( x<0 && y<0) {
         System.out.println( " Q3");}
     else if ( x>0 && y<0) {
         System.out.println(" Q4 "); }
     else if ( x == 0 && y== 0 ) System.out.println(" Origem ");


}