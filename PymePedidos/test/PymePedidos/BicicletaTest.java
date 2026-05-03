package PymePedidos;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class BicicletaTest {

	@Test
	void cargaValida() {
		Paquete p1 = new Paquete(5,3);
		Bicicleta b1 = new Bicicleta();
		
		assertTrue(b1.cargarPaquete(p1));
	}

	@Test
	void paqueteValido() {
		Paquete p1 = new Paquete(5,3);
		Bicicleta b1 = new Bicicleta();
		
		b1.cargarPaquete(p1);
		
		assertTrue(b1.entregar());
	}
	@Test
	void paqueteInvalidoDistancia() {
		Paquete p1 = new Paquete(6,3);
		Bicicleta b1 = new Bicicleta();
		
		b1.cargarPaquete(p1);
		
		assertFalse(b1.entregar());
	}
	@Test
	void paqueteInvalidoPeso() {
		Paquete p1 = new Paquete(5,4);
		Bicicleta b1 = new Bicicleta();
		
		b1.cargarPaquete(p1);
		
		assertFalse(b1.entregar());
	}
	@Test
	void paqueteInvalidoPorAmbos() {
		Paquete p1 = new Paquete(6,5);
		Bicicleta b1 = new Bicicleta();
		
		b1.cargarPaquete(p1);
		
		assertFalse(b1.entregar());
	}
	@Test
	void paqueteInvalidoPorNeg() {
		Paquete p1 = new Paquete(-6,-5);
		Bicicleta b1 = new Bicicleta();
		
		b1.cargarPaquete(p1);
		
		assertFalse(b1.entregar());
	}
}
