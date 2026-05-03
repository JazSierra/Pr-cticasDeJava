package paquete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CuentaCorrienteTest {
	CuentaCorriente CC;
	
	@BeforeEach
	void crear() {
		CC = new CuentaCorriente(100);
	}
	
	//PRUEBAS EXTRAER
	@Test
	void extraerValidoUsandoSaldoDisponible() {
		CC.depositar(50);
		assertTrue(CC.extraer(50));
	}
	
	@Test
	void extraerValidoUsandoDescubierto() {
		CC.depositar(50);
		assertTrue(CC.extraer(150));
	}
	
	@Test
	void extraerInvalidoMontoSuperaSaldoTotalDisponible() {
		assertFalse(CC.extraer(150));
	}
	
	@Test
	void extraerInvalidoMontoNegativo() {
		assertFalse(CC.extraer(-1));
	}
	
	@Test
	void extraerDescubierto() {
		assertTrue(CC.extraer(100));
	}
	
	//PRUEBAS DEPOSITAR
	
	@Test
	void depositarValorNulo() {
		assertFalse(CC.depositar(0));
	}
	
	@Test
	void depositarValorNegativo() {
		assertFalse(CC.depositar(-500));
	}
	
	@Test
	void depositarMontoMayorALaDeuda() {
		CC.depositar(100);
		CC.extraer(199);
		assertTrue(CC.depositar(150));
		assertEquals(100, CC.getDescubiertoDisponible());
		assertEquals(51, CC.consultarSaldo());
	}
	
	@Test
	void depositarMontoMenorALaDeuda() {
		CC.depositar(100);
		CC.extraer(200);
		assertTrue(CC.depositar(60));
		assertEquals(60, CC.getDescubiertoDisponible());
		assertEquals(0, CC.consultarSaldo());
	}
	
	@Test
	void depositarSinDeuda() {
		assertTrue(CC.depositar(150));
		assertEquals(100, CC.getDescubiertoDisponible());
		assertEquals(150, CC.consultarSaldo());
	}
	
	@Test
	void depositarDeudaTotal() {
		CC.extraer(100);
		assertTrue(CC.depositar(100));
		assertEquals(100, CC.getDescubiertoDisponible());
		assertEquals(0, CC.consultarSaldo());
	}
	
	//PRUEBAS TRANSFERIR
	
	@Test
	void transferirValidoUsandoDescubierto() {
		CuentaCorriente destino = new CuentaCorriente(100);
		assertTrue(CC.transferir(50, destino));
		assertEquals(50, destino.consultarSaldo());
		assertEquals(50, CC.getDescubiertoDisponible());
		assertEquals(0, CC.consultarSaldo());
	}
	
	@Test
	void transferirValidoUsandoSaldo() {
		CuentaCorriente destino = new CuentaCorriente(100);
		CC.depositar(100);
		assertTrue(CC.transferir(100, destino));
		assertEquals(100, destino.consultarSaldo());
		assertEquals(0, CC.consultarSaldo());
		assertEquals(100, CC.getDescubiertoDisponible());
	}
	
	@Test
	void transferirInvalidoPorMontoElevado() {
		CuentaCorriente destino = new CuentaCorriente(100);
		assertFalse(CC.transferir(101, destino));
	}
	
	@Test
	void transferirInvalidoPorMontoNegativo() {
		CuentaCorriente destino = new CuentaCorriente(100);
		assertFalse(CC.transferir(-1, destino));
	}
	
	@Test
	void transferirInvalidoPorMontoNulo() {
		CuentaCorriente destino = new CuentaCorriente(100);
		assertFalse(CC.transferir(0, destino));
	}
	
	@Test
	void transferirValidoACuentaDeAhorroUsandoSaldo() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		CC.depositar(100);
		assertTrue(CC.transferir(100, destino));
		assertEquals(100, destino.consultarSaldo());
		assertEquals(0, CC.consultarSaldo());
		assertEquals(100, CC.getDescubiertoDisponible());
	}

	@Test
	void transferirValidoACuentaDeAhorroUsandoDescubierto() {
		CuentaDeAhorro destino = new CuentaDeAhorro();
		assertTrue(CC.transferir(50, destino));
		assertEquals(50, destino.consultarSaldo());
		assertEquals(0, CC.consultarSaldo());
		assertEquals(50, CC.getDescubiertoDisponible());
	}
}
