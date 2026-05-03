package paquete;

import static org.junit.jupiter.api.Assertions.*;

class Test {
	
	@org.junit.jupiter.api.Test
	void numeroDentroRangoCerrado() {
		Rango rango = Rango.crearRangoCerrado(1, 3);
		assertEquals(true, rango.estaEnRango(1.5));
		assertEquals(true, rango.estaEnRango(3));
		assertEquals(true, rango.estaEnRango(2));
		assertEquals(false, rango.estaEnRango(0));
		assertEquals(false, rango.estaEnRango(4));
	}
 
	@org.junit.jupiter.api.Test
	void numeroDentroRangoAbierto() {
		Rango rango = Rango.crearRangoAbierto(1, 3);
		assertEquals(false, rango.estaEnRango(1));
		assertEquals(false, rango.estaEnRango(3));
		assertEquals(true, rango.estaEnRango(2));
		assertEquals(false, rango.estaEnRango(0));
		assertEquals(false, rango.estaEnRango(20));
	}
 
	@org.junit.jupiter.api.Test
	void numeroDentroRangoInicioAbiertoFinCerrado() {
		Rango rango = Rango.crearRangoAbiertoAIzq(1, 5);
		assertEquals(false, rango.estaEnRango(1));
		assertEquals(true, rango.estaEnRango(5));
		assertEquals(true, rango.estaEnRango(3));
		assertEquals(false, rango.estaEnRango(30));
		assertEquals(false, rango.estaEnRango(-3));
	}
 
	@org.junit.jupiter.api.Test
	void numeroDentroRangoInicioCerradoFinAbierto() {
		Rango rango = Rango.crearRangoAbiertoADer(1, 5);
		assertEquals(true, rango.estaEnRango(1));
		assertEquals(false, rango.estaEnRango(5));
		assertEquals(true, rango.estaEnRango(3));
		assertEquals(false, rango.estaEnRango(6));
		assertEquals(false, rango.estaEnRango(0));
	}
	
	@org.junit.jupiter.api.Test
	void rangoCerradoEstaDentroRangoCerrado() {
		Rango rangoGeneral = Rango.crearRangoCerrado(5, 10);
		Rango rangoIgual = Rango.crearRangoCerrado(5, 10);
		Rango rangoMasGrande = Rango.crearRangoCerrado(0, 15);
		Rango rangoMasChico = Rango.crearRangoCerrado(8, 8);
		Rango rangoPorFueraDerecha = Rango.crearRangoCerrado(11, 15);
		Rango rangoPorFueraIzquierda = Rango.crearRangoCerrado(-15, -11);
		
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoIgual));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoMasGrande));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoMasChico));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorFueraDerecha));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorFueraIzquierda));
	}
	@org.junit.jupiter.api.Test
	void rangosAbiertosEstanDentroRangoCerrado() {
		Rango rangoGeneral = Rango.crearRangoCerrado(5, 10);
		Rango rangoIgualAbierto = Rango.crearRangoAbierto(5, 10);
		Rango rangoIgualAbiertoInicio = Rango.crearRangoAbiertoAIzq(5, 10);
		Rango rangoIgualAbiertoFin = Rango.crearRangoAbiertoADer(5, 10);
		Rango rangoMasChico = Rango.crearRangoAbierto(8, 9);
		Rango rangoPorPocoFueraDerecha = Rango.crearRangoAbiertoAIzq(10, 15);
		Rango rangoPorPocoFueraIzquierda = Rango.crearRangoAbiertoADer(0, 5);
		
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoIgualAbierto));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoIgualAbiertoInicio));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoIgualAbiertoFin));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoMasChico));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorPocoFueraDerecha));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorPocoFueraIzquierda));
	}
 
	@org.junit.jupiter.api.Test
	void rangoAbiertoEstaDentroRangoAbierto() {
		Rango rangoGeneral = Rango.crearRangoAbierto(5, 10);
		Rango rangoIgual = Rango.crearRangoAbierto(5, 10);
		Rango rangoMasGrande = Rango.crearRangoAbierto(0, 15);
		Rango rangoMasChico = Rango.crearRangoAbierto(8, 9);
		Rango rangoPorFueraDerecha = Rango.crearRangoAbierto(11, 15);
		Rango rangoPorFueraIzquierda = Rango.crearRangoAbierto(-15, -11);
		
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoIgual));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoMasGrande));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoMasChico));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorFueraDerecha));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoPorFueraIzquierda));
	}
	@org.junit.jupiter.api.Test
	void rangosCerradosEstanDentroRangoAbierto() {
		Rango rangoGeneral = Rango.crearRangoAbierto(5, 10);
		Rango rangoIgualCerrado = Rango.crearRangoCerrado(5, 10);
		Rango rangoIgualCerradoFin = Rango.crearRangoAbiertoAIzq(5, 10);
		Rango rangoIgualCerradoInicio = Rango.crearRangoAbiertoADer(5, 10);
		Rango rangoMasChico = Rango.crearRangoCerrado(8, 9);
		
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoIgualCerrado));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoIgualCerradoFin));
		assertEquals(false, rangoGeneral.rangoQueEstaEnRango(rangoIgualCerradoInicio));
		assertEquals(true, rangoGeneral.rangoQueEstaEnRango(rangoMasChico));
	}
	
	@org.junit.jupiter.api.Test
	void interseccionConRangoCerrado() {
		Rango rangoGeneral = Rango.crearRangoCerrado(4, 8);
		Rango rangoMasGrande = Rango.crearRangoCerrado(0, 10);
		Rango rangoMasChico = Rango.crearRangoCerrado(5, 6);
		Rango rangoPorPocoFueraIzquierda = Rango.crearRangoCerrado(0,4);
		Rango rangoPorPocoFueraDerecha = Rango.crearRangoCerrado(8,15);
		Rango rangoIgualAbierto = Rango.crearRangoAbierto(4, 8);
		Rango rangoDesplazadoIzquierda = Rango.crearRangoAbierto(0, 5);
		Rango rangoDesplazadoDerecha = Rango.crearRangoAbierto(7, 10);
		Rango rangoPorPocoFueraIzquierdaAbierto = Rango.crearRangoAbierto(0,4);
		Rango rangoPorPocoFueraDerechaAbierto = Rango.crearRangoAbierto(8,15);
		Rango rangoFueraIzquierda = Rango.crearRangoAbierto(0,3);
		Rango rangoFueraDerecha= Rango.crearRangoAbierto(10,15);
		
		assertEquals(true, rangoGeneral.hayInterseccion(rangoMasGrande));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoMasChico));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoPorPocoFueraIzquierda));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoPorPocoFueraDerecha));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoIgualAbierto));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoDesplazadoIzquierda));
		assertEquals(true, rangoGeneral.hayInterseccion(rangoDesplazadoDerecha));
		assertEquals(false, rangoGeneral.hayInterseccion(rangoPorPocoFueraIzquierdaAbierto));
		assertEquals(false, rangoGeneral.hayInterseccion(rangoPorPocoFueraDerechaAbierto));
		assertEquals(false, rangoGeneral.hayInterseccion(rangoFueraIzquierda));
		assertEquals(false, rangoGeneral.hayInterseccion(rangoFueraDerecha));
		
	}

}
