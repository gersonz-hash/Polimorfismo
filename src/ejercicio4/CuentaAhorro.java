package ejercicio4;

public class CuentaAhorro extends Cuenta{
	private double interes;

	public CuentaAhorro(double saldo, double interes) {
		super(saldo);
		this.interes = interes;
	}

	@Override
	public double depositar(double monto) {
		return saldo+=monto + interes;
	}
	
	}
	

