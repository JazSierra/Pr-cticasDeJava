package paquete;

public class Circulo {
	private double radio;

	// get -> obtener; set -> asignar
	// this es para hacer referencia a las propiedades del objeto
	
	/*
	 * public -> se puede invocar en todo el proyecto de java
	 * private -> no se puede invocar en el main, sólo es accesible en la clase en cuestion 
	 * protected -> se puede invocar desde las clases, subclases y paquetes
	 * package -> palabra reservada, si no pongo public ni private queda ese x defecto
	 * */
	public Circulo(double radio) {
		if (radio > 0) {
			this.radio = radio;
		}
	}
	
	public Circulo() {
		this.radio = 1;
	}

	public double obtenerRadio() {
		return radio;
	}

	public double obtenerPerimetro() {
		return 2 * Math.PI * radio;
	}

	public double obtenerArea() {
		return Math.PI * Math.pow(radio, 2);
	}
	
	public void setRadio(double radio) {
		this.radio = radio;
	}
	
	public void setArea(double area) {
		setRadio(Math.sqrt(area/Math.PI));
	}
}
