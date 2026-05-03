package paquete;

public class CuentaCorriente extends Cuenta{
	private double limiteDescubierto;
	private double descubiertoDisponible;
	
	public CuentaCorriente(double enDescubierto) {
		limiteDescubierto = enDescubierto;
		descubiertoDisponible = enDescubierto;
	}
	
	public double getDescubiertoDisponible(){
		return descubiertoDisponible;
	}
	
	@Override
	public boolean extraer(double monto) {
		double saldoActual = super.consultarSaldo();
		
		if(monto > (saldoActual + descubiertoDisponible))
			return false;
		
		if(saldoActual >= monto) {
			return super.extraer(monto);
		}
		
		super.extraer(saldoActual);
		monto -= saldoActual;
		descubiertoDisponible -= monto;
		return true;
	}
	
	@Override
	public boolean depositar(double monto) {
		double deuda = limiteDescubierto - descubiertoDisponible;
		if(monto <= 0) {
			return false;			
		}
		if(deuda > 0) {
			
			if(monto <= deuda) {
				descubiertoDisponible += monto;
				return true;
			}
			
			monto -= deuda;
			descubiertoDisponible += deuda;
		}
		super.depositar(monto);
		return true;
	}
}
