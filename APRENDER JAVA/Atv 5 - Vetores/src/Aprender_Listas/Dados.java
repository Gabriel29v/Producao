package Aprender_Listas;

public class Dados {
    private int id;
    private double salario;
    private String nome;
    public int idfun;

    public Dados (int id, double salario, String nome ){
      this.id = id;
      this.nome = nome;
      this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public void addSalario(double porcentagem) {
        salario += salario * porcentagem / 100.0;
    }

    public String toString() {
        return "Id:" + getId() +
                ", Nome:" + getNome() +
                ", Salário:" + getSalario();

    }
}
