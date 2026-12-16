package Principal;

public class Profesor {


	private String nombre;
	private int curso;
	
	
	public Profesor(int curso, String nombre) {
		super();
		this.curso = curso;
		this.nombre = nombre;
	}
	
	public int getCurso() {
		return curso;
	}
	public void setCurso(int curso) {
		this.curso = curso;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@Override
	public String toString() {
		return "Profesor [curso=" + curso + ", nombre=" + nombre + "]";
	}
}
