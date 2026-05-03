package pack;

public class Cerradura {
	private boolean abierto;
	private boolean bloqueado;
	private int claveDeApertura;
	private int fallosConsecutivosQueBloquean;
	private int contadorDeIntentosFallidos;
	private int contadorDeIntentosExitosos; // ctrl + alt + flechita
	
	public Cerradura(int claveDeApertura, int cantidadDeFallosConsecutivosQueLaBloquean) {
		this.claveDeApertura = claveDeApertura;
		this.fallosConsecutivosQueBloquean = cantidadDeFallosConsecutivosQueLaBloquean;
	}

	public boolean abrir(int clave) {
		if(bloqueado || abierto) {
			return false;
		}
		if(clave == claveDeApertura){
			contadorDeIntentosExitosos++;
			contadorDeIntentosFallidos = 0;
			abierto = true;
			return true;
		}
		contadorDeIntentosFallidos++;
		if(contadorDeIntentosFallidos >= fallosConsecutivosQueBloquean) {
			bloqueado = true;
		}
		return false;
	}

	public void cerrar() {
		if(abierto) {
			abierto = false;
		}
	}

	public boolean estaAbierta() {
		return abierto;
	}

	public boolean estaCerrada() {
		return !abierto;
	}

	public boolean fueBloqueada() {
		return bloqueado;
	}

	public int contarAperturasExitosas() {
		return contadorDeIntentosExitosos;
	}

	public int contarAperturasFallidas() {
		return contadorDeIntentosFallidos;
	}
}
