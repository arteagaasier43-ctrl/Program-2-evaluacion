package principal;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Iterator;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
HashMap<String,Alumnos>alumnosH=new HashMap<String,Alumnos>();
    	
    	Alumnos alumnoPrimero=new Alumnos("nif1","nombre",LocalDate.parse("2000-01-01"),Ciclo.DAM,true);
    	Alumnos alumnoSegunado=new Alumnos("nif2","nombre2",LocalDate.parse("2000-11-01"),Ciclo.DAW,false);
    	
    	alumnosH.put("nif",alumnoPrimero);
    	alumnosH.put("nif2",alumnoSegunado);
    	
    	Iterator<HashMap.Entry<String,Alumnos>>itAlumnosH=alumnosH.entrySet().iterator();
    	while(itAlumnosH.hasNext()) {
    		HashMap.Entry<String,Alumnos>  parejaClaveValor=itAlumnosH.next();
    		String nif=parejaClaveValor.getKey();
    		Alumnos alumno=parejaClaveValor.getValue();
    		System.out.println(alumno);
    		
    	}
	}

}
