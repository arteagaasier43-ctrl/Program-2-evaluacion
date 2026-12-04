package principal;

import java.time.LocalDate;

public class Alumnos {

	private String nif;
	private String nombre;
	private LocalDate fechaNac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumnos(String nif, String nombre, LocalDate fechaNac, Enum Ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechaNac = fechaNac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getDni() {
		return nombre;
	}

	public void setDni(String dni) {
		this.nombre = dni;
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public LocalDate setFechaNac(LocalDate fechaNac) {
		return this.fechaNac = fechaNac;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	@Override
	public String toString() {
		return "Alumnos [nif=" + nif + ", nombre=" + nombre + ", fechaNac=" + fechaNac + ", ciclo=" + ciclo + ", repetidor="
				+ repetidor + "]";
	}	
}


