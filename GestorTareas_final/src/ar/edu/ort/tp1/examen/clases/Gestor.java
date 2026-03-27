package ar.edu.ort.tp1.examen.clases;

import ar.edu.ort.tp1.tdas.implementaciones.ColaNodos;
import ar.edu.ort.tp1.tdas.implementaciones.TareasPorDescripcion;
import ar.edu.ort.tp1.tdas.interfaces.ListaOrdenada;

public class Gestor {
	private ColaNodos<Tarea>[][] tareas = null;

	public Gestor() {

	    tareas = new ColaNodos[Tipo.values().length][Prioridad.values().length];

	    for (int fila = 0; fila < tareas.length; fila++) {
	        for (int columna = 0; columna < tareas[fila].length; columna++) {
	            tareas[fila][columna] = new ColaNodos<>();
	        }
	    }
	}
	public void registrarTarea(Tarea tarea) throws Exception {

		if (tarea == null) {
			throw new Exception("Tarea nula");
		}
		System.out.println("Tarea registrada " + tarea.getTipo() + " - " + tarea.indicador());

		tareas[tarea.getTipo().ordinal()][tarea.getPrioridad().ordinal()].add(tarea);

	}

	public void listarTareasPorDescripcion(Prioridad prioridad) {
		TareasPorDescripcion tareasPorDescripcion = new TareasPorDescripcion();
		ColaNodos<Tarea> tareasIteradas = null;

		int iteradorFila = 0;

		while (iteradorFila < tareas.length) {

			tareasIteradas = tareas[iteradorFila][prioridad.ordinal()];
			extrarTareasParaOrdenarlas(tareasIteradas, tareasPorDescripcion);

			iteradorFila++;
		}

		for (Tarea tareaIterada : tareasPorDescripcion) {
			tareaIterada.mostrar();
		}

	}

	private void extrarTareasParaOrdenarlas(ColaNodos<Tarea> colaTareas, TareasPorDescripcion tareasOrdenadas) {

		Tarea tareaIterada = null;
		colaTareas.add(null);

		tareaIterada = colaTareas.remove();

		while (tareaIterada != null) {

			tareasOrdenadas.add(tareaIterada);
			colaTareas.add(tareaIterada);

			tareaIterada = colaTareas.remove();
		}
	}
}
