package paquete;
/*
	Crear la clase Tambo con las siguientes características:
	Método registrarOrdeñe(int litros): solo acepta valores positivos
	Método getPromedioLitros(): devuelve el promedio por ordeñe
	Método totalProducido(): devuelve cantidad total de litros
 */
public class Tambo {
	private double litros;
	private int cantOrdeñadas;
	
	public Tambo() { //constructor
		//Todo atributo se inicializa con 0 o vacio, segun lo que corresponda
		this.litros = 0;
		this.cantOrdeñadas = 0;
	}
	
	public boolean registrarOrdeñada(double litros) {
		
		if(litros > 0)
		{			
			this.litros += litros;
			this.cantOrdeñadas++;
			return true;
		}
		else
		{
			return false;
		}
		
	}
	
	// FORMATEAR -> ATAJO TECLADO: CTRL + SHIFT + F
	// LISTA DE ATAJOS -> CTRL + SHIFT + L
	public double getPromedioLitros() {
		if(this.cantOrdeñadas != 0)
			return (this.litros/this.cantOrdeñadas);
		else
			return 0d; //0f = 0d = 0.0 = (double) 0 ES NECESARIO EL FORMATEO DEL CERO
	}
	
	
	public double totalProducido() {
		return this.litros;
	}
}
