package controlegastos.modelo; // Encapsulamento: pacote
import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.math.BigDecimal;
import java.time.LocalDate;

// Classes e objetos: Subclasse Despesa
// Herança simples: Despesa extends Transacao
public class Despesa extends Transacao {

    // Classes e objetos: construtor completo
    // Encapsulamento: public
    // Herança simples: super(...) chama o construtor de Transacao
    // Exceções: throws
    public Despesa(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria, TipoTransacao.DESPESA);
    }

    // Polimorfismo de sobrecarga (mesmo construtor, 3 parâmetros em vez de 5)
    // Classes e objetos: this(...) reaproveita o construtor completo
    public Despesa(String nome, BigDecimal valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        this(nome, nome, valor, LocalDate.now(), categoria);
    }

    // Polimorfismo de sobrescrita (método abstrato de Transacao)
    // Encapsulamento: acessa o atributo protected valor
    @Override
    public BigDecimal calcularEfeitoSaldo() {
        return valor.negate();
    }

    // Polimorfismo de sobrescrita
    @Override
    public String getSinalFormatado() {
        return "-";
    }

    // Polimorfismo de sobrescrita
    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.DESPESA;
    }
}
