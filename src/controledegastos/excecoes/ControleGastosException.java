package controledegastos.excecoes;

public class ControleGastosException extends Exception{
	private static final long serialVersionUID = 1L;
	
	public ControleGastosException(String mensagem) {
		super(mensagem);
	}
	
	public ControleGastosException(String mensagem, Throwable causa) {
		super(mensagem, causa);
		
	}

}
