package modelo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import Principal.Profesor;


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,Profesor>profesoresH=new HashMap<>();
		
		Profesor profePrimero=new Profesor(1,"nombre1");
		Profesor profeSegunado=new Profesor(0,"nombre0");
		Profesor profeTercero=new Profesor(2,null);
		Profesor profeCuarto=null;
		
		profesoresH.put("nombre1", profePrimero);
		profesoresH.put("nombre0", profeSegunado);
		profesoresH.put(null, profeTercero);
		profesoresH.put("nombre2", profeCuarto);
		
		System.out.println(profesoresH.isEmpty());
		System.out.println(profesoresH.size());
		
		Iterator<Map.Entry<String,Profesor>> itProfesoresH=profesoresH.entrySet().iterator();
		
		while(itProfesoresH.hasNext()) {
			
			Map.Entry<String,Profesor> nombreProfesor=itProfesoresH.next();
			String nombre=nombreProfesor.getKey();
			Profesor profesor=nombreProfesor.getValue();
			if(profesor!=null) {
			profesor.setCurso(profesor.getCurso()+100);
			}
			System.out.println(profesor+"\n*********");
			itProfesoresH.remove();
		}
		System.out.println(profesoresH.size());
		System.out.println("Despuees de borrar queda esto");
	
		
		Iterator<Map.Entry<String,Profesor>> itProfesoresH2=profesoresH.entrySet().iterator();

		while(itProfesoresH2.hasNext()) {
			
			Map.Entry<String,Profesor> nombreProfesor=itProfesoresH2.next();
			String nombre=nombreProfesor.getKey();
			Profesor profesor=nombreProfesor.getValue();
			System.out.println(profesor+"\n*********");
		}
	}
}
