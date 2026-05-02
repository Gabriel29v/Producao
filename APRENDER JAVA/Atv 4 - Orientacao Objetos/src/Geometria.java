import back.Retangulo;

void main() {
 Scanner sc = new Scanner(System.in);
 Retangulo ret = new Retangulo();
 System.out.println( " Digite a Base e a Altura do retangulo: ");
   ret.a= sc.nextDouble();
   ret.b= sc.nextDouble();

   ret.area();
   ret.perimetro();
   ret.diagonal();
}
