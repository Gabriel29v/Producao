import Aluguel_Quarto.Quarto;

void main() {
    Scanner sc = new Scanner(System.in);

    System.out.println(" Digíte quantos quartos quer alugar :");
    int n = sc.nextInt();

    Quarto[] dados = new Quarto[20];

    for ( int i = 0; i < n; i++) {
        sc.nextLine();
        System.out.print(" Digíte o nome: ");
        String nome = sc.nextLine();
        System.out.print(" Digíte o email: ");
        String email = sc.nextLine();
        System.out.print(" Digíte o número do quarto:(0 à 20) ");
        int numero = sc.nextInt();
        if (numero<0 || numero>20 ){
            System.out.println(" Quarto indisponível");
        }
        dados [numero] = new Quarto( nome, email );
    }
    System.out.println(" Quartos ocupados: ");
    for ( int i = 0; i<20; i++){
        if (dados[i] != null ) {
            System.out.println(i + ": " + dados[i]);
        }
        }

}