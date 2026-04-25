package ejercicio8;

public class ProductoDigital extends Producto {
	private int existencia;
	private String tamaño;
	
	public ProductoDigital(String nombre, double precio, int existencia, String tamaño) {
		super(nombre, precio);
		this.existencia = existencia;
		this.tamaño = tamaño;
	}

	@Override
	public void mostrarDescripcion() {
		super.mostrarDescripcion();
		System.out.println("Existencia: "+existencia);
		System.out.println("Tamaño: "+tamaño);
	}

	
	
}
