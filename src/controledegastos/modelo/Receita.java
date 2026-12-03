package controledegastos.modelo;
import java.time.LocalDate;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, double valor, LocalDate data, Categoria categoria){
        super(nome, descricao, valor, data, categoria);
    }

    public Receita(String nome, double valor, Categoria categoria){
        this(nome, "", valor, LocalDate.now(), categoria);  
    }

    @Override 
    public double calcularEfeitoSaldo(){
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
