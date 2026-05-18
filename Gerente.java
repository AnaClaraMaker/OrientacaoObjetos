package exerciciosPoo.exePoo;

public class Gerente extends Funcionario{
	
	private String departamento;
	public Gerente(String nome, double salario, String departamento) {
		super(nome, salario);
		this.departamento= departamento;
		
	}
	/*Polimorfismo é basicamente o mesmo método com ação diferente em uma classe diferente para que
	seja possível criar uma nova ação para o método é necessário colocar a anotação @Override */
	
	@Override
	public void exibirDados() {
		 super.exibirDados();
		 System.out.println("Departamento " + departamento);
		 System.out.println("Cargo: Gerente");
	
	}
	
	
	
}
