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
	
	public boolean cargarPaquete(Paquete paquete) {
		if(super.validarPaquete(paquete) == true
				&& (calcularCombustibleEstimado(paquete.getDistancia()) < combustible)) {
			this.paquete = paquete;
			return true;
		}
		return false;
	}
	private double calcularCombustibleEstimado(double dist) {
		return dist*LITROS_POR_KM;
	}
	@Override
	public boolean entregar() {
		if(this.paquete==null)
			return false;
		
		paquete=null;
		combustible-=calcularCombustibleEstimado(paquete.getDistancia());
		return true;
	}

	@Override
	public double getPeso() {
		return PESO_MAX_KG;
	}

	@Override
	public double getDistancia() {
		return DISTANCIA_MAX_KM;
	}
	
}
