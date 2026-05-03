package paquete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContadorGanadoTest {
	//CTRL + CLICK SOBRE LA FUNCION PARA VER EL DETALLE
	//CTRL + ESPACIO MIENTRAS ESCRIBÍS PARA ACCEDER A LA PANTALLA DEL AUTOCOMPLETADO
	
	ContadorGanado contadorGanado; //se crea una variable compartida por todos los metodos
	//si la creara dentro de "creacionContadorGanado", esa variable es local y no puede ser vista x el resto de metodos
	
	@BeforeEach //se ejecuta antes de cada test
	void creacionDeContadorGanado() {
		//se declara dentro de este metodo para que cada prueba empiece inicializada en 0
		//asi las pruebas son autosuficientes
		contadorGanado = new ContadorGanado();
	}
	
	
	@Test
	void comienzaEnCero() { 
		/* TODA PRUEBA DEBE CUMPLIR CON LAS 4 A
		 * Arrange		-> Inicializar
		 * Act			-> Ejecutar
		 * Assert		-> Comprobar
		 * Annihilate	-> Aniquilar
		 * TODAS LAS PRUEBAS SON VOID
		*/
		
		//ARRANGE
		//ContadorGanado contadorGanado;
		
		//ACT
		//contadorGanado = new ContadorGanado();
		
		//ASSERT
		int esperado = 0;
		int obtenido = contadorGanado.mostrar();
		assertEquals(esperado, obtenido, "Error. Comenzó con un valor distinto a cero....");
		
		//ANNIHILATE
		
	}
	
	@Test
	void incrementaDeAUno() {
		//ARRANGE
		//ContadorGanado contadorGanado = new ContadorGanado();
		
		//ACT
		contadorGanado.incrementar();
		
		//ASSERT
		int esperado = 1;
		int obtenido = contadorGanado.mostrar();
		assertEquals(esperado, obtenido, "Error en el método incrementar....");
		
		//ANNIHILATE
		
	}
	
	@Test
	void reiniciarDespuesDe9999() {
		//es mucho mas conveniente que se haga la pregunta con un valor esperado 2 en vez de 0
		//ya que, si incrementar anda mal, el valor final puede ser 0 igualmente
		
		//ACT
		for(int i = 0; i<10002 ; i++) {
			contadorGanado.incrementar();
		}
		
		//ASSERT
		int esperado = 2;
		int obtenido = contadorGanado.mostrar();
		assertEquals(esperado, obtenido, "Error. Es un valor distinto a cero....");
	
	}

}
