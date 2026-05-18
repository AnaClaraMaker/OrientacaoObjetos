package exerciciosPoo.exePoo;

public class Carro extends Veiculo{
	public Carro(String nome) {
		super(nome);	
	}
	@Override
	public void mover() {
	System.out.println(nome + "está acelerando na estrada.");
}
}
