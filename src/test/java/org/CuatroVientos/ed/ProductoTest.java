package org.CuatroVientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductoTest {

	Producto prod;
	
	@BeforeEach
	void setUp() throws Exception {
		prod = new Producto("Pan", 10f, 4);
	}
	
	@Test
	void testPrecioTotal() {
		float expected = 40;
		assertEquals(expected, prod.precioTotal());
	}
	
	
}
