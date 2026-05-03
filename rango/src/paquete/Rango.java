package paquete;

import java.util.Objects;

public class Rango implements Comparable <Rango>{
	private final double ini;
	private final double fin;
	private final boolean iniAbierto;
	private final boolean finAbierto;

	private Rango(double ini, double fin, boolean iniAbierto, boolean finAbierto) {
		if (ini > fin)
			throw new IllegalArgumentException("Valores inválidos.");
		this.ini = ini;
		this.fin = fin;
		this.finAbierto = finAbierto;
		this.iniAbierto = iniAbierto;
	}

	static public Rango crearRangoAbierto(double ini, double fin) {
		return new Rango(ini, fin, true, true);
	}

	static public Rango crearRangoCerrado(double ini, double fin) {
		return new Rango(ini, fin, false, false);
	}

	static public Rango crearRangoAbiertoAIzq(double ini, double fin) {
		return new Rango(ini, fin, true, false);
	}

	static public Rango crearRangoAbiertoADer(double ini, double fin) {
		return new Rango(ini, fin, false, true);
	}

	public boolean estaEnRango(double nro) {
		boolean rangoIni = iniAbierto ? nro > ini : nro >= ini;
		boolean rangoFin = finAbierto ? nro < fin : nro <= fin;
		return rangoIni && rangoFin;
	}

	public boolean rangoQueEstaEnRango(Rango ran) {
		if((this.compareTo(ran)) == 0)
			return true;
		boolean rangoIni = estaEnRango(ran.ini);
		boolean rangoFin = estaEnRango(ran.fin);
		return rangoIni && rangoFin;
	}

	public boolean hayInterseccion(Rango ran) {
		if (ran.ini > this.fin || this.ini > ran.fin)
			return false;
		if(this.ini == ran.fin)
			return !(iniAbierto || ran.finAbierto);
		if(ran.ini == this.fin)
			return !(ran.iniAbierto || finAbierto);
	
		return true;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fin, finAbierto, ini, iniAbierto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Rango other = (Rango) obj;
		return Double.doubleToLongBits(fin) == Double.doubleToLongBits(other.fin) && finAbierto == other.finAbierto
				&& Double.doubleToLongBits(ini) == Double.doubleToLongBits(other.ini) && iniAbierto == other.iniAbierto;
	}

	@Override
	public int compareTo(Rango o) {
		int cmp = Double.compare(ini, o.ini);
		if(cmp != 0)
			return cmp;
		if((cmp = Double.compare(fin, o.fin)) != 0)
			return cmp;
		if((cmp = Boolean.compare(iniAbierto, o.iniAbierto)) != 0)
			return cmp;
		return Boolean.compare(finAbierto, o.finAbierto);
	}

	@Override
	public String toString() {
		String iniSigno = iniAbierto? "(" : "[";
		String finSigno = finAbierto? ")" : "]";
		return iniSigno + ini + ", " + fin + finSigno;
	}
	
	static public Rango contieneTodosLosRangos() {
		return crearRangoCerrado(-Double.MAX_VALUE, Double.MAX_VALUE);
	}
	
	public Rango sumarRango(Rango rango2) {
		return new Rango(ini, rango2.fin, iniAbierto, rango2.finAbierto);
	}
	
	public Rango obtenerInterseccion(Rango rango2) {
		double nuevoIni, nuevoFin;
		boolean nuevoIniAbierto, nuevoFinAbierto;
		
		if(hayInterseccion(rango2)) {
			nuevoIni = Double.compare(ini, rango2.ini) > 0? rango2.ini : ini;
			nuevoIniAbierto = Double.compare(ini, rango2.ini) > 0? rango2.iniAbierto : iniAbierto;
			nuevoFin = Double.compare(fin, rango2.fin) > 0? rango2.fin : fin;
			nuevoFinAbierto = Double.compare(fin, rango2.fin) > 0? rango2.finAbierto : finAbierto;
			return new Rango(nuevoIni, nuevoFin, nuevoIniAbierto, nuevoFinAbierto);
		}
		return crearRangoAbierto(0.0, 0.0);
	}
	
	public Rango desplazarRango(int escalar) {
		return new Rango(ini + escalar, fin + escalar, iniAbierto, finAbierto);
	}
}
