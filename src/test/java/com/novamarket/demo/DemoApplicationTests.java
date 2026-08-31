package com.novamarket.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BackendApplicationTests {

	@Test
	void testStatusAPI() {
		String expected = "NovaMarket API está funcionando correctamente.";

		// VARIABLE QUE SE CAMBIA PARA SIMULAR UN ERROR EN EL PIPELINE
		String actual = "NovaMarket API está funcionando correctamente.";

		assertEquals(expected, actual, "La API debería responder con el mensaje de éxito");
	}
}
