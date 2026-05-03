package paquete;

public class Cilindro {
	private Circulo circulo;
	private double altura;

	public Cilindro(double radio, double altura) {
		this.circulo = new Circulo(radio);
		this.altura = altura;
	}
	//ctrl + shift + f -> indentar

	public double obtenerArea() {
		return circulo.obtenerPerimetro() * (circulo.obtenerRadio() + altura);
	}

	public double getAltura() {
		return altura;
	}
	
	public double getRadio() {
		return circulo.obtenerRadio(); //delego la responsabilidad
	}

	public double obtenerVolumen() {
		return circulo.obtenerArea() * altura;
	}
	
	public void setVolumen(double volumen) {
		this.altura = volumen / circulo.obtenerArea();
	}
}
