package modelo;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;



public class Cliente extends Persona {

	private LocalDate fechaAlta;
	private int contador=100;
	private HashMap<String,Persona>personaH=new HashMap<String,Persona>();
	
	public Cliente(String dni, String nombre, LocalDate fechaAlta) {
		super(dni, nombre);
		this.fechaAlta = fechaAlta;
		this.contador = contador;
		this.personaH = personaH;
	}
		public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public int getContador() {
		return contador;
	}

	public void setContador(int contador) {
		this.contador = contador;
	}
	public HashMap<String, Persona> getPersonaH() {
		return personaH;
	}

	public void setPersonaH(HashMap<String, Persona> personaH) {
		this.personaH = personaH;
	}
	public void agregarEntrenamiento() {
		
	}
		
	@Override
	public void visualizar() {
		// TODO Auto-generated method stub
		System.out.println("Cliente");
		System.out.println("DNI :"+ getDni());
		System.out.println("Nombre :"+ getNombre());
		
		System.out.println();
		
		Iterator<HashMap.Entry<String,Persona>>itPersonaH=personaH.entrySet().iterator();
    	
		while(itPersonaH.hasNext()) {
			
    		HashMap.Entry<String,Persona>  parejaClaveValor=itPersonaH.next();
    		String nif=parejaClaveValor.getKey();
    		Persona persona=parejaClaveValor.getValue();
    		System.out.println(persona);
    		
    	}
	}
}
