package modelo;

import java.time.LocalDate;

public class Entrenamiento  {

	private LocalDate fechaEntrenamiento;
	private String nombreEntrenamiento;
	private int numeroRepeticiones;
	
	public Entrenamiento( LocalDate fechaEntrenamiento, String nombreEntrenamiento,
			int numeroRepeticiones) {
		
		this.fechaEntrenamiento = fechaEntrenamiento;
		this.nombreEntrenamiento = nombreEntrenamiento;
		this.numeroRepeticiones = numeroRepeticiones;
	}
	
	public LocalDate getFechaEntrenamiento() {
		return fechaEntrenamiento;
	}



	public void setFechaEntrenamiento(LocalDate fechaEntrenamiento) {
		this.fechaEntrenamiento = fechaEntrenamiento;
	}



	public String getNombreEntrenamiento() {
		return nombreEntrenamiento;
	}



	public void setNombreEntrenamiento(String nombreEntrenamiento) {
		this.nombreEntrenamiento = nombreEntrenamiento;
	}



	public int getNumeroRepeticiones() {
		return numeroRepeticiones;
	}



	public void setNumeroRepeticiones(int numeroRepeticiones) {
		this.numeroRepeticiones = numeroRepeticiones;
	}

	@Override
	public String toString() {
		return "Entrenamiento [fechaEntrenamiento=" + fechaEntrenamiento + ", nombreEntrenamiento="
				+ nombreEntrenamiento + ", numeroRepeticiones=" + numeroRepeticiones + "]";
	}

}
