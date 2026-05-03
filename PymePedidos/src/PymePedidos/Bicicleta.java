package PymePedidos;

public class Bicicleta extends Vehiculo {
	private final static double  PESO_MAX_KG = 5;
	private final static double  DISTANCIA_MAX_KM = 3;
	
	@Override
	public double getPesoMax() {

		return PESO_MAX_KG;
	}

	@Override
	public double getDistanciaMax() {
		return DISTANCIA_MAX_KM;
	}

}
