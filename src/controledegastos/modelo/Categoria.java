package controledegastos.modelo;

public final class Categoria {
    private final String nome;
    private final TipoTransacao tipo;

    public Categoria(String nome, TipoTransacao tipo){
        this.nome = nome;
        this.tipo = tipo;

    }
    public String getNome(){
        return nome;
    }
    public TipoTransacao getTipo(){
        return tipo;

    }
    @Override
    public String toString(){
        return nome + "(" + tipo + ")";

    }

}
