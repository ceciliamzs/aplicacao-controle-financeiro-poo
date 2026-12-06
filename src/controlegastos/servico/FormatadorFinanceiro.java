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
        NumberFormat nf = NumberFormat.getNumberInstance(LOCALE_PT_BR);
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        return nf.format(valor);
    }

    public static String formatarMoedaComPrefixo(BigDecimal valor) {
        if (valor == null) {
            return "";
        }
        return "R$ " + formatarValor(valor);
    }

    public static String formatarValorComSinal(BigDecimal valor, String sinal) {
        if (valor == null) {
            return "";
        }
        String sinalLimpo = (sinal == null) ? "" : sinal.trim();
        return sinalLimpo + formatarValor(valor.abs());
    }

    public static String formatarData(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.format(FORMATO_DATA);
    }
}
