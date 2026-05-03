package paquete;

public class CuentaDeAhorro extends Cuenta{
	private double ahorro;
	
	public double getAhorro() {
		return ahorro;
	}
	
	public boolean ahorrar(double ahorro) {
		if(!super.extraer(ahorro)) {
			return false;
		}
		this.ahorro += ahorro;
		return true;
	}
	
	public boolean reintegrar(double ahorro) {
		if(ahorro > this.ahorro || ahorro <= 0)
			return false;
		this.ahorro -= ahorro;
		super.depositar(ahorro);
		return true;
	}
}
