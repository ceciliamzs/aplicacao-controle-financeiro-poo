package controlegastos.modelo; // Encapsulamento: pacote
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.math.BigDecimal;
import java.time.LocalDate;

// Classes e objetos: classe Transacao
// Herança simples: superclasse abstrata de Receita e Despesa
public abstract class Transacao {

    // Encapsulamento: private + estático (um contador só, compartilhado por todas as transações)
    private static int contadorId = 0;

    // Encapsulamento: protected + dinâmico (atributos de instância); final no id (atribuído uma única vez)
    protected final int id;
    protected String nome;
    protected String descricao;
    protected BigDecimal valor;
    protected LocalDate data;
    // Classes e objetos: composição (a transação tem uma Categoria específica)
    protected Categoria categoria;

    // Classes e objetos: construtor
    // Encapsulamento: protected (apenas as subclasses chamam, via super)
    // Exceções: throws
    protected Transacao(
            String nome,
            String descricao,
            BigDecimal valor,
            LocalDate data,
            Categoria categoria,
            TipoTransacao tipoEsperado
    ) throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {

        // Exceções: ordem de verificação: nome, descrição, categoria e valor
        validarTextoObrigatorio(nome, "O nome da transacao e obrigatorio.");
        validarTextoObrigatorio(descricao, "A descricao da transacao e obrigatoria.");
        validarCategoriaCompativel(categoria, tipoEsperado);
        validarValorPositivo(valor);

        this.id = gerarProximoId();
        this.nome = nome.trim();
        this.descricao = descricao.trim();
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    // Encapsulamento: private + estático
    private static int gerarProximoId() {
        return ++contadorId;
    }

    // Encapsulamento: public (getters)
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

    // Encapsulamento: modificador de pacote (setters visíveis só para a Conta, no mesmo pacote)
    // Exceções: throws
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
        // Polimorfismo: sobrescrita (ligação dinâmica: executa o getTipo() de Receita ou de Despesa)
        validarCategoriaCompativel(categoria, getTipo());
        this.categoria = categoria;
    }

    // Encapsulamento: protected
    // Exceções: throw new CategoriaNaoDefinidaException
    protected void validarCategoriaCompativel(Categoria categoria, TipoTransacao tipoEsperado)
            throws CategoriaNaoDefinidaException {
        if (categoria == null || categoria.getTipo() != tipoEsperado) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria ausente ou incompativel com o tipo de transacao " + tipoEsperado + "."
            );
        }
    }

    // Encapsulamento: private + estático
    // Exceções: throw new NomeInvalidoOuNuloException
    private static void validarTextoObrigatorio(String texto, String mensagem) throws NomeInvalidoOuNuloException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(mensagem);
        }
    }

    // Encapsulamento: private + estático
    // Exceções: throw new ValorInvalidoException
    private static void validarValorPositivo(BigDecimal valor) throws ValorInvalidoException {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException("O valor da transacao deve ser maior que zero.");
        }
    }

    // Herança simples: métodos abstratos, implementados por Receita e Despesa
    public abstract BigDecimal calcularEfeitoSaldo();

    public abstract String getSinalFormatado();

    public abstract TipoTransacao getTipo();

    // Polimorfismo de sobrescrita: redefine o toString de Object
    @Override
    public String toString() {
        return "ID:" + id + " / Nome: " + nome + " / Descricao: " + descricao + " / Valor: " + valor + " / Data: "
                + data + " / Categoria: " + categoria;
    }
}
