package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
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

    public Transacao(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {

        validarTextoObrigatorio(nome, "O nome da transacao e obrigatorio.");
        validarTextoObrigatorio(descricao, "A descricao da transacao e obrigatoria.");
        validarCategoriaNaoNula(categoria);
        validarValorPositivo(valor);

        this.id = gerarProximoId();
        this.nome = nome.trim();
        this.descricao = descricao.trim();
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

    void setNome(String nome) throws NomeInvalidoOuNuloException {
        validarTextoObrigatorio(nome, "O nome da transacao e obrigatorio.");
        this.nome = nome.trim();
    }

    void setDescricao(String descricao) throws NomeInvalidoOuNuloException {
        validarTextoObrigatorio(descricao, "A descricao da transacao e obrigatoria.");
        this.descricao = descricao.trim();
    }

    void setValor(BigDecimal valor) throws ValorInvalidoException {
        validarValorPositivo(valor);
        this.valor = valor;
    }

    void setData(LocalDate data) {
        this.data = data;
    }

    void setCategoria(Categoria categoria) throws CategoriaNaoDefinidaException {
        validarCategoriaCompativel(categoria, getTipo());
        this.categoria = categoria;
    }

    protected void validarCategoriaCompativel(Categoria categoria, TipoTransacao tipoEsperado)
            throws CategoriaNaoDefinidaException {
        if (categoria == null || categoria.getTipo() != tipoEsperado) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria ausente ou incompativel com o tipo de transacao " + tipoEsperado + "."
            );
        }
    }

    private static void validarTextoObrigatorio(String texto, String mensagem) throws NomeInvalidoOuNuloException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(mensagem);
        }
    }

    private static void validarCategoriaNaoNula(Categoria categoria) throws CategoriaNaoDefinidaException {
        if (categoria == null) {
            throw new CategoriaNaoDefinidaException("A categoria da transacao deve ser informada.");
        }
    }

    private static void validarValorPositivo(BigDecimal valor) throws ValorInvalidoException {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transacao deve ser maior que zero.");
        }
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
