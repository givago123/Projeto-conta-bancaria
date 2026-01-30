package entities;

public class Movimentacao{
	
	private String nomeDoCorrentista;
	private int numeroConta;
    private double balanço;

	public Movimentacao(String nomeDoCorrentista, int numeroConta) {
		this.nomeDoCorrentista = nomeDoCorrentista;
		this.numeroConta = numeroConta;
	}

	public Movimentacao(String nomeDoCorrentista, int numeroConta, double depositoInicial) {
		this.nomeDoCorrentista = nomeDoCorrentista;
		this.numeroConta = numeroConta;
		deposito(depositoInicial);
	}

	public String getNomeDoCorrentista() {
		return nomeDoCorrentista;
	}

	public void setNomeDoCorrentista(String nomeDoCorrentista) {
		this.nomeDoCorrentista = nomeDoCorrentista;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public double getBalanço() {
		return balanço;
	}

	public void deposito(double valor) {
		balanço += valor;
	}
	
	public void retirada(double valor) {
		balanço -= valor;
	}

	@Override
	public String toString() {
		return "Nome do Correntista: " + nomeDoCorrentista + 
				"\nNumero da Conta: " + numeroConta + 
				"\nSaldo: R$ " + 
				String.format("%.2f", balanço) ;
	}


}
