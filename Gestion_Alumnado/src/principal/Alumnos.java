package principal;

public class Alumnos {

	private String dni;
	private int fechaNac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumnos(String dni, int fechaNac, Ciclo ciclo, boolean repetidor) {
		super();
		this.dni = dni;
		this.fechaNac = fechaNac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public int getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(int fechaNac) {
		this.fechaNac = fechaNac;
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
		return "Alumnos [dni=" + dni + ", fechaNac=" + fechaNac + ", ciclo=" + ciclo + ", repetidor=" + repetidor + "]";
	}
}
