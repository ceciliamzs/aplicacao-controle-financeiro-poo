package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;
import controlegastos.servico.FormatadorFinanceiro;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Conta implements Imprimivel {

    private Titular titular;
    private BigDecimal saldo;
    private Repositorio<Transacao> repositorioTransacoes;

    public Conta(Titular titular) {
        this.titular = titular;
        this.saldo = BigDecimal.ZERO;
        this.repositorioTransacoes = new Repositorio<>();
    }

    public Conta(Titular titular, BigDecimal saldoInicial)
            throws ValorInvalidoException {

        this(titular);

        if (saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValorInvalidoException(
                "O saldo inicial nao pode ser nulo ou negativo."
            );
        }

        this.saldo = saldoInicial;
    }

    public Titular getTitular() {
        return titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void inserirTransacao(Transacao transacao)
            throws NomeInvalidoOuNuloException,
                   CategoriaNaoDefinidaException,
                   ValorInvalidoException,
                   SaldoInsuficienteException {

        if (transacao == null) {
            throw new IllegalArgumentException(
                "A transacao nao pode ser nula."
            );
        }

        validarCamposTransacao(
            transacao.getNome(),
            transacao.getDescricao(),
            transacao.getCategoria(),
            transacao.getValor(),
            transacao.getTipo()
        );

        BigDecimal efeito = transacao.calcularEfeitoSaldo();
        BigDecimal saldoResultante = this.saldo.add(efeito);

        validarSaldoResultante(saldoResultante, transacao.getValor());

        this.repositorioTransacoes.adicionar(transacao);
        this.saldo = saldoResultante;
    }

    public void atualizarTransacao(
            int id,
            String novoNome,
            String novaDescricao,
            BigDecimal novoValor,
            LocalDate novaData,
            Categoria novaCategoria
    ) throws NomeInvalidoOuNuloException,
             CategoriaNaoDefinidaException,
             ValorInvalidoException,
             SaldoInsuficienteException {

        Transacao transacao = null;

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {
            if (t.getId() == id) {
                transacao = t;
                break;
            }
        }

        if (transacao == null) {
            throw new IllegalArgumentException(
                "Transacao com ID " + id + " nao encontrada."
            );
        }

        TipoTransacao tipo = transacao.getTipo();

        validarCamposTransacao(
            novoNome,
            novaDescricao,
            novaCategoria,
            novoValor,
            tipo
        );

        BigDecimal efeitoAntigo = transacao.calcularEfeitoSaldo();
        BigDecimal efeitoNovo =
            (tipo == TipoTransacao.RECEITA)
                ? novoValor
                : novoValor.negate();

        BigDecimal saldoResultante =
            this.saldo.subtract(efeitoAntigo).add(efeitoNovo);

        validarSaldoResultante(saldoResultante, novoValor);

        transacao.setNome(novoNome);
        transacao.setDescricao(novaDescricao);
        transacao.setValor(novoValor);
        transacao.setData(novaData);
        transacao.setCategoria(novaCategoria);

        this.saldo = saldoResultante;
    }

    public void atualizarTransacao(int id, BigDecimal novoValor)
            throws NomeInvalidoOuNuloException,
                   CategoriaNaoDefinidaException,
                   ValorInvalidoException,
                   SaldoInsuficienteException {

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

        throw new IllegalArgumentException(
            "Transacao com ID " + id + " nao encontrada."
        );
    }

    public void removerTransacao(int id)
            throws SaldoInsuficienteException {

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {

            if (t.getId() == id) {

                BigDecimal saldoResultante =
                    this.saldo.subtract(t.calcularEfeitoSaldo());

                validarSaldoResultante(saldoResultante, t.getValor());

                this.repositorioTransacoes.removerPorId(t.getId());
                this.saldo = saldoResultante;

                return;
            }
        }

        throw new IllegalArgumentException(
            "Transacao com ID " + id + " nao encontrada."
        );
    }

    @Override
    public void imprimirExtrato() {

        System.out.println("===== EXTRATO =====");
        System.out.println("Titular: " + this.titular.getNome());

        BigDecimal saldoAcumulado = BigDecimal.ZERO;

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {
            saldoAcumulado = saldoAcumulado.add(t.calcularEfeitoSaldo());
            System.out.println(
                t + " | Saldo acumulado: " +
                FormatadorFinanceiro.formatarMoedaComPrefixo(saldoAcumulado)
            );
        }

        System.out.println(
            "Saldo atual: " +
            FormatadorFinanceiro.formatarMoedaComPrefixo(this.saldo)
        );
    }

    public void imprimirExtrato(Categoria categoria) {

        System.out.println("===== EXTRATO POR CATEGORIA =====");
        System.out.println("Titular: " + this.titular.getNome());
        System.out.println("Categoria: " + categoria.getNome());

        BigDecimal saldoAcumulado = BigDecimal.ZERO;

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {
            
            saldoAcumulado = saldoAcumulado.add(t.calcularEfeitoSaldo());
            
            if (t.getCategoria().equals(categoria)) {
                System.out.println(
                    t + " | Saldo acumulado: " +
                    FormatadorFinanceiro.formatarMoedaComPrefixo(saldoAcumulado)
                );
            }
        }

        System.out.println(
            "Saldo atual: " +
            FormatadorFinanceiro.formatarMoedaComPrefixo(this.saldo)
        );
    }

    public void imprimirExtrato(LocalDate inicio, LocalDate fim) {

        System.out.println("===== EXTRATO POR PERÍODO =====");
        System.out.println("Titular: " + this.titular.getNome());
        System.out.println(
            "Período: " +
            FormatadorFinanceiro.formatarData(inicio) +
            " até " +
            FormatadorFinanceiro.formatarData(fim)
        );

        BigDecimal saldoAcumulado = BigDecimal.ZERO;

        for (Transacao t : this.repositorioTransacoes.listarTodos()) {
    
            saldoAcumulado = saldoAcumulado.add(t.calcularEfeitoSaldo());
    
            if (t.getData() != null &&
                !t.getData().isBefore(inicio) &&
                !t.getData().isAfter(fim)) {
    
                System.out.println(
                    t + " | Saldo acumulado: " +
                    FormatadorFinanceiro.formatarMoedaComPrefixo(saldoAcumulado)
                );
            }
        }

        System.out.println(
            "Saldo atual: " +
            FormatadorFinanceiro.formatarMoedaComPrefixo(this.saldo)
        );
    }

    private void validarCamposTransacao(
            String nome,
            String descricao,
            Categoria categoria,
            BigDecimal valor,
            TipoTransacao tipoEsperado
    ) throws NomeInvalidoOuNuloException,
             CategoriaNaoDefinidaException,
             ValorInvalidoException {

        if (nome == null || nome.trim().isEmpty() ||
            descricao == null || descricao.trim().isEmpty()) {

            throw new NomeInvalidoOuNuloException(
                "Nome e descricao da transacao sao obrigatorios."
            );
        }

        if (categoria == null || categoria.getTipo() != tipoEsperado) {

            throw new CategoriaNaoDefinidaException(
                "Categoria ausente ou incompativel com o tipo " +
                tipoEsperado + "."
            );
        }

        if (valor == null ||
            valor.compareTo(BigDecimal.ZERO) <= 0) {

            throw new ValorInvalidoException(
                "O valor da transacao deve ser maior que zero."
            );
        }
    }

    private void validarSaldoResultante(
            BigDecimal saldoResultante,
            BigDecimal valorPretendido
    ) throws SaldoInsuficienteException {

        if (saldoResultante.compareTo(BigDecimal.ZERO) < 0) {

            throw new SaldoInsuficienteException(
                "Saldo insuficiente. Saldo disponivel: " +
                FormatadorFinanceiro.formatarMoedaComPrefixo(this.saldo) +
                " | Valor pretendido: " +
                FormatadorFinanceiro.formatarMoedaComPrefixo(valorPretendido)
            );
        }
    }
}
