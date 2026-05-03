package paquete;

public abstract class Cuenta {
	private double saldo;
	
	public double getSaldo() {
		return saldo;
	}
	
	public boolean extraer(double monto) {
		if(monto <= 0 || monto > saldo) {
			return false;
		}
		saldo -= monto;
		return true;
	}
	
	public boolean depositar(double monto) {
		if(monto <= 0) {
			return false;
		}
		saldo += monto;
		return true;
	}
	
	public double consultarSaldo() {
		return saldo;
	}
	
	public boolean transferir(double monto, Cuenta destino) {
		if(this.extraer(monto)) {
			destino.depositar(monto);
			return true;
		}
		return false;
	}
}
