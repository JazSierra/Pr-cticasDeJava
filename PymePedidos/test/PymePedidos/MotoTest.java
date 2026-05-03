package PymePedidos;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MotoTest {

	@Test
	void motoPuedeCargarPaquete() {
		Paquete p1 = new Paquete(10, 10);
		Moto m1 = new Moto(10);

		assertTrue(m1.cargarPaquete(p1));

	}

	@Test
	void motoNoCargaPaquetePeso() {
		Paquete p1 = new Paquete(11, 10);
		Moto m1 = new Moto(10);

		assertFalse(m1.cargarPaquete(p1));

	}

	@Test
	void motoNoCargaPaqueteDist() {
		Paquete p1 = new Paquete(11, -10);
		Moto m1 = new Moto(10);

		assertFalse(m1.cargarPaquete(p1));

	}

	@Test
	void NoAlcanzaLaNasta() {
		Paquete p1 = new Paquete(10, 10);
		Moto m1 = new Moto(0.01);

		assertFalse(m1.cargarPaquete(p1));

	}
}
