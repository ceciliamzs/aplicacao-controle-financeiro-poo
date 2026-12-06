package controlegastos.modelo;

public class Titular {
    private final String nome;
    private final String cpf;

    public Titular(String nome, String cpf) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do titular e obrigatorio.");
        }
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF do titular e obrigatorio.");
        }
        this.nome = nome.trim();
        this.cpf = cpf.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}
