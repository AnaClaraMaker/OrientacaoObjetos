package exerciciosPoo.exePoo;

public class Circulo extends Forma{
private double raio;

public Circulo(double raio) {
	this.raio = raio;
}

	@Override
	public double calcularArea() {	
		return Math.PI*raio*raio;
		/* raio é a distância do centro do circulo até a borda.
		 * 
		 * raio*raio significa: raio ao quadrado.
		 * Pi é uma constante matemárica usada em cálculos de círculo
		 * aproximadamente: 3.141592653589793
		 */
	}

}
