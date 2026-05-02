package Aluguel_Quarto;

public class Quarto {
    String nome;
    String email;

    public Quarto (String nome, String email ){
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String toString() {
        return getNome() + ", " + getEmail();
    }
}
