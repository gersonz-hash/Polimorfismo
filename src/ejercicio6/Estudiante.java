package ejercicio6;

public class Estudiante extends Persona {
	private String carnet, carrera;

	public Estudiante(String carnet, String carrera) {
		this.carnet = carnet;
		this.carrera = carrera;
	}

	@Override
	public void presentarse() {
		super.presentarse();
		System.out.println("Carnet: "+carnet);
		System.out.println("Carrera: "+carrera);
	}

	
	
	
}
