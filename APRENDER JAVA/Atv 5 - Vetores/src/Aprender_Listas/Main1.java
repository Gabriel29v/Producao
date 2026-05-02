import Aprender_Listas.Dados;

void main() {
    Scanner sc = new Scanner(System.in);
    List <Dados> dados = new ArrayList<>();
    int i;

    System.out.println(" Digíte o Número de funcionários que serão colocados:");
    int q = sc.nextInt();

    for (i=0; i<q; i++){
        System.out.print(" Digíte o id do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print(" Digíte o nome: ");
        String nome = sc.nextLine();
        System.out.print(" Digíte o salário: ");
        double salario = sc.nextDouble();

        Dados list = new Dados(id, salario, nome);
        dados.add(list);
    }
    System.out.println(" Digíte o id do funcionário que irá ter o aumento de salário:");
    int idfun = sc.nextInt();
    Integer pos = position(dados, idfun);

    if (pos == null){
        System.out.println(" Id não encontrado ");
    }
    else {
        System.out.println(" digíte a porcentagem do aumento:");
        double porcentagem = sc.nextDouble();
        dados.get(pos).addSalario(porcentagem);
    }

    for (Dados list : dados){
        System.out.println(list);
    }

}
public static Integer position(List<Dados> list, int id) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i).getId() == id) {
            return i;
        }
    }
    return null;
}