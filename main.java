package controlegastos.app;

import java.time.LocalDate;
import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.*;
import controlegastos.servico.FormatadorFinanceiro;

public class Main {

    public static void main(String[] args) {
        Titular maria = new Titular("Maria Souza", "123.456.789-00");
        Conta conta = new Conta(maria);

        System.out.println("### 4.1 — Inserções válidas ###");
        try {
            conta.inserirTransacao(new Receita("Empresa Alfa Ltda.", "Salário de outubro",
                    3500.00, LocalDate.of(2024, 10, 1), Categoria.SALARIOS));
            conta.inserirTransacao(new Despesa("Companhia de Energia", "Conta de luz de outubro",
                    180.50, LocalDate.of(2024, 10, 5), Categoria.LUZ));
            conta.inserirTransacao(new Despesa("Supermercado Bom Preço", "Compra do mês",
                    650.00, LocalDate.of(2024, 10, 10), Categoria.ALIMENTACAO));
            conta.inserirTransacao(new Receita("João Silva (cliente)", "Honorários advocatícios",
                    800.00, LocalDate.of(2024, 10, 15), Categoria.HONORARIOS));
            conta.inserirTransacao(new Despesa("Operadora Conecta", "Plano celular",
                    119.90, LocalDate.of(2024, 10, 20), Categoria.COMUNICACOES));
        } catch (ControleGastosException e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
        conta.imprimirExtrato();

        System.out.println("\n### 4.2 — Atualização e remoção ###");
        try {
            conta.atualizarTransacao(3, 700.00);   // sobrecarga
            conta.removerTransacao(4);
        } catch (ControleGastosException e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
        conta.imprimirExtrato();

        System.out.println("\n### 4.3 — Situações de exceção (E1–E7) ###");
        // E1
        tentar("E1", () -> conta.inserirTransacao(new Despesa(
                "Concessionária Veloz", "Manutenção", 5000.00,
                LocalDate.now(), Categoria.TRANSPORTE)));
        // E2
        tentar("E2", () -> conta.inserirTransacao(new Despesa(
                "Padaria Pão Quente", "Compra", -50.00,
                LocalDate.now(), Categoria.ALIMENTACAO)));
        // E3
        tentar("E3", () -> conta.inserirTransacao(new Despesa(
                "", "Compra", 20.00, LocalDate.now(), Categoria.ALIMENTACAO)));
        // E4
        tentar("E4", () -> conta.inserirTransacao(new Despesa(
                "Farmácia Vida", "Remédios", 40.00, LocalDate.now(), null)));
        // E5
        tentar("E5", () -> conta.inserirTransacao(new Receita(
                "Bônus", "Bônus anual", 1000.00, LocalDate.now(), Categoria.LUZ)));
        // E6
        tentar("E6", () -> conta.removerTransacao(1));
        // E7
        tentar("E7", () -> conta.atualizarTransacao(2, 9000.00));

        System.out.println("\n### Saldo final ###");
        System.out.println("Saldo final: " + FormatadorFinanceiro.formatarMoeda(conta.getSaldo()));
        System.out.println("Esperado   : " + FormatadorFinanceiro.formatarMoeda(2499.60));
        conta.imprimirExtrato();
    }

    @FunctionalInterface
    interface Acao { void executar() throws ControleGastosException; }

    private static void tentar(String rotulo, Acao acao) {
        try {
            acao.executar();
            System.out.println(rotulo + " OPERAÇÃO ACEITA ");
        } catch (ControleGastosException e) {
            System.out.println(rotulo + " — " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
        }
    }
}
