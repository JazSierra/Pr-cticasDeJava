package PymePedidos;

public abstract class Vehiculo {
	protected Paquete paquete = null; // protected lo ve EL PADRE Y SUS HIJOS
	public boolean validarPaquete(Paquete paquete) {
			return paquete != null
					&& paquete.getPeso() <= getPesoMax() 
					&& paquete.getDistancia() <= getDistanciaMax() 
					&& paquete.getPeso() > 0
					&& paquete.getDistancia() > 0;
	}
	
	public boolean cargarPaquete(Paquete paquete) {
		if (validarPaquete(paquete)){
			this.paquete = paquete;
			return true;
		}
			return false;		
	}
	
	public boolean entregar() {
		if(this.paquete==null)
			return false;
		
		paquete=null;
		return true;
	}
	
	public abstract double getPesoMax();
	
	public abstract double getDistanciaMax();
}
