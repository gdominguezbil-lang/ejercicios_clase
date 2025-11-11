package Examen_Program_U1;
import java.util.Scanner;

public class Examen_Program_U1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//hacemos la variable necesaria para poder determinar el número de trabajadores
		int numTrabaj;
		System.out.println("Introduzca el número de trabajadores de la empresa: ");
		numTrabaj = sc.nextInt();
		
		/*
		 * Ahora toca hacer los arrays, uno para cada dato, el problema viene cuando me doy cuenta de que no se definir el tamaño de los arrays
		 * y que esa es la razon por la que me sale error y el ejercicio no se puede ejecutar con normalidad, por tanto, la razón de mi suspenso
		 * CASI asegurado, por lo que a la desesperada voy a rellenar los string con "cosa" de esta manera por lo menos no me va ha dar error, con la esperanza
		 * de que el usuario no ponga que en la empresa hay mas de 5
		 */
		String[] nombresA = new String[numTrabaj];
		int[] antigA = new int[numTrabaj];
		String[] oficiosA = new String[numTrabaj];
		int nummax = -1;
		int nummin = 120; //no creo que alguien lleve mas de 120 años trabajando en la misma empresa
		String trabSuperl = ""; //se llama trabSuperl, porque será la variable que usaremos para las antugüedades, máximas y minimas, es decir, las superlativas
		int añosoficioT = 0;
		int numTrabDeoficio = 0;
		String nombreSuelto = ""; //una variable de ayuda o "support" para poder realizar ciertas tareas
		int repeticion = 0;
		
		/*y ahora iremos pidendo los: nombres, antigüedad y oficio de cada uno, 
		 * lo haremos en un bucle, de esta manera, usaremos la variable de
		 * la cantidad de trabajadores que hemos generado con anterioridad*/
		for(int i = 0; i < numTrabaj; i++) {
			System.out.println("Introduzca el nombre: " + i);
			nombresA[i] = sc.next();
			System.out.println("Introduzca la antugüedad: " + i);
			antigA[i] = sc.nextInt();
			System.out.println("Introduzca el oficio: " + i);
			oficiosA[i] = sc.next();
			System.out.println("Los datos del trabajador/a son (nombre-edad-oficio): " + nombresA[i].toUpperCase() + "-" + antigA[i] + "-" + 
			oficiosA[i].toUpperCase());
		}
		/*
		 * Ahora enseñaremos por pantalla quien es el trabajador con más
		 * antigüedad y quién es quien menos antigüedad
		 */
		
		for(int i = 0; i < numTrabaj; i++) {
			if(nummax < antigA[i]) {
				nummax = antigA[i];
				trabSuperl = nombresA[i];
			}
		}
		System.out.println("El trabajador con mayor antigüedad es: " + trabSuperl.toUpperCase() + " y tiene " + nummax + " años de oficio.");
		for(int i = 0; i < numTrabaj; i++) {
			if(nummin > antigA[i]) {
				nummin = antigA[i];
				trabSuperl = nombresA[i];
			}
		}
		System.out.println("El trabajador con menor antigüedad es: " + trabSuperl.toUpperCase() + " y tiene " + nummin + " de años de oficio.");
		
		/*
		 * Ahora haremos la media de la antigüedad de la oficina, para eso sumaremos todas las antigüedades y lo dividiremos entre
		 * la cantidad de trabajadores de la empresa representado por la variable numTrabaj
		 */
		
		for(int i = 0; i < numTrabaj; i++) {
			añosoficioT = antigA[i] + añosoficioT;
		}
		añosoficioT = añosoficioT / numTrabaj;
		System.out.println("La media de antugüedad en la empresa es de: " + añosoficioT);
		
		/*
		 * Aquí pediremos al usuario que introduzca por teclado uno de los oficios y se mostrará por pantalla si hay o no trabajadores
		 * con ese oficio, y en caso de que haya trabajadores con ese oficio, cuantos de ellos hay
		 */
		
		System.out.println("El número de que oficio quieres mostrar?");
		nombreSuelto = sc.next();
		for(int i = 0; i < numTrabaj; i++) {
			if(nombreSuelto.equalsIgnoreCase(oficiosA[i])) {
				numTrabDeoficio++;
			}
		}
		System.out.println("El número de trabajadores del oficio " + nombreSuelto.toUpperCase() + " es: " + numTrabDeoficio);
		 /*
		  * Ahora hay que enseñar todos los oficios, sin repeticiones usando la clase de java.util.Arrays usando el método sort (?)
		  */
	
		/*
		 * Ahora calcularemos en la pantalla, cuantos trabajadores hay por cada oficio
		 */
		for(int i = 0; i < numTrabaj; i++) {
			for(int j = 0; j < numTrabaj; j++) {
				if(oficiosA[i].equalsIgnoreCase(oficiosA[j])) {
					repeticion++;
				}
			}
			System.out.println("Oficio: " + oficiosA[i].toUpperCase() + " número de trabajadores: " + repeticion);
			repeticion = 0;
		}
		sc.close();
	}

}
