package main;

import java.util.ArrayList;

public class Prueba {
	public static void main(String[] args) {
		ArrayList<Persona> persona= new ArrayList<>();
		
		persona.add(new Persona("23890712Z","Alvaro"));
		persona.add(new Persona("23890713Z","Alejandro"));
		persona.add(new Persona("23890714Z","Raul"));
		persona.add(new Persona("23890715Z","Aaron"));
		
		
		System.out.println("Get");
		
		System.out.println(persona.get(1));
		
		System.out.println(persona.size());
		
		persona.set(1,new Persona("23890715Z","Joan"));
		
		System.out.println(persona.get(1));
		
		persona.remove(2);
		
		for(Persona i : persona) {
			System.out.println(i);
		}
		
		
		
	}
}
