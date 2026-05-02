import utilitario.Produtos;

void main() {
 Scanner sc =  new Scanner( System.in);


  System.out.print( " Nome do produto: ");
  String nome = sc.nextLine();
  System.out.print( " Valor: ");
  Double preco = sc.nextDouble();
  System.out.print( " Quantidade: ");
  int quantidade = sc.nextInt();
  System.out.println();
 Produtos produtos = new Produtos(nome, preco,quantidade  );

 System.out.println( produtos );

System.out.println( " Quantos produtos deseja adicionar: ");
quantidade = sc.nextInt();
produtos.addProdutos(quantidade);

System.out.println( produtos);

System.out.println( " Quantos produtos deseja retirar: ");
quantidade = sc.nextInt();
produtos.rmvprdutos(quantidade);

System.out.println( produtos );

}
