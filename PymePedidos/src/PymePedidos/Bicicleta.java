package PymePedidos;

public class Bicicleta extends Vehiculo {
	private final static double  PESO_MAX_KG = 5;
	private final static double  DISTANCIA_MAX_KM = 3;
	//private boolean paqueteHabilitado=false;
	

	
	@Override
	public double getPeso() {

		return PESO_MAX_KG;
	}

	@Override
	public double getDistancia() {
		return DISTANCIA_MAX_KM;
	}

}
