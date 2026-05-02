void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println( " Digite a quantidade de termos ");
    int n = sc.nextInt();
    int i;
    int in =0;
    int out = 0;

    for ( i=0; i<n ; i++ ){
        int x = sc.nextInt();
        if ( x>=10 && x<=20 ) {
            in++;
        }
        else out++;
    }
      System.out.println( "In : "+in);
      System.out.println( "Out : " +out);
}