package controlegastos.excecoes;

// Polimorfismo de inclusao: estende Exception, podendo ser tratada via referencia do supertipo Exception/Throwable.
public class ControleGastosException extends Exception{
	private static final long serialVersionUID = 1L;
	
	// Polimorfismo de sobrecarga: construtor recebendo apenas a mensagem.
	public ControleGastosException(String mensagem) {
		super(mensagem);
	}
	
	// Polimorfismo de sobrecarga: construtor recebendo mensagem e causa.
	// Polimorfismo de inclusao: o parametro Throwable aceita qualquer subtipo de Throwable em tempo de execucao.
	public ControleGastosException(String mensagem, Throwable causa) {
		super(mensagem, causa);
		
	}

}
