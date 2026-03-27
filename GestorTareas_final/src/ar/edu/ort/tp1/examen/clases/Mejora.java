package ar.edu.ort.tp1.examen.clases;

public class Mejora extends Tarea {

	private String sistemaMejora;

	public Mejora(Prioridad prioridad, String descripcion, Fecha fechaDeInicio, String sistemaMejora) throws Exception {
		super(prioridad, descripcion, fechaDeInicio);
		this.sistemaMejora = sistemaMejora;
	}

	// -------------------- Override --------------------//

	@Override
	public Tipo getTipo() {
		return Tipo.MEJORA;
	}

	@Override
	public boolean estaVencida() {
		return false;
	}

	@Override
	public boolean indicador() {
	    return false;
	}
	
	// -------------------- Salida por consola --------------------//

	public void mostrarSistemaDeMejora() {
		System.out.println("Se mejorará el sistema " + this.sistemaMejora);
	}

	@Override
	public void mostrar() {
		super.mostrar();
		mostrarSistemaDeMejora();

	}
}
