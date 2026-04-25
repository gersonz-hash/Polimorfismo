package ejercicio10;

public class TrabajadorPorHora extends Trabajador{
	private int horasTrabajadas;
	private double pagoHora;
	
	public TrabajadorPorHora(int horasTrabajadas, double pagoHora) {
		this.horasTrabajadas = horasTrabajadas;
		this.pagoHora = pagoHora;
	}
	@Override
	public double calcularPago() {
		return horasTrabajadas * pagoHora;
	}
	
	
}
