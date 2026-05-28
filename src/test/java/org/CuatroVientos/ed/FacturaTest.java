package org.CuatroVientos.ed;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FacturaTest {

	Factura fact;
	
	@BeforeEach
	void setUp() throws Exception {
		fact = new Factura();
	}
	
	@Test
	void testTotalFactura() {
		Producto pan = new Producto("Pan" , 10f, 4);
		Producto pan2 = new Producto("Pan" , 10f, 1);
		fact.meterProducto(pan);
		fact.meterProducto(pan2);
		
		float expected = 50;
		assertEquals(fact.totalFactura(), expected);	
	}
	
	@Test
	void testAplicarIva() {
		Producto pan = new Producto("Pan" , 10f, 4);
		Producto pan2 = new Producto("Pan" , 10f, 1);
		fact.meterProducto(pan);
		fact.meterProducto(pan2);
		
		
		float expected = 55;
		assertEquals(fact.aplicarIva(10), expected);	
	}

}
