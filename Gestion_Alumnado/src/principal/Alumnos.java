package principal;

import java.time.LocalDate;

public class Alumnos implements Comparable<Alumnos>{

    private String nif;
    private String nombre;
    private LocalDate fechaNacimiento;
    private Ciclo ciclo;
    private boolean repetidor;

    public Alumnos(String nif, String nombre, LocalDate fechaNacimiento,
                  Ciclo ciclo, boolean repetidor) {
        this.nif = nif;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.ciclo = ciclo;
        this.repetidor = repetidor;
    }

    public String getNif() {
        return nif;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public Ciclo getCiclo() {
        return ciclo;
    }

    public boolean isRepetidor() {
        return repetidor;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setRepetidor(boolean repetidor) {
        this.repetidor = repetidor;
    }

    @Override
    public String toString() {
        return "NIF: " + nif +
                "\nNombre: " + nombre +
                "\nFecha de nacimiento: " + fechaNacimiento +
                "\nCiclo: " + ciclo +
                "\nRepetidor: " + repetidor;
    }

	public int compareTo1(Alumnos otro) {
		// TODO Auto-generated method stub
		return this.nombre.compareToIgnoreCase(otro.nombre);
	}

	@Override
	public int compareTo(Alumnos o) {
		// TODO Auto-generated method stub
		return 0;
	}

/*	@Override
	public int compareTo(Alumno o) {
		// por años - de menor a mayor
		// return o.getFechaNacimiento().getYear()-this.getFechaNacimiento().getYear();
		// por ciclo realizado, y si son iguales, por nombre
		/*if (o.getCiclo()==this.getCiclo())
			return this.nombre.compareToIgnoreCase(o.nombre);
		return this.ciclo.compareTo(o.getCiclo()); // Compara el orden en que se escriben los valores del enumerado
	
		return Boolean.compare(repetidor, o.isRepetidor()); // primero los false
		}*
		//*if(otro.getCiclo()==this.getCiclo()) 	
	return this.nombre.compareTo(nombre);
	return this.ciclo.compareTo(otro.getCiclo());
	*/
	//return Boolean.compare(otro.repetidor, repetidor);Para booleans de true a false 
	//return otro.getFechaNac().getYear() - this.getFechaNac().getYear(); Para la fecha Fecha de menior a mayor
}
