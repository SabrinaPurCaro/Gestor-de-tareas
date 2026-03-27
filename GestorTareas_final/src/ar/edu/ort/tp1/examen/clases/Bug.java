package ar.edu.ort.tp1.examen.clases;

public class Bug extends Tarea {

	private Fecha fechaVencimiento;
	private boolean esCritico;

	public Bug(Prioridad prioridad, String descripcion, Fecha fechaDeInicio, Fecha fechaVencimiento, boolean esCritico)
			throws Exception {
		super(prioridad, descripcion, fechaDeInicio);
		setFechaVencimiento(fechaVencimiento);
		this.esCritico = esCritico;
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
		return Tipo.BUG;
	}

	@Override
	public boolean estaVencida() {
		Fecha hoy = Fecha.hoy();
		int MAX_DIAS = 10;
		boolean retorno = false;

		// BUG CRÍTICO → vence si la fecha NO es posterior a hoy
		if (this.esCritico) {
			retorno = !Fecha.fechaPosteriorAHoy(this.fechaVencimiento);
		} else {
			// BUG NO CRÍTICO → vence 10 días después
			long dias = this.fechaVencimiento.diasDesde(hoy);
			retorno = dias < -MAX_DIAS;
		}

		return retorno;
	}
	
	@Override
	public boolean indicador() {
	    return esCritico;
	}

	// -------------------- Salida por consola --------------------//

	public void mostrarEstadoCritico() {
		if (esCritico == true) {
			System.out.println("El bug es crítico");
		} else {
			System.out.println("El bug no es crítico");
		}
	}

	@Override
	public void mostrar() {
		super.mostrar();
		mostrarEstadoCritico();
	}
}
