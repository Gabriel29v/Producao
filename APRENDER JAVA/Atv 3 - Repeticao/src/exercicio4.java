void main() {
    Scanner sc = new Scanner( System.in);
    int x,i,y;
    System.out.println( " Digite um numero entre 1 e 1000");
    x = sc.nextInt();

    if ( x<1 || x>1000 ) System.out.println(" Fora do Limite");
    else{
        System.out.println( "Números Impares: ");
        for (i = 0; i <= x; i++) {
            if (i % 2 != 0) {
            System.out.println( i); }



        }
        sc.close();
    }
}