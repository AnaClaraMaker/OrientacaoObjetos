package exerciciosPoo.exePoo;

public class ContaBancaria {
    //atributos
	private String titular;
	private double saldo;
	
	//Método construtor
	public ContaBancaria(String titular, double saldoInicial) {
		this.titular = titular;
	if(saldoInicial >=0) {
			this.saldo = saldoInicial;	
			
		}else {
			this.saldo = 0;
		}
		
		}
	public String getTitular() {
		return titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void depositar(double valor) {
		if(valor > 0) {
			saldo += valor;
			System.out.println("Depósito de R$" + valor + " realizado com sucesso");
		}else {
			System.out.println("Valor de depósito inválido.");		
	}		
		}
	public void sacar(double valor) {
		if(valor <= 0 ) {			
		System.out.println("Valor de saque inválido.");
		} else if(valor > saldo) {
			System.out.println("Saldo insuficiente.");
		}else {
			saldo -= valor;
			System.out.println("Saque de R$" + valor + " realizado com sucesso.");
		}
	}
}

