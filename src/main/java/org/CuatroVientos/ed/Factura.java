package org.CuatroVientos.ed;

import java.util.ArrayList;

public class Factura {
	private ArrayList<Producto> productos;
	
	public Factura() {
		this.productos = new ArrayList<>();
	}
	public void meterProducto(Producto p) {
		productos.add(p);
	}
	
	public float totalFactura() {
		float total = 0;
		for (Producto producto : productos) {
			total += producto.precioTotal();
		}
		return total;
	}
	
	public float aplicarIva(float iva) {
		return (totalFactura() * iva / 100) + totalFactura();
	}
	
	
}
