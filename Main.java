package controlegastos.app;

import java.math.BigDecimal;
import java.time.LocalDate;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Conta;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Imprimivel;
import controlegastos.modelo.Receita;
import controlegastos.modelo.Titular;
import controlegastos.modelo.Transacao;
import controlegastos.servico.FormatadorFinanceiro;

/**
 * Roteiro de demonstração do trabalho (seções 4.1, 4.2 e 4.3 do enunciado).
 *
 * A classe principal só cria objetos e envia mensagens a eles: todas as regras
 * de negócio (validação, saldo, extrato) ficam na Conta.
 */
public class Main {

    /** Saldo que o enunciado espera ao final do roteiro (seção 6). */
    private static final BigDecimal SALDO_ESPERADO = new BigDecimal("2499.60");

    public static void main(String[] args) {
        Titular maria = new Titular("Maria Souza", "123.456.789-00");
        Conta conta = new Conta(maria);

        // Referência do tipo da interface apontando para a Conta:
        // o Main imprime extratos sem depender da classe concreta.
        Imprimivel extrato = conta;

        // ------------------------------------------------------------------
        // 4.1 Inserção das cinco transações válidas
        // ------------------------------------------------------------------
        titulo("4.1 Inserção de cinco transações válidas");

        // Polimorfismo de inclusão: um vetor de Transacao guarda receitas e
        // despesas, e todas são inseridas do mesmo jeito.
        Transacao[] iniciais = {
            new Receita("Empresa Alfa Ltda.", "Salário de outubro",
                    new BigDecimal("3500.00"), LocalDate.of(2026, 10, 1), Categoria.SALARIOS),
            new Despesa("Companhia de Energia", "Conta de luz de outubro",
                    new BigDecimal("180.50"), LocalDate.of(2026, 10, 5), Categoria.LUZ),
            new Despesa("Supermercado Bom Preço", "Compra do mês",
                    new BigDecimal("650.00"), LocalDate.of(2026, 10, 10), Categoria.ALIMENTACAO),
            new Receita("João Silva (cliente)", "Honorários de consultoria",
                    new BigDecimal("800.00"), LocalDate.of(2026, 10, 15), Categoria.HONORARIOS),
            new Despesa("Operadora Conecta", "Plano de celular",
                    new BigDecimal("119.90"), LocalDate.of(2026, 10, 20), Categoria.COMUNICACOES)
        };

        for (Transacao t : iniciais) {
            executar("Inserir " + t.getNome(), () -> conta.inserirTransacao(t));
        }
        extrato.imprimirExtrato();

        // ------------------------------------------------------------------
        // 4.2 Atualização e remoção
        // ------------------------------------------------------------------
        titulo("4.2 Atualização da transação 3 e remoção da transação 4");

        int novoValorTransacao3 = 700;
        // Polimorfismo de coerção (implícita): BigDecimal.valueOf espera um
        // long, e o int 700 é promovido automaticamente para long.
        BigDecimal novoValor = BigDecimal.valueOf(novoValorTransacao3);

        executar("Atualizar a transação 3 para R$ 700,00",
                () -> conta.atualizarTransacao(3, novoValor));
        executar("Remover a transação 4", () -> conta.removerTransacao(4));
        extrato.imprimirExtrato();

        // ------------------------------------------------------------------
        // 4.3 Situações de exceção: cada uma é capturada e o programa continua
        // ------------------------------------------------------------------
        titulo("4.3 Situações de exceção (E1 a E7)");

        executar("E1 Despesa de R$ 5.000,00 maior que o saldo", () -> conta.inserirTransacao(
                new Despesa("Concessionária Veloz", "Revisão do carro",
                        new BigDecimal("5000.00"), LocalDate.now(), Categoria.TRANSPORTE)));

        executar("E2 Despesa com valor negativo", () -> conta.inserirTransacao(
                new Despesa("Padaria Pão Quente", "Café da manhã",
                        new BigDecimal("-50.00"), LocalDate.now(), Categoria.ALIMENTACAO)));

        executar("E3 Despesa com nome vazio", () -> conta.inserirTransacao(
                new Despesa("", "Compra",
                        new BigDecimal("20.00"), LocalDate.now(), Categoria.ALIMENTACAO)));

        executar("E4 Despesa sem categoria", () -> conta.inserirTransacao(
                new Despesa("Farmácia Vida", "Remédios",
                        new BigDecimal("40.00"), LocalDate.now(), null)));

        executar("E5 Receita com categoria de despesa (Luz)", () -> conta.inserirTransacao(
                new Receita("Empresa Beta S.A.", "Bônus anual",
                        new BigDecimal("1000.00"), LocalDate.now(), Categoria.LUZ)));

        executar("E6 Remover a receita 1 (saldo ficaria negativo)",
                () -> conta.removerTransacao(1));

        executar("E7 Atualizar a despesa 2 para R$ 9.000,00",
                () -> conta.atualizarTransacao(2, new BigDecimal("9000.00")));

        // ------------------------------------------------------------------
        // Conferência do saldo final
        // ------------------------------------------------------------------
        titulo("Conferência do saldo final");

        // Polimorfismo de coerção (explícita): a referência é do tipo da
        // interface; o instanceof garante que o objeto é uma Conta antes do
        // cast, que dá acesso a métodos que a interface não tem.
        if (extrato instanceof Conta) {
            Conta contaConferida = (Conta) extrato;
            BigDecimal saldoFinal = contaConferida.getSaldo();

            System.out.println("Titular : " + contaConferida.getTitular().getNome());
            System.out.println("Obtido  : " + FormatadorFinanceiro.formatarMoedaComPrefixo(saldoFinal));
            System.out.println("Esperado: " + FormatadorFinanceiro.formatarMoedaComPrefixo(SALDO_ESPERADO));

            // compareTo, e não equals: para BigDecimal, equals também compara a
            // escala (2499.6 e 2499.60 seriam "diferentes").
            boolean confere = saldoFinal.compareTo(SALDO_ESPERADO) == 0;
            System.out.println(confere ? "Resultado: saldo confere com o esperado."
                                       : "Resultado: ATENÇÃO, saldo diferente do esperado!");
        }

        // Bônus: extratos filtrados (polimorfismo de sobrecarga na Conta).
        titulo("Bônus: extrato filtrado por categoria (Luz)");
        extrato.imprimirExtrato(Categoria.LUZ);

        titulo("Bônus: extrato filtrado por período (01/10/2026 a 10/10/2026)");
        extrato.imprimirExtrato(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 10));
    }

    /**
     * Ação do roteiro que pode lançar uma exceção do sistema. Interface
     * funcional usada pelos lambdas acima; visibilidade de pacote porque só o
     * Main precisa dela.
     */
    @FunctionalInterface
    interface Operacao {
        void executar() throws ControleGastosException;
    }

    /**
     * Executa uma operação e trata qualquer exceção do sistema no ponto em que
     * ela pode ser tratada: mostra a mensagem e deixa o programa continuar.
     */
    private static void executar(String rotulo, Operacao operacao) {
        try {
            operacao.executar();
            System.out.println("[OK]       " + rotulo);
        } catch (ControleGastosException e) {
            // A captura pela exceção-base pega as quatro filhas (inclusão);
            // getSimpleName mostra qual delas foi lançada.
            System.out.println("[RECUSADA] " + rotulo);
            System.out.println("           " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}
