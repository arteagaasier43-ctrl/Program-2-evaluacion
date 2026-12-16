package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {   	
    	
    	
    	
        ArrayList<Alumnos> alumnos = new ArrayList<Alumnos>();
 
        
        Scanner teclado = new Scanner(System.in);
        
        alumnos.add(new Alumnos("nif1", "Asier",LocalDate.parse("2008-01-01"),Ciclo.DAM, true));
        alumnos.add(new Alumnos("nif2", "Alba",LocalDate.parse("2007-01-01"),Ciclo.DAW, false));       
        alumnos.add(new Alumnos("nif3", "Xabier",LocalDate.parse("2020-01-01"),Ciclo.DAM, true));
        
        for(Alumnos fecha:alumnos) {
        	System.out.println(fecha.toString());
        }
        Collections.sort(alumnos);
        
        
        for(Alumnos fecha:alumnos) {
        	System.out.println(fecha.toString());
        }
        	
        	
        char opcion;

        do {
            System.out.println("Elija su opcion del menu");
            System.out.println("Opcion A - Alta alumno");
            System.out.println("Opcion B - Listado alumnos");
            System.out.println("Opcion C - Listado informacion");
            System.out.println("Opcion D - Modificar datos");
            System.out.println("Opcion E -");
            System.out.println("Opcion F");
            System.out.println("G = salir");

            String entrada = teclado.nextLine().trim().toUpperCase();
            opcion = entrada.isEmpty() ? ' ' : entrada.charAt(0);

            switch (opcion) {
                case 'A':
                    MenuA(alumnos, teclado);
                    break;
                case 'B':
                    MenuB(alumnos,teclado);
                    break;
                case 'C':
                    MenuC(teclado);
                    break;
                case 'D':
                	MenuD(alumnos,teclado);
                    break;
                case 'E':
                	MenuE(alumnos, teclado);
                    break;
                case 'F':
                	MenuF(alumnos,teclado);
                    break;
                case 'G':
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (opcion != 'G');
    }

    public static void MenuA(ArrayList<Alumnos> alumnos, Scanner teclado) {
        System.out.println("Introduce el DNI");
        String nif = teclado.nextLine();

        System.out.println("Introduce el nombre");
        String nombre = teclado.nextLine();

        System.out.println("Introduce la fecha de nacimiento (YYYY-MM-DD)");
        LocalDate fechaNac = LocalDate.parse(teclado.nextLine());

        System.out.println("Cual es tu ciclo formativo DAM o DAW");
        String ciclo = teclado.nextLine().trim().toUpperCase();

        System.out.println("Introduzca si es repetidor (true/false)");
        boolean repetidor = Boolean.parseBoolean(teclado.nextLine());

        Alumnos registro = new Alumnos(nif, nombre, fechaNac, Ciclo.valueOf(ciclo), repetidor);

        alumnos.add(registro);
        System.out.println("Alumno guardado correctamente. Total: " + alumnos.size());
    

			

	}public static void MenuB(ArrayList<Alumnos> alumnos ,Scanner teclado) {
				if(alumnos.isEmpty()) {
					System.out.println("AVISO: No hay alumnos introducidos");	
				}
				ListIterator <Alumnos> itAlumno=alumnos.listIterator();
				while(itAlumno.hasNext()) {
					Alumnos alumno=itAlumno.next();
				System.out.println(alumnos);	
					
				}
				
				
	}public static void MenuC(Scanner teclado) {
				
				
				
				
	}public static void MenuD(ArrayList<Alumnos> alumnos,Scanner teclado){
				
				if(alumnos.isEmpty()) {
					System.out.println("AVISO: No hay alumnos introducidos");					
				}else {
					System.out.println("Que quieres modificar\n"
							+ "nif");
					String respuesta=teclado.nextLine();
				if(respuesta=="nif") {
						
						
						System.out.println("Introduce el nif a modificar");
							String nifModif=teclado.nextLine();
							for(int i=0;i<alumnos.size();i++) {
								
								if(alumnos.get(i).equals(nifModif)) {
									System.out.println("Introduce el nuevo dni");
										
								}
							}
						}
					}
				
				
	}public static void MenuE(ArrayList<Alumnos> alumnos,Scanner teclado) {
				if(alumnos.isEmpty()) {
					System.out.println("AVISO: No hay alumnos introducidos");					
				}
				System.out.println("Introduce la edad del alumno");
			
	}public static void MenuF(ArrayList<Alumnos> alumnos ,Scanner teclado){
				teclado.nextLine();
				System.out.println("Introduce el nif del alumno a dar de baja ");
				String nifBaja=teclado.nextLine();
				
				ListIterator <Alumnos> itAlumno=alumnos.listIterator();
				
				while(itAlumno.hasNext()) {
					Alumnos alumno=itAlumno.next();
					
					
				}
				
	}
		
}
		


