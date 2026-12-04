package controlegastos.modelo;
import java.time.LocalDate;

public class Conta {
    private Titular titular;
    private double saldo;
    private Repositorio<Transacao> repositorioTransacoes;

    public Conta(Titular titular) {
    	this.titular = titular;
    	this.saldo = 0;
    	this.repositorioTransacoes = new Repositorio<>();
    }

    public Conta(Titular titular, double saldoInicial) {
    	this(titular);
    	this.saldo = saldoInicial;
    }

    public Titular getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void inserirTransacao(Transacao transacao) {
    	
    	
    	this.repositorioTransacoes.adicionar(transacao);
    	
    	this.saldo += transacao.calcularEfeitoSaldo();
    }

    public void atualizarTransacao(
        int id,
        String novoNome,
        String novaDescricao,
        double novoValor,
        LocalDate novaData,
        Categoria novaCategoria
    ) {
        Transacao transacao;
        
        for(Transacao t : this.repositorioTransacoes.listarTodos()) {
        	if(t.getId() == id) {
        		transacao = t;
        		break;
        	}
        }
        
        
        double efeitoAntigo = transacao.calcularEfeitoSaldo();
        
        TipoTransacao tipo;

        if (transacao instanceof Receita) {
            tipo = TipoTransacao.RECEITA;
        } else {
            tipo = TipoTransacao.DESPESA;
        }
        
        validarTransacao(
                novoNome,
                novaDescricao,
                novoValor,
                novaCategoria,
                tipo,
                efeitoAntigo
         );
        
        double efeitoNovo;

        if (tipo == TipoTransacao.RECEITA) {
            efeitoNovo = novoValor;
        } else {
            efeitoNovo = -novoValor;
        }
        
        transacao.setNome(novoNome);
        transacao.setDescricao(novaDescricao);
        transacao.setValor(novoValor);
        transacao.setData(novaData);
        transacao.setCategoria(novaCategoria);

        this.saldo = this.saldo - efeitoAntigo + efeitoNovo;
    }

    public void atualizarTransacao(int id, double novoValor) {

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {

            if (t.getId() == id) {

                atualizarTransacao(
                    id,
                    t.getNome(),
                    t.getDescricao(),
                    novoValor,
                    t.getData(),
                    t.getCategoria()
                );

                return;
            }
        }
    }

    public void removerTransacao(int id) {
        for (Transacao t : this.repositorioTransacoes.listarTodos()) {

            if (t.getId() == id) {

                this.repositorioTransacoes.remover(t);

                this.saldo -= t.calcularEfeitoSaldo();

                return;
            }
        }
    }

    private void validarTransacao(
        String nome,
        String descricao,
        double valor,
        Categoria categoria,
        TipoTransacao tipoEsperado,
        double variacaoSaldoEsperada
    ) {
    	
    }
}