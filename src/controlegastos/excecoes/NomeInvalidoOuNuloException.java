package controlegastos.excecoes;

// Polimorfismo de inclusao: estende ControleGastosException, podendo ser tratada via referencia do supertipo.
public class NomeInvalidoOuNuloException extends ControleGastosException{
	private static final long serialVersionUID = 1L;
	
	public NomeInvalidoOuNuloException(String mensagem) {
		super(mensagem);
	}

	public NomeInvalidoOuNuloException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}
}
