package paquete;

import java.util.Objects;
import static java.lang.Math.*;

//ctrl + shift + l para acceder a la lista de comandos

public class Complejo implements Cloneable, Comparable <Complejo>{
	private double real;
	private double imag;
	private static int contador;
	//para que un atributo sea constante y no pueda ser modificado en los metodos, se usa FINAL
	public final double PI = 3.14159; //es coherente que las constantes sean publicas y final
	//entonces es posible acceder a ellas en el proyecto y me aseguro de que NO las van a modificar

	//IMPORTANTE: LAS CONSTANTES VAN EN MAYUSCULAS. EN CASO DE NECESITAR SEPARADORES, SE USA "_"
	public Complejo(double real, double imag){
		this.real = real;
		this.imag = imag;
		contador++;
	}
	
	public Complejo sumar(Complejo objComplejo) {
		
		//nro.real += objComplejo.real;
		//nro.imag += objComplejo.imag;
		
		//Complejo nro = new Complejo(real + objComplejo.real,imag + objComplejo.imag);
		//return nro;
		
		//en este caso, real e imag hacen referencia al complejo.real
		//y al complejo.imag que los está llamando. Es como que duplica el valor
		//y lo almacena en otro objeto, que es el que va a retornar (esto debe ser
		//a fin de poder sumar sin modificar al objeto que llama a la accion)
		
		return new Complejo(real + objComplejo.real,imag + objComplejo.imag); //esta es la forma mas optima de resolver
	}
	
	public Complejo sumar(double real, double imag) {
		return new Complejo(this.real + real, this.imag + imag);
	}
	
	//SI 2 METODOS USAN EL MISMO NOMBRE Y TIENEN DISTINTOS PARAMETROS, A ESTO SE LE LLAMA SOBRECARGA DE METODOS.

	public static Complejo sumar(Complejo comp1, Complejo comp2) {
		//contador = 999;
		return new Complejo(comp1.real + comp2.real, comp1.imag + comp2.imag);
	}
	
	public double modulo() {
		return sqrt(pow(real, 2) + pow(real, 2)); //para evitar poner Math.sqrt y Math.pow
		//lo que hice fue agregarle la palabra "static" a la importacion de la libreria math
	}
	
	public void mostrar() {
		System.out.println("PARTE REAL: " + real + " PARTE IMAGINARIA: " + imag);
	}

	@Override
	public String toString() {
		return "Complejo [real= " + real + ", imag= " + imag + "contador= " + contador + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(imag, real);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) //son el mismo objeto (es decir, si tiene la misma referencia)?
			return true;
		if (obj == null) //el parametro es nulo?
			return false;
		if (getClass() != obj.getClass()) //son de la misma clase?
			return false;
		Complejo other = (Complejo) obj; //hay un casteo object -> complejo
		//Double -> si está con mayuscula, se refiere a la clase del tipo de dato
		return Double.doubleToLongBits(imag) == Double.doubleToLongBits(other.imag)
				&& Double.doubleToLongBits(real) == Double.doubleToLongBits(other.real); 
		//hace una comparacion de bajo nivel (bit a bit, para que sea un resultado exacto)
	}

	@Override
	public Complejo clone() throws CloneNotSupportedException {
		return (Complejo)super.clone(); //invoca al metodo clone de la clase superior/padre
		//throws sirve para arrojar excepciones que el programador tendrá que manejar
		//el encabezado de throws debe ser incluido en el encabezado del lugar en donde se usa
	}
	
	@Override
	public int compareTo(Complejo comp) {
		int cmp = Double.compare(real, comp.real);
		if(cmp == 0)
			cmp = Double.compare(imag, comp.imag);
		return cmp;
	}

	public double getReal() {
		return real;
	}
	
}
