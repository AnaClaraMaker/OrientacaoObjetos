package exerciciosPoo.exePoo;

public class Main {

	public static void main(String[] args) {
		System.out.println("=================");
		System.out.println("Exercícios dos pilares da POO ");
		System.out.println("==================");
		
		//Chamado do método
		exeEncapsulamento();
		exeHeranca();
		exeAbstracao();
		exeInterface();
		exePolimorfismo();
	}	
	//implementação do método
	private static void exeEncapsulamento() {
	System.out.println("(1) exercício de encapsulamento");
	ContaBancaria cb = new ContaBancaria("Ana", 2000.0);
		
	System.out.println("Titular" + cb.getTitular());
	System.out.println("Saldo inicial: R$" + cb.getSaldo());
	
	cb.depositar(3900);
	cb.sacar(1500);
	
	System.out.println("saldo final R$" + cb.getSaldo());
	System.out.println(" ");
	}
 private static void exeHeranca() {
	 System.out.println("(2) Execício de Herança");
	 Gerente gerente = new Gerente("Raskólnikov", 8000.0, "Recursos Humanos");
	 
	 gerente.exibirDados();
	 System.out.println("");
	 
 }
 private static void exeAbstracao() {
	 System.out.println("(3) Exercícios de Abstração");
	 Forma circulo = new Circulo(3.0);
	 
	 Forma retangulo = new Retangulo(4.0, 6.0);
	 
System.out.printf("área do círculo: %.2f%n", circulo.calcularArea());
System.out.printf("área do retângulo: %.2f%n", retangulo.calcularArea());
System.out.println("");
}
 
 private static void exeInterface() {
 System.out.println("(4) Exercícios de Interface");
 Usuario usuario = new Usuario("admin", "123456");
 boolean resultado1 = usuario.autenticar("admin", "123456");		 
 boolean resultado2 = usuario.autenticar("admin", "senhaErrada");
 
 System.out.println("Login com dados corretos: " + resultado1);
 System.out.println("Login com dados incorretos: " + resultado2);
 System.out.println(" ");
 }
 
 private static void exePolimorfismo() {
	 System.out.println("(5) Exercícios de Polimorfismo");
	 Veiculo veiculo1 = new Carro("Fusca");
	 Veiculo veiculo2 = new Bicicleta("Caloi");
	 
	 veiculo1.mover();
	 veiculo2.mover();
	 
	 
 }
 
 
 
 
 
}