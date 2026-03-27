package ar.edu.ort.tp1.examen.clases;

public class Auditoria extends Tarea {

	private Fecha fechaVencimiento;
	private boolean esExterna;

	public Auditoria(Prioridad prioridad, String descripcion, Fecha fechaDeInicio, Fecha fechaVencimiento,
			boolean esExterna) throws Exception {
		super(prioridad, descripcion, fechaDeInicio);
		setFechaVencimiento(fechaVencimiento);
		this.esExterna = esExterna;
	}

	// -------------- Getters y Setters ------------

	public Fecha getFechaVencimiento() {
		return fechaVencimiento;
	}
	
	public void setFechaVencimiento(Fecha fechaVencimiento) throws Exception {
	    if (!fechaVencimiento.esPosteriorA(getFechaDeInicio())) {
	        throw new Exception("Fecha de vencimiento inválida");
	    }
	    this.fechaVencimiento = fechaVencimiento;
	}
	
	

	// -------------------- Override --------------------//

	@Override
	public Tipo getTipo() {
		return Tipo.AUDITORIA;
	}

	@Override
	public boolean estaVencida() {
		// Si la fecha de vencimiento NO es posterior a hoy → está vencida
		return !Fecha.fechaPosteriorAHoy(this.fechaVencimiento);
	}
	
	@Override
	public boolean indicador() {
	    return esExterna || getPrioridad() == Prioridad.BAJA;
	}
	
	// -------------------- Salida por consola --------------------//

	public void mostrarEstadoExterna() {
	    if (esExterna) {
	        System.out.println("Externa");
	    } else {
	        System.out.println("Interna");
	    }
	}
	
	@Override
	public void mostrar() {
		super.mostrar();
		mostrarEstadoExterna();
	}

}
