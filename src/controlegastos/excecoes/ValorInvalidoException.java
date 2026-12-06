package controlegastos.excecoes;

// Polimorfismo de inclusao: estende ControleGastosException, podendo ser tratada via referencia do supertipo.
public class ValorInvalidoException extends ControleGastosException{
	private static final long serialVersionUID = 1L;
	
	public ValorInvalidoException(String mensagem){
		super(mensagem);
	}
	
	public ValorInvalidoException(String mensagem, Throwable causa) {
		super(mensagem, causa);
	}

}
