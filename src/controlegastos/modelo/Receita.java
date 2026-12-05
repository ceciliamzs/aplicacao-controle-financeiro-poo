package controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    public Receita(String nome, BigDecimal valor, Categoria categoria) {
        this(nome, "", valor, LocalDate.now(), categoria);  
    }

    @Override 
    public BigDecimal calcularEfeitoSaldo() {
        return valor;
    }

    @Override
    public String getSinalFormatado() {
        return "+";
    }

    @Override
    public TipoTransacao getTipo() {
        return TipoTransacao.RECEITA;
    }
}
