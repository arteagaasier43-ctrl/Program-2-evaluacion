package Principal;

import java.util.ArrayList;
import java.util.Scanner;

import ReinoMedieval.Ataque;
import ReinoMedieval.Campesino;
import ReinoMedieval.Mago;
import ReinoMedieval.Personaje;
import ReinoMedieval.Soldado;

public class Main {

	public static void main(String[] args) {
		ArrayList<Personaje> personajeAL=new ArrayList<Personaje>();

		for(int u=0;u<4;u++) {
			personajeAL.add(new  Campesino("campesino"+u,5,55,"hoz",20));
		}System.out.println();
		
		
		
		personajeAL.remove(1);
		
		for(int contador=0;contador<personajeAL.size();contador++) {
			if(personajeAL.get(contador)!=null) {
				
			}else {
				
			}
		}
		
		
		System.out.println("Numero "+Personaje.getNumeroPersonajes());
		
		
		// TODO Auto-generated method stub
		Personaje [] personajes=new Personaje[3];
		Main.rellernarArray(personajes);
		Main.recorrerArrayMostrandoCampesino(personajes);
	}
	public static void rellernarArray(Personaje[] personajes) {
		personajes[0]= new Mago("Pepe",15,30,5,Ataque.FUEGO);
		personajes[1]= new Soldado("Paco",15,30,"ESPADA_LARGA",5);
		personajes[2]= new Campesino("Popo",15,30,"Azada",10);
	}
	public static void recorrerArrayMostrandoCampesino(Personaje[]personajes) {
	for(int i=0; i < personajes.length ; i++) {
			if(personajes[i]!=null && personajes[i] instanceof Campesino) {
				personajes[i].presentarse();
			}
		}
	}

}
