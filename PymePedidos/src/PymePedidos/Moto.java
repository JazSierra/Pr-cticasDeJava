package PymePedidos;

public class Moto extends Vehiculo{
	private final static double  PESO_MAX_KG = 10.0;
	private final static double  DISTANCIA_MAX_KM = 10.0;
	private final static double  COMBUSTIBLE_MAX_LTS = 10.0;
	private double combustible;
	private final static double LITROS_POR_KM = 0.010;
	
	public Moto(double combustible) {
		super();
		if(combustible> COMBUSTIBLE_MAX_LTS)
			this.combustible = COMBUSTIBLE_MAX_LTS;
		else this.combustible = combustible;
	}
	
	@Override
	public boolean validarPaquete(Paquete paquete) {
		return super.validarPaquete(paquete) && (calcularCombustibleEstimado(paquete.getDistancia()) <= combustible);
	}

	private double calcularCombustibleEstimado(double dist) {
		return dist*LITROS_POR_KM;
	}
	
	@Override
	public boolean entregar() {
		if(!super.entregar())
			return false;
		combustible-=calcularCombustibleEstimado(paquete.getDistancia());
		return true;
	}

	@Override
	public double getPesoMax() {
		return PESO_MAX_KG;
	}

	@Override
	public double getDistanciaMax() {
		return DISTANCIA_MAX_KM;
	}
	
}
