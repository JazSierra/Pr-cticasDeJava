package PymePedidos;

public class Camioneta extends Vehiculo {
	private final static double  PESO_MAX_KG = 10.0;
	private final static double  DISTANCIA_MAX_KM = 100.0;
	private final static double  COMBUSTIBLE_MAX_LTS = 100.0;
	private final static int  CANTIDAD_PEDIDOS_MAX = 5;
	private final static double LITROS_POR_KM = 0.1;
	private double combustible;
	private Paquete[] paquetesEnEnvio = new Paquete[CANTIDAD_PEDIDOS_MAX];
	private int cantidadPaquetesEnEnvio;

	public Camioneta(double combustible) {
		super();
		if(combustible > COMBUSTIBLE_MAX_LTS) {
			this.combustible = COMBUSTIBLE_MAX_LTS;
		}
		else {
			this.combustible = combustible;
		}
	}
	
	@Override
	public boolean validarPaquete(Paquete paquete) {
		return super.validarPaquete(paquete) 
				&& (calcularCombustibleEstimado(paquete.getDistancia()) <= combustible)
				&& (cantidadPaquetesEnEnvio < CANTIDAD_PEDIDOS_MAX);
	}

	@Override
	public boolean cargarPaquete(Paquete paquete) {
		if (validarPaquete(paquete)){
			paquetesEnEnvio[cantidadPaquetesEnEnvio] = paquete;
			cantidadPaquetesEnEnvio++;
			return true;
		}
		return false;		
	}
	
	@Override
	public boolean entregar() {
		if(cantidadPaquetesEnEnvio <= 0) {			
			return false;
		}
		combustible -= calcularCombustibleEstimado(paquetesEnEnvio[cantidadPaquetesEnEnvio-1].getDistancia());
		for(int i=0;i<cantidadPaquetesEnEnvio;i++){
			paquetesEnEnvio[i] = null;
		}
		cantidadPaquetesEnEnvio = 0;
		return true;
	}
	
	private double calcularCombustibleEstimado(double dist) {
		return dist*LITROS_POR_KM;
	}
	
	@Override
	public double getPesoMax() {
		return PESO_MAX_KG;
	}

	@Override
	public double getDistanciaMax() {
		return DISTANCIA_MAX_KM;
	}
	
	public double getCombustibleMax() {
		return COMBUSTIBLE_MAX_LTS;
	}
	
	public double getCantidadPedidosMax() {
		return CANTIDAD_PEDIDOS_MAX;
	}
	
	public int getCantidadPaquetesEnEnvio() {
		return cantidadPaquetesEnEnvio;
	}
	
	public Paquete[] getPaquetesEnEnvio() {
		return paquetesEnEnvio;
	}
	
	public double getCombustible() {
		return combustible;
	}
}
