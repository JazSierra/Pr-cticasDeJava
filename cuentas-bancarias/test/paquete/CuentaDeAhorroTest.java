package paquete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CuentaDeAhorroTest {
	CuentaDeAhorro CA;
	
	@BeforeEach
	void crear() {
		CA = new CuentaDeAhorro();
		CA.depositar(1000);
	}
	
	//PRUEBAS EXTRAER
	@Test
	void extraerValidoSinAhorro() {
		assertTrue(CA.extraer(1000));
		assertEquals(0, CA.consultarSaldo());
	}
	
	@Test
	void extraerValidoConAhorro() {
		CA.ahorrar(500);
		assertTrue(CA.extraer(450));
		assertEquals(50, CA.consultarSaldo());
	}
	
	@Test
	void extraerInvalidoMontoExcesivo() {
		assertFalse(CA.extraer(1001));
	}
	
	@Test
	void extraerInvalidoMontoNulo() {
		assertFalse(CA.extraer(0));
	}
	
	//PRUEBAS DEPOSITAR
	@Test
	void depositarValidoSinAhorro() {
		assertTrue(CA.depositar(1000));
		assertEquals(2000, CA.consultarSaldo());
	}
	
	@Test
	void depositarValidoConAhorro() {
		CA.ahorrar(1000);
		assertTrue(CA.depositar(1000));
		assertEquals(1000, CA.consultarSaldo());
	}
	
	@Test
	void depositarInvalidoConMontoNulo() {
		assertFalse(CA.depositar(0));
	}
	
	@Test
	void depositarInvalidoConMontoNegativo() {
		assertFalse(CA.depositar(-1));
	}
	
	//PRUEBAS AHORRAR
	@Test
	void ahorrarValidoSobreMontoTotal() {
		assertTrue(CA.ahorrar(1000));
		assertEquals(1000, CA.getAhorro());
		assertEquals(0, CA.consultarSaldo());
	}
	
	@Test
	void ahorrarValidoSobreMontoParcial() {
		assertTrue(CA.ahorrar(500));
		assertEquals(500, CA.getAhorro());
		assertEquals(500, CA.consultarSaldo());
	}
	
	@Test
	void ahorrarInvalidoPorMontoNulo() {
		assertFalse(CA.ahorrar(0));
	}
	
	@Test
	void ahorrarInvalidoPorMontoNegativo() {
		assertFalse(CA.ahorrar(-10));
	}
	
	@Test
	void ahorrarInvalidoPorMontoMayorAlDeposito() {
		assertFalse(CA.ahorrar(1001));
	}
	
	//PRUEBAS REINTEGRAR
	@Test
	void reintegrarValidoMontoTotalAhorrado() {
		CA.ahorrar(500);
		assertTrue(CA.reintegrar(500));
		assertEquals(0, CA.getAhorro());
		assertEquals(1000, CA.consultarSaldo());
	}
	
	@Test
	void reintegrarValidoMontoParcialAhorrado() {
		CA.ahorrar(500);
		assertTrue(CA.reintegrar(100));
		assertEquals(400, CA.getAhorro());
		assertEquals(600, CA.consultarSaldo());
	}
	
	@Test
	void reintegrarInvalidoMontoMayorAlAhorrado() {
		CA.ahorrar(500);
		assertFalse(CA.reintegrar(501));
	}
	
	@Test
	void reintegrarInvalidoMontoNulo() {
		CA.ahorrar(500);
		assertFalse(CA.reintegrar(0));
	}
	
	@Test
	void reintegrarInvalidoMontoNegativo() {
		CA.ahorrar(500);
		assertFalse(CA.reintegrar(-1));
	}
	
	//PRUEBAS TRANSFERIR
	
	@Test
	void transferirValidoSinAhorro() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		assertTrue(CA.transferir(500, destino));
		assertEquals(500, destino.consultarSaldo());
		assertEquals(500, CA.consultarSaldo());
		assertEquals(0, CA.getAhorro());
	}
	
	@Test
	void transferirValidoConAhorro() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		CA.ahorrar(500);
		assertTrue(CA.transferir(500, destino));
		assertEquals(500, destino.consultarSaldo());
		assertEquals(0, CA.consultarSaldo());
		assertEquals(500, CA.getAhorro());
	}
	
	@Test
	void transferirInvalidoPorAhorro() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		CA.ahorrar(1000);
		assertFalse(CA.transferir(1, destino));
	}
	
	@Test
	void transferirInvalidoPorMontoElevado() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		assertFalse(CA.transferir(1001, destino));
	}
	
	@Test
	void transferirInvalidoPorMontoNegativo() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		assertFalse(CA.transferir(-1, destino));
	}
	
	@Test
	void transferirInvalidoPorMontoNulo() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		assertFalse(CA.transferir(0, destino));
	}
	
	@Test
	void transferirValidoACuentaCorrienteSinAhorro() {
		CuentaCorriente destino = new CuentaCorriente(100);
		assertTrue(CA.transferir(1000, destino));
		assertEquals(1000, destino.consultarSaldo());
		assertEquals(0, CA.consultarSaldo());
	}

	@Test
	void transferirValidoACuentaCorrienteConAhorro() {
		CuentaCorriente destino = new CuentaCorriente(100);
		CA.ahorrar(500);
		assertTrue(CA.transferir(500, destino));
		assertEquals(500, destino.consultarSaldo());
		assertEquals(0, CA.consultarSaldo());
		assertEquals(500, CA.getAhorro());
	}
}
