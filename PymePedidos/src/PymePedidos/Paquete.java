package PymePedidos;

public class Paquete {
	private double peso;
	private double distancia;
	
	@Override
	public String toString() {
		return "Paquete [peso=" + peso + ", distancia=" + distancia + "]";
	}

	public Paquete(double peso, double distancia) {
		this.peso = peso;
		this.distancia = distancia;
	}

	public double getPeso() {
		return peso;
	}


	public double getDistancia() {
		return distancia;
	}

	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}


}
