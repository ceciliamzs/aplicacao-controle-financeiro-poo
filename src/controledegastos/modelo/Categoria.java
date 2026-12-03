package controledegastos.modelo;

public final class Categoria {

    public static final Categoria SALARIOS = new Categoria("Salários", TipoTransacao.RECEITA);
    public static final Categoria HONORARIOS = new Categoria("Honorários", TipoTransacao.RECEITA);
    public static final Categoria RENDIMENTOS = new Categoria("Rendimentos", TipoTransacao.RECEITA);
    public static final Categoria BONUS_SALARIO = new Categoria("Bônus Salário", TipoTransacao.RECEITA);
    public static final Categoria REEMBOLSO = new Categoria("Reembolso", TipoTransacao.RECEITA);
    public static final Categoria OUTRAS_RECEITAS = new Categoria("Outras receitas", TipoTransacao.RECEITA);
    public static final Categoria MORADIA = new Categoria("Moradia", TipoTransacao.DESPESA);
    public static final Categoria LUZ = new Categoria("Luz", TipoTransacao.DESPESA);
    public static final Categoria AGUA = new Categoria("Água", TipoTransacao.DESPESA);
    public static final Categoria COMUNICACOES = new Categoria("Comunicações", TipoTransacao.DESPESA);
    public static final Categoria ALIMENTACAO = new Categoria("Alimentação", TipoTransacao.DESPESA);
    public static final Categoria TRANSPORTE = new Categoria("Transporte", TipoTransacao.DESPESA);
    public static final Categoria SAUDE = new Categoria("Saúde", TipoTransacao.DESPESA);
    public static final Categoria EDUCACAO = new Categoria("Educação", TipoTransacao.DESPESA);
    public static final Categoria LAZER = new Categoria("Lazer", TipoTransacao.DESPESA);
    public static final Categoria IPTU = new Categoria("IPTU", TipoTransacao.DESPESA);
    public static final Categoria IPVA = new Categoria("IPVA", TipoTransacao.DESPESA);
    public static final Categoria OUTRAS_DESPESAS = new Categoria("Outras despesas", TipoTransacao.DESPESA);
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
