package principal;

import java.time.LocalDate;

import java.time.LocalDate;

public class Alumnos implements Comparable<Alumnos>{

	private String nif;
	private String nombre;
	private LocalDate fechaNac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumnos(String nif, String nombre, LocalDate fechaNac, Ciclo ciclo, boolean repetidor) {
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

	@Override
	public int compareTo(Alumnos otro) {
			
		return 0;
			/*if(otro.getCiclo()==this.getCiclo()) 	
			return this.nombre.compareTo(nombre);
			return this.ciclo.compareTo(otro.getCiclo());
			*/
			//return Boolean.compare(otro.repetidor, repetidor);Para booleans de true a false 
			//return otro.getFechaNac().getYear() - this.getFechaNac().getYear(); Para la fecha Fecha de menior a mayor
		}
}


