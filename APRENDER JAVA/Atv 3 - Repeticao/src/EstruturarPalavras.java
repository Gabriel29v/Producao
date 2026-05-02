void main() {
     Scanner sc = new Scanner( System.in);
     System.out.println( " Digite seu nome completo ");
     String original = sc.nextLine();

    String s01 = original.toLowerCase();
    String s02 = original.toUpperCase();
    String s03 = original.trim();
    String s04 = original.substring(2);
    String s05 = original.substring(2, 9);
    String s06 = original.replace('e', 'z');
    String s07 = original.replace("eda", "xy");



    System.out.println("Original: " + original );
    System.out.println("toLowerCase: -" + s01 );
    System.out.println("toUpperCase: -" + s02  );
    System.out.println("trim: -" + s03 );
    System.out.println("substring(2): -" + s04  );
    System.out.println("substring(2, 9): -" + s05 );
    System.out.println("replace('e', 'z'): -" + s06 );
    System.out.println("replace('abc', 'xy'): -" + s07 );

}