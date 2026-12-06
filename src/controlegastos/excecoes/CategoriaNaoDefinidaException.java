package controlegastos.excecoes;

// Polimorfismo de inclusao: estende ControleGastosException, podendo ser tratada via referencia do supertipo.
public class CategoriaNaoDefinidaException extends ControleGastosException{
	private static final long serialVersionUID = 1L;
	
	public CategoriaNaoDefinidaException(String mensagem) {
		super(mensagem);
	}
	
	public CategoriaNaoDefinidaException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
