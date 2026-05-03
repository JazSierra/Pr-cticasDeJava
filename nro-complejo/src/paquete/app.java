package paquete;

import java.util.Arrays;

public class app {

	public static void main(String[] args) throws CloneNotSupportedException {
		int cmp;
		Complejo c1 = new Complejo(0.5,2.4);
		Complejo c2 = new Complejo(-10.85,20.4);
		Complejo c3 = c2.sumar(c1);
		Complejo c4 = c2.sumar(0.5, 10.6);
		Complejo c5 = c4.clone();
		Complejo c6 = Complejo.sumar(c1, c2);
		Complejo vecComplejos[] = {c1,c2,c3,c4,c5,c6};
		
		//Forma de usar el CompareTo
		Arrays.sort(vecComplejos);
		System.out.println(Arrays.toString(vecComplejos));
		
		//Forma de usar el Compare
		Arrays.sort(vecComplejos, new ComparadorComplejoPorReal()); //le pasas un objeto de la clase 
		//el cual cuando termina de ser usado se destruye
		System.out.println(Arrays.toString(vecComplejos));
		
		System.out.println(c6);
		System.out.println(c5); //si se lo usa de esta forma, queda x defecto toString
		//c3.mostrar();
		//c4.mostrar();
		if(c3.equals(c2)) {
			System.out.println("c1 y c2 son iguales");;
		}
		else {
			System.out.println("c1 y c2 son distintos");
		}
		
		//(cmp = c2.compareTo(c3))
		
		if((cmp = c2.compareTo(c3)) > 0) {
			System.out.println("c1 es mayor que c2");;
		}
		else if(cmp < 0){
			System.out.println("c1 es menor que c2");
		}
		else {
			System.out.println("c1 y c2 son iguales");
		}
	}

}
