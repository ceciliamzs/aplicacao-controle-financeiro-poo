package controlegastos.servico;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatadorFinanceiro {

    private static final Locale LOCALE_PT_BR = new Locale("pt", "BR");
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private FormatadorFinanceiro() {
    }

    public static String formatarValor(BigDecimal valor) {
        if (valor == null) {
            return "";
        }
        // Polimorfismo de inclusao: NumberFormat.getNumberInstance(...) retorna uma subclasse concreta de NumberFormat.
        NumberFormat nf = NumberFormat.getNumberInstance(LOCALE_PT_BR);
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        // Polimorfismo de inclusao: nf.format(...) faz despacho dinamico na implementacao concreta de NumberFormat.
        return nf.format(valor);
    }

    public static String formatarMoedaComPrefixo(BigDecimal valor) {
        if (valor == null) {
            return "";
        }
        // Polimorfismo de coercao: conversao implicita do retorno de formatarValor(valor) na concatenacao com '+'.
        return "R$ " + formatarValor(valor);
    }

    public static String formatarValorComSinal(BigDecimal valor, String sinal) {
        if (valor == null) {
            return "";
        }
        String sinalLimpo = (sinal == null) ? "" : sinal.trim();
        // Polimorfismo de coercao: concatenacao com '+' que converte/compoe String com o valor formatado.
        return sinalLimpo + formatarValor(valor.abs());
    }

    public static String formatarData(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.format(FORMATO_DATA);
    }
}
