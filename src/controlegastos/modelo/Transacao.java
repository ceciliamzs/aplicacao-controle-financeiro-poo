package controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Transacao {
    private static int contadorId = 0;
    protected final int id;
    protected String nome;
    protected String descricao;
    protected BigDecimal valor;
    protected LocalDate data;
    protected Categoria categoria;

    public Transacao(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria) {
        this.id = gerarProximoId();
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    private static int gerarProximoId() {
        return ++contadorId;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    void setNome(String nome) {
        this.nome = nome;
    }

    void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    void setData(LocalDate data) {
        this.data = data;
    }

    void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public abstract BigDecimal calcularEfeitoSaldo();

    public abstract String getSinalFormatado();

    public abstract TipoTransacao getTipo();

    @Override
    public String toString() {
        return "ID:" + id + " / Nome: " + nome + " / Descricao: " + descricao + " / Valor: " + valor + " / Data: "
                + data + " / Categoria: " + categoria;
    }
}