package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Principal {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
	ArrayList <Alumnos> alumnos=new  ArrayList<Alumnos>(); 
				
	Scanner teclado=new Scanner(System.in);
				
				
				char opcion;


				do {
					System.out.println("Eliga su opcion del menu");
					System.out.println("Opcion A");			
					System.out.println("Opcion B");
					System.out.println("Opcion C");
					System.out.println("Opcion D");
					System.out.println("Opcion E");
					System.out.println("Opcion F");
					System.out.println("G=salir");
					opcion=teclado.nextLine().charAt(0);

					switch(opcion) {
					case 'A':
						MenuA(alumnos, teclado);
					case 'B':
						MenuB(teclado);
					case 'C':
						MenuC(teclado);
					case 'D':
						MenuC(teclado);
					case 'E':
						MenuC(teclado);
					case 'F':
						MenuC(teclado);
					case 'G':
						MenuC(teclado);
					}

				}while(opcion!='G' && opcion!='g');
				System.out.println("Saliendo...");

			}
			public static void MenuA(ArrayList<Alumnos> alumnos,Scanner teclado) {		
				
				if(alumnos.isEmpty()) {
					System.out.println("AVISO: No hay alumnos introducidos");
					return;
				}
				System.out.println("Introduce el DNI");
				String nif=teclado.nextLine();
				System.out.println("Introduce el nombre ");
				String nombre=teclado.nextLine();
				System.out.println("Introduce la fecha de nacimiento ");
				LocalDate fechaNac=LocalDate.parse(teclado.nextLine(), null);
				System.out.println("Cual es tu ciclo formativo DAM o DAW");
				String cicloFor=teclado.nextLine();
				System.out.println("Introduzca si es repetidor");
				boolean repetidor=Boolean.parseBoolean(teclado.nextLine());
				
				
				
			

			}public static void MenuB(Scanner teclado) {
				
			}
			public static void MenuC(Scanner teclado) {
				
			}public static void MenuE(ArrayList<Alumnos> alumnos,Scanner teclado) {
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
				}
			}
		


