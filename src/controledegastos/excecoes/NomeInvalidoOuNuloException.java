package controledegastos.excecoes;

public class NomeInvalidoOuNuloException extends ControleGastosException{
	private static final long serialVersionUID = 1L;
	
	public NomeInvalidoOuNuloException(String mensagem) {
		super(mensagem);
	}

	public NomeInvalidoOuNuloException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}
}
