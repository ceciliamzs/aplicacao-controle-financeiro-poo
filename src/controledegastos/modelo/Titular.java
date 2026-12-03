package controledegastos.modelo;

public class Titular {
    private String nome;
    private String cpf;

    public Titular(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;

    }

    public String getNome(){
        return nome;

    }

    public String getCpf(){
        return cpf;

    }

    @Override
    public String toString() {
    return nome + " (CPF: " + cpf + ")"; 
    }
}
