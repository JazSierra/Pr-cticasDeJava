package PymePedidos;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CamionetaTest {
	Camioneta c1;
	
	//PRUEBAS CONSTRUCTOR
	@BeforeEach
	void crear() {
		c1 = new Camioneta(10);
	}
	
	@Test
	void inicializarConCombustibleNormal() {
		assertEquals(10, c1.getCombustible(), 0.01);
	}

	@Test
	void inicializarConCombustibleMayorAlLimite() {
		c1 = new Camioneta(100);
		assertEquals(c1.getCombustibleMax(), c1.getCombustible(), 0.01); 
		//el tercer parametro es el margen de error aceptable para que sean distintos
		//esto ocurre porque assert tiene problemas para manejar diferencias entre dos doubles que no son ctes
	}
	
	//PRUEBAS CARGAR
	@Test
	void puedeCargarPaquete() {
		Paquete p1 = new Paquete(10, 10);
		assertTrue(c1.cargarPaquete(p1));
	}
	
	@Test
	void noCargaPaqueteCantidadSuperada() {
		Paquete p1;
		for(int i=0;i<c1.getCantidadPedidosMax();i++) {
			p1 = new Paquete(10, 0.5);
			assertTrue(c1.cargarPaquete(p1));
		}
		p1 = new Paquete(10, 0.5);
		assertFalse(c1.cargarPaquete(p1));
	}
	
	@Test
	void noCargaPaquetePeso() {
		Paquete p1 = new Paquete(11, 10);
		assertFalse(c1.cargarPaquete(p1));
	}

	@Test
	void noCargaPaqueteDist() {
		Paquete p1 = new Paquete(11, -10);
		assertFalse(c1.cargarPaquete(p1));
	}
	
	@Test
	void noCargaPaqueteNull() {
		assertFalse(c1.cargarPaquete(null));
	}
	
	//PRUEBAS NAFTA
	@Test
	void noAlcanzaLaNafta() {
		Paquete p1 = new Paquete(10, 101);
		assertFalse(c1.cargarPaquete(p1));
	}
	
	@Test
	void apenasAlcanzaLaNafta() {
		Paquete p1 = new Paquete(10, 99);
		assertTrue(c1.cargarPaquete(p1));
	}
	
	//PRUEBAS ENTREGA
	@Test
	public void entregarSinHaberCargado() {
		assertFalse(c1.entregar());
	}

	@Test
	public void entregarValidoUsandoElMaxPaquetes() {
		Paquete p1;
		Paquete[] paquetes;
		for(int i=0;i<c1.getCantidadPedidosMax();i++) {
			p1 = new Paquete(10, 1);
			c1.cargarPaquete(p1);
		}
		paquetes = c1.getPaquetesEnEnvio();
		assertTrue(c1.entregar());
		for(int i=0;i<c1.getCantidadPedidosMax();i++) {
			assertEquals(null, paquetes[i]);
		}
		assertEquals(9.9, c1.getCombustible(), 0.01);
	}

}
