package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.ValorInvalidoException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria);
        validarCategoriaCompativel(categoria, TipoTransacao.DESPESA);
    }

    public Despesa(String nome, BigDecimal valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        this(nome, nome, valor, LocalDate.now(), categoria);
    }

    @Override
    public BigDecimal calcularEfeitoSaldo() {
        return valor.negate();
    }

    @Override
    public String getSinalFormatado() {
        return "-";
    }

    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.DESPESA;
    }
}
