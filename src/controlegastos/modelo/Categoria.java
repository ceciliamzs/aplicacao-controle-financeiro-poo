package controlegastos.modelo; // Encapsulamento: pacote

// Classes e objetos: classe Categoria
// Encapsulamento: final (classe imutável, sem subclasses)
public final class Categoria {

    // Encapsulamento: public static final (plano de contas; um objeto por categoria, usado como Categoria.LUZ)
    // Classes e objetos: objetos criados com new

    // Receitas: 4 mínimas + BONUS_SALARIO e REEMBOLSO como extras
    public static final Categoria SALARIOS = new Categoria("Salários", TipoTransacao.RECEITA);
    public static final Categoria HONORARIOS = new Categoria("Honorários", TipoTransacao.RECEITA);
    public static final Categoria RENDIMENTOS = new Categoria("Rendimentos", TipoTransacao.RECEITA);
    public static final Categoria BONUS_SALARIO = new Categoria("Bônus Salário", TipoTransacao.RECEITA);
    public static final Categoria REEMBOLSO = new Categoria("Reembolso", TipoTransacao.RECEITA);
    public static final Categoria OUTRAS_RECEITAS = new Categoria("Outras receitas", TipoTransacao.RECEITA);

    // Despesas: 10 mínimas + IPTU e IPVA como extras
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

    // Encapsulamento: private final + dinâmico (atributos de instância)
    private final String nome;
    private final TipoTransacao tipo;

    // Classes e objetos: construtor
    // Encapsulamento: public
    public Categoria(String nome, TipoTransacao tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    // Encapsulamento: public (getters, sem setters)
    public String getNome() {
        return nome;
    }

    public TipoTransacao getTipo() {
        return tipo;
    }

    // Polimorfismo de sobrescrita: redefine o toString de Object
    @Override
    public String toString() {
        return nome + "(" + tipo + ")";
    }
}
