package t6moises1;

import java.util.Random;
import java.util.Scanner;
public class T6moises1 {
	public static void informacion (Persona[] personas) {
		for(Persona f: personas) {
			System.out.println("NOMBRE " + f.getNombre());
			System.out.println("EDAD " + f.getEdad());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		Random azar = new Random();
		int edad;
		String nombre;
		int sumaEdades = 0;
		
		Persona personas [] = new Persona [10];
		personas[5]= new Persona ("Juan",20);
		personas[5].setEdad(21);
		for (int k=0; k<personas.length; k++) {
			personas[k] = new Persona();
			System.out.println("DAME EL NOMBRE :");
			personas[k].setNombre(sc.next());
			personas[k].setEdad(azar.nextInt(101)+1);
			sumaEdades += personas[k].getEdad();
			char inicial = personas[k].getNombre().charAt(0);
			System.out.println("LA EDAD DE LA PERSONA ES " + personas[k].getEdad());
			System.out.println("LA PRIMERA INICIAL ES " + inicial );
			
			
		}
		System.out.println(sumaEdades);
				informacion(personas);
		
	}

}
