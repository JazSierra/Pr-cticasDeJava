package paquete;

import java.util.Comparator;

public class ComparadorComplejoPorReal implements Comparator<Complejo>{
	@Override
	public int compare(Complejo comp1, Complejo comp2){
		return Double.compare(comp1.getReal(), comp2.getReal());
	}
}
