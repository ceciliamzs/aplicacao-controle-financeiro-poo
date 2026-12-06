package controlegastos.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

// Polimorfismo parametrico: classe generica parametrizada por T com limite superior (polimorfismo de inclusao em Transacao).
public class Repositorio<T extends Transacao> {

    // Polimorfismo parametrico e de inclusao: List<T> e ArrayList<T> parametrizados por T e tratados pela interface List.
    private final List<T> elementos = new ArrayList<>();

    // Polimorfismo parametrico: recebe um argumento do tipo generico T.
    public void adicionar(T item) {
        if (item == null) {
            throw new IllegalArgumentException("A transacao nao pode ser nula.");
        }
        elementos.add(item);
    }

    // Polimorfismo parametrico: retorna Optional<T> parametrizado pelo tipo da classe.
    public Optional<T> buscarPorId(int id) {
        // Polimorfismo de inclusao: item tem limite superior Transacao, permitindo chamar getId() de forma polimorfica.
        for (T item : elementos) {
            if (item.getId() == id) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    // Polimorfismo parametrico: recebe itemAtualizado do tipo generico T.
    public boolean atualizar(T itemAtualizado) {
        if (itemAtualizado == null) {
            throw new IllegalArgumentException("A transacao atualizada nao pode ser nula.");
        }
        for (int i = 0; i < elementos.size(); i++) {
            if (elementos.get(i).getId() == itemAtualizado.getId()) {
                elementos.set(i, itemAtualizado);
                return true;
            }
        }
        return false;
    }

    public boolean removerPorId(int id) {
        return elementos.removeIf(item -> item.getId() == id);
    }

    // Polimorfismo parametrico e de inclusao: retorna List<T> encapsulada como lista imutavel via Collections.unmodifiableList.
    public List<T> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(elementos));
    }

    public int tamanho() {
        return elementos.size();
    }

    public boolean estaVazio() {
        return elementos.isEmpty();
    }
}
