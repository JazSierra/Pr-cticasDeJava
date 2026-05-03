package paquete;

public class Main {

	public static void main(String[] args) {
		Circulo circulo = new Circulo(1);
		System.out.println(circulo.obtenerPerimetro());
		System.out.println(circulo.obtenerRadio());
		System.out.println(circulo.obtenerArea());
		
		//En java no se puede usar ninguna propiedad sin inicializar, x defecto inicializa con cero
		
	}

}
