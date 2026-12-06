package controlegastos.modelo;

import java.time.LocalDate;

public interface Imprimivel {

    void imprimirExtrato();

    void imprimirExtrato(Categoria categoria);

    void imprimirExtrato(LocalDate inicio, LocalDate fim);

}