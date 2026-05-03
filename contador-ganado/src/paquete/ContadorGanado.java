package paquete;

public class ContadorGanado {
	private int valor = 0;
	// incrementar
	// reiniciar
	// mostrar
	
	void incrementar() {
		valor++;
		
		//en lugar de usar == se usa >= por si el sisop lo usa en un multiproceso y ejecuta varios incrementar, antes de analizar
		//el if. Si pasó de largo justo cuando valor > 10000, no lo va a detectar
		//es para estar seguros
		if(valor >= 10000) {
			reiniciar(); //o valor = 0, dependiendo del contexto
			//son 2 valores: el de inicio y el de reinicio, si son iguales se puede usar el metodo reinicio
			//si son distintos se usa valor = N
		}
	}
	
	void reiniciar() {
		valor = 0;
	}
	
	int mostrar() {
		return valor;
	}
}
