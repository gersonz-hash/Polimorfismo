package ejercicio4;

public class Cuenta {
	protected double saldo;

	public Cuenta(double saldo) {
		this.saldo = saldo;
	}
	public double depositar(double monto) {
		return saldo += monto;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
}
