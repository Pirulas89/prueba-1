package proyectoVideojuego;

import java.util.Random;
import java.util.Scanner;

/*
 * HE MODIFICADO LA VIDA DEL JUGADOR A 1000,LA POCION CURA 200,
 */

class generarBarraVida {
	String barraVida (int vidaActual, int vidaMaxima) {
		double porcentaje = (double) vidaActual / vidaMaxima * 100;
		int asterisco = (int) (porcentaje / 20);
			if (asterisco == 0 && vidaActual > 0)
			asterisco = 1;
			if (asterisco > 5)
			asterisco = 5;

		return switch (asterisco) {
			case 5 -> "[*****]";
			case 4 -> "[****-]";
			case 3 -> "[***--]";
			case 2 -> "[**---]";
			case 1 -> "[*----]";
			default -> "[-----]";
		};
	}
}

public class ProyectoVideojuego {
	
	public static void main(String[] args) {
		
		Random random= new Random();
		Scanner sc = new Scanner(System.in);
		System.out.println("ESCRIBE TU NOMBRE: ");
		String nombre ="";	
		generarBarraVida b= new generarBarraVida();
		// HASTA QUE NO SE CUMPLA LA CONDICION NO DA EL NOMBRE COMO VALIDO
		while (!nombre.matches("^[A-Z].{0,5}$")) {
			nombre = sc.nextLine();
		}
		
		int vidaJugador= 1000;
        int vidaMaxJugador= 1000;
        int ataqueJugador= random.nextInt(50) + 999;   
        int defensaJugador= random.nextInt(50) + 1;   
        int pociones = 3; 
        int expTotal= 0;
        for(int contadorEnemigo= 1; contadorEnemigo<= 10; contadorEnemigo++) {
        	if(contadorEnemigo==10) {
         		System.out.println("PREPARATE PARA PASAR UN MAL RATO...");
        	}
        System.out.println("APARECIO ESQUELETO " +contadorEnemigo+ " !!!");
        int vidaEnemigo= 350 + (165*contadorEnemigo);
        int vidaMaxEnemigo= vidaEnemigo;
        int ataqueEnemigo= random.nextInt(50) + 51;   
        int defensaEnemigo= random.nextInt(50) + 1;  
        
        int turno= 0;
        while(vidaJugador>0 && vidaEnemigo>0){
        	turno++;
        	System.out.println("-------------------");
        	System.out.println("VAS POR EL TURNO " +turno);
        	System.out.println("TU ATAQUE ES " +ataqueJugador);
        	System.out.println("TU DEFENSA ES " +defensaJugador);
        	System.out.println("TUS POCIONES SON " +pociones);
        	System.out.println("-------------------");
        	System.out.println("TU VIDA ES " +vidaJugador+ "/" +vidaMaxJugador);
        	System.out.println(b.barraVida(vidaJugador,vidaMaxJugador));
        	System.out.println("LA VIDA DEL ENEMIGO ES " +vidaEnemigo+ "/" +vidaMaxEnemigo);
        	System.out.println(b.barraVida(vidaEnemigo,vidaMaxEnemigo));
        	System.out.println("-------------------");
        	
        	
   
		System.out.println("""
				1) Atacar
				2) Defender
				3) Pocion
				Elige una opción:
				""");
		int menu = sc.nextInt();
		
		switch(menu) {
			case 1: //ATAQUE
				int danyoAtaque = ataqueJugador - defensaEnemigo;
				vidaEnemigo= vidaEnemigo - danyoAtaque;
				System.out.println("ATACASTE E HICISTE " + danyoAtaque+ " DE DAÑO");
				break;
			case 2: //DEFENSA Y SUMA DE POCIONES
				int danyoDefendido= ataqueEnemigo - defensaJugador;
				danyoDefendido= danyoDefendido/2;
				pociones++;
				System.out.println("TE DEFENDISTE POR "+ danyoDefendido+ " Y TIENES UNA POCION MAS");
				break;
			case 3: // USO DE POCIONES
				if(pociones>0) {
					pociones--;
					vidaJugador+= 200;
				if(vidaJugador> vidaMaxJugador) {
					vidaJugador = vidaMaxJugador;
				}
				}else {
					System.out.println("BUSCASTE POCIONES Y NO ENCONTRASTE Y MIENTRAS TE ATACARON");
				}
				break;
			default:
				System.out.println("OPCION NO VALIDA");
				}
			if(vidaEnemigo<= 0) {
				break;
				}
		
				int danyoEnemigo= ataqueEnemigo- defensaJugador;
				Random random2= new Random(); //ESTO  ES EL CRITICO
			if(contadorEnemigo<10) {
				int critico= random2.nextInt(100);
				if(critico > 75) {
					danyoEnemigo= danyoEnemigo*2;
					System.out.println("RECIBISTE UN CRITICO DE UN ESQUELETO !");
				}
			}else {
				int criticoBoss= random2.nextInt(100);
				if(criticoBoss > 60) {
					danyoEnemigo= danyoEnemigo*2;
					System.out.println("RECIBISTE UN CRITICO DEL JEFE ESQUELETO !");
				}
			}
			if(danyoEnemigo>0) {
				vidaJugador= vidaJugador- danyoEnemigo;
			}
			System.out.println("RECIBISTE DAÑO POR "+danyoEnemigo+" PUNTOS DE VIDA Y TU VIDA TOTAL ES "+ vidaJugador);
			if(vidaJugador<=0) {
				System.out.println("FELICIDADES POR MORIR");
				return;
			}
        }
        int expGanada= 30*turno; //ESTO ES LA EXPERIENCIA
        System.out.println("AL DERROTAR AL ENEMIGO ESTE TE HA CONCEDIDO "+expGanada);
         	while(expGanada>100) {
         		expGanada-= 100;
         		Random random3= new Random();
         		int mejora= random3.nextInt(4);
         		switch(mejora) {
         		case 1:
         			ataqueJugador= ataqueJugador+ 30;
         			System.out.println("SUBISTE DE NIVEL Y TE SIeNETES MAS FUERTE POR LO TANTO TU ATAQUE AHORA ES "+ ataqueJugador);
         		break;
         		case 2:
         			defensaJugador= defensaJugador+ 30;
         			System.out.println("SUBISTE DE NIVEL Y TE SIeNETES MAS FUERTE POR LO TANTO TU DEFENSA AHORA ES "+ defensaJugador);
         		break;
         		case 3:
         			vidaMaxJugador= vidaMaxJugador +200;
         			vidaJugador= vidaMaxJugador;
         			System.out.println("SUBISTE DE NIVEL Y TE SIeNETES MAS FUERTE POR LO TANTO TU VIDA ESTA AL MAXIMO Y HA AUMENTADO"+ vidaMaxJugador);
         		break;
         		case 4:
         			ataqueJugador= ataqueJugador+ 30;
         			defensaJugador= defensaJugador+ 30;
         			vidaJugador= vidaMaxJugador;
         			System.out.println("SUBISTE DE NIVEL Y TE SIeNETES MAS AFORTUNADO POR LO TANTO TU DAÑO DEFENSA Y VIDA SE HAN MEJORADO "+ ataqueJugador+ "" +defensaJugador+ "" + vidaMaxJugador );
         		break;
         		}
         		
         	}
         	if(contadorEnemigo==10) {
         		System.out.println("MATASTE AL JEFE Y YA NO HAY NADIE QUE TE DESAFIE");
         	}
        }
}
}
