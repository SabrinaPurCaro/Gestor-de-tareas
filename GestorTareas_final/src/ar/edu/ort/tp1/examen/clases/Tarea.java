package ar.edu.ort.tp1.examen.clases;

public abstract class Tarea implements Mostrable, Vigencia {

	private static final String MSG_PRIORIDAD_INVALIDA = "Prioridad inv�lida";
	private static final String MSG_FECHA_INVALIDA = "Fecha de inicio inv�lida";
	private static final String MSG_DESCRIPCION_INVALIDA = "La descripcion no puede ser nula ni vac�a";

	private Prioridad prioridad;
	private String descripcion;
	private Fecha fechaDeInicio;

	public Tarea(Prioridad prioridad, String descripcion, Fecha fechaDeInicio) throws Exception {
		setPrioridad(prioridad);
		setDescripcion(descripcion);
		setFecha(fechaDeInicio);
	}
	// -------------------- Metodos abstractos --------------------//

	public abstract Tipo getTipo();

	public abstract boolean estaVencida();
	
	public abstract boolean indicador();

	// -------------------- Metodos --------------------//

	public boolean estaVigente() {
		Fecha hoy = Fecha.hoy();
		long diferencia = fechaDeInicio.diasDesde(hoy);
		return diferencia >= 0 && !this.estaVencida();
	}

	// -------------------- Getters y Setters --------------------//

	public void setPrioridad(Prioridad prioridad) throws Exception {
		if (prioridad == null) {
			throw new Exception(MSG_PRIORIDAD_INVALIDA);
		}
		this.prioridad = prioridad;
	}

	public void setDescripcion(String descripcion) throws Exception {
		if (descripcion == null || descripcion.isEmpty()) {
			throw new Exception(MSG_DESCRIPCION_INVALIDA);
		}
		this.descripcion = descripcion;
	}

	public void setFecha(Fecha fechaDeInicio) {
		this.fechaDeInicio = fechaDeInicio;
	}

	public Fecha getFechaDeInicio() {
		return this.fechaDeInicio;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public Prioridad getPrioridad() {
		return this.prioridad;
	}

	// -------------------- Salida por consola --------------------//

	public void mostrarEstadoVencimiento() {
		if (estaVencida() == false) {
			System.out.print("No esta vencida");
		} else {
			System.out.print("Está vencida");
		}
	}

	public void mostrar() {
		System.out.print(getTipo() + " - Descripcion: " + getDescripcion() + " - Prioridad: " + getPrioridad()
				+ " - Fecha de inicio: " + getFechaDeInicio() + " - ");
		mostrarEstadoVencimiento();
		System.out.println(" - ");
	}
}
