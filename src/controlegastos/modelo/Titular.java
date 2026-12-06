package controlegastos.modelo; // Encapsulamento: pacote

// Classes e objetos: classe Titular -> a Conta tem um Titular
public class Titular {

    // Encapsulamento: private final + dinâmico (atributos de instância)
    private final String nome;
    private final String cpf;

    // Classes e objetos: construtor
    // Encapsulamento: public
    // Exceções: throw new IllegalArgumentException (exceção não checada, por isso sem throws)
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

    // Encapsulamento: public (getters, sem setters)
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    // Polimorfismo de sobrescrita: redefine o toString de Object
    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}