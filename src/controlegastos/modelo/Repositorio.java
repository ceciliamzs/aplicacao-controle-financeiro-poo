package controlegastos.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

// polimorfismo parametrico com limite superior
public class Repositorio<T extends Transacao> {

    private final List<T> elementos = new ArrayList<>();

    public void adicionar(T item) {
        if (item == null) {
            throw new IllegalArgumentException("A transacao nao pode ser nula.");
        }
        elementos.add(item);
    }

    public Optional<T> buscarPorId(int id) {
        for (T item : elementos) {
            if (item.getId() == id) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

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
