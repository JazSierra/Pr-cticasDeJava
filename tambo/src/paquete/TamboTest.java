package paquete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TamboTest {
	Tambo tambo;
	
	@BeforeEach
	void crear() {
		tambo = new Tambo();
	}
	
	@Test
	void obtenerTotalVacio() {
		assertEquals(0, tambo.totalProducido());
	}
	
	@Test
	void obtenerPromedioDeCeroOrdeñadas() {
		assertEquals(0, tambo.getPromedioLitros());
	}
	
	@Test
	void registrarOrdeñadaNegativa() {
		assertEquals(false, tambo.registrarOrdeñada(-1));
		assertEquals(0, tambo.totalProducido());
	}
	
	@Test
	void obtenerPromedioNoNulo() {
		
		for(int i = 0; i < 3 ; i++) {
			tambo.registrarOrdeñada(10);			
		}
		
		for(int i = 0; i < 5 ; i++) {
			tambo.registrarOrdeñada(100);			
		}
		
		assertEquals(66.25, tambo.getPromedioLitros());
	}
	
	@Test
	void registrarOrdeñadaYObtenerTotalProducido() {
		
		tambo.registrarOrdeñada(10.5);			
		assertEquals(10.5, tambo.totalProducido());
	}

}
