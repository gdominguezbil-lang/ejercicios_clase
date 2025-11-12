package Nutricionista;

import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class Nutricionista {

	public static void main(String[] args) {
		
		/*
		 * Abrimos el try-catch y hacemos las variables que usaremos dentro del main, además de hacer el new file
		 */
		
		try {
			String linea;
			int cantidadAlimentos = 0;
			int numeritos;
			
			File file = new File("./src/janariak.txt");
			Scanner scFile = new Scanner(file);
			
			while(scFile.hasNextLine()) {
				scFile.nextLine();
				cantidadAlimentos++;
			}
			scFile.close();
			
			System.out.println("Cantidad de alimentos: " + cantidadAlimentos);
			
			String[] aNombre = new String[cantidadAlimentos];
			String[] aEstado = new String[cantidadAlimentos];
			Double[] aCalorias = new Double[cantidadAlimentos];
			Double[] aGrasas = new Double[cantidadAlimentos];
			Double[] aProteinas = new Double[cantidadAlimentos];
			Double[] aCarbohidratos = new Double[cantidadAlimentos];
			String[] aTipo = new String[cantidadAlimentos];
			
			Scanner scFileRead = new Scanner(file);
			
			for (int i = 0; i < cantidadAlimentos; i++) {
				linea = scFileRead.nextLine();
				
				String lineaProcesada = linea.replace(",", ".");
				String[] Clasificar = lineaProcesada.split(";");
				
				
				aNombre[i] = Clasificar[0];
				aEstado[i] = Clasificar[1];
				aCalorias[i] = Double.valueOf(Clasificar[2]);
				aGrasas[i] = Double.valueOf(Clasificar[3]);
				aProteinas[i] = Double.valueOf(Clasificar[4]);
				aCarbohidratos[i] = Double.valueOf(Clasificar[5]);
				aTipo[i] = Clasificar[6];
				
			}
			scFileRead.close();
			guardarCambios(aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, file);
			
			Scanner scanNumeritos = new Scanner(System.in);
			
			do {
				System.out.println("---------------------------------------------------------\n¡BIENVENIDO AL PROGRAMA DEL NUTRICIONISMO! \n [1]++++Buscar alimentos por tipo++++ \n [2]++++Media de calorias por tipo++++ "
						+ "\n [3]++++Cantidad de alimentos por tipo++++ \n [4]++++Valores nutricionales de cierto alimento en cierto estado++++ \n [5]++++Mostrar valores nutricionales"
						+ "de cierto alimento segun el estado++++ \n [6]++++Guardar++++ \n [7]++++Salir++++");
				numeritos = Integer.parseInt(scanNumeritos.nextLine());
				switch(numeritos) {
				case 1: 
					buscarPorTipo(scanNumeritos, aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, cantidadAlimentos);
				break;
				
				case 2:
					mediaCalorias(scanNumeritos, aNombre, aCalorias, aTipo, cantidadAlimentos);
				break;
				
				case 3:
					cantidadDeTipo(scanNumeritos, aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, cantidadAlimentos);
				break;
				
				case 4:
					mostrarValores(scanNumeritos, aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, cantidadAlimentos);
				break;
				
				case 5:
					segunEstado(scanNumeritos, aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, cantidadAlimentos);
				break;
				
				case 6:
					guardarCambios(aNombre, aEstado, aCalorias, aGrasas, aProteinas, aCarbohidratos, aTipo, file);
				break;
				
				case 7:
					System.out.println("Saliendo...");
					break;
				
				default:
					System.out.println("Introduzca una opción del menú válido");
					}
				}while (numeritos != 7);
			
			
			
			
			} catch (FileNotFoundException e) {
				System.out.println("no se encontro el fichero manin");;
			
			}
		System.out.println("¡Gracias por usar el programa de Nutricionismo!");

	}
	
	/*
	 * Voy a hacer un método para porder guardar los cambios
	 */
	public static void guardarCambios(String[] nombre, String[] estado, Double[] calorias, Double[] grasas, Double[] proteinas, Double[] carbohidratos, String[] tipo, File file) {
		
		try {
			PrintWriter pw = new PrintWriter(file);
			for (int i = 0; i < nombre.length; i++) {
				 pw.println(nombre[i] + ";" + estado[i] + ";" + calorias[i] + ";" + grasas[i] + ";" + proteinas[i] + ";" + carbohidratos[i] + ";" + tipo[i]);
				 
				 }
			pw.close();
			 System.out.println("Guardando los daots...");
			 
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	/*
	 * Dado un tipo de alimento, mostrar todos los alimentos de ese tipo.
	 */
	public static void buscarPorTipo(Scanner scanNumeritos, String[] nombre, String[] estado, Double[] calorias, Double[] grasas, Double[] proteinas, Double[] carbohidratos, String[] tipo, int cantidad) {
		String introd;
		String todosLosAlimentosQue = "";
		String comprueba;
		String comprueba2 = "";
		System.out.println("Introduce el nombre del tipo de alimento que desea buscar: ");
		introd = scanNumeritos.nextLine();
		for(int i = 0; i < cantidad; i++) {
			if(tipo[i].equalsIgnoreCase(introd)) {
				comprueba = nombre[i];
				if(!comprueba.equals(comprueba2)) {
					todosLosAlimentosQue = nombre[i]+ "\n" +todosLosAlimentosQue;
				}
			}
			comprueba2 = nombre[i];
		}
		System.out.println(todosLosAlimentosQue);
	}
	/*
	 * Dado un tipo de alimento, mostrar la media de calorías de los alimentos de ese tipo.
	 */
	public static void mediaCalorias(Scanner scanNumeritos, String[] nombre, Double[] calorias, String[] tipo, int cantidad) {
		String introd;
		Double caloriasMedia = 0.0;
		int cont = 0;
		System.out.println("De que tipo de alimento quieres buscar para sacar una media de calorías?");
		introd = scanNumeritos.nextLine();
		for(int i = 0; i < cantidad; i++) {
			if(tipo[i].equalsIgnoreCase(introd)) {
				caloriasMedia = caloriasMedia + calorias[i];
				cont++;
			}
		}
		caloriasMedia = caloriasMedia / cont;
		System.out.println("La cantidad de calorías de media del tipo " + introd + " es de: " + String.format(Locale.US, "%.2f", caloriasMedia));
	}
	/*
	 * Dado un tipo de alimento, mostrar la cantidad de ese tipo de alimentos.
	 */
	public static void cantidadDeTipo(Scanner scanNumeritos, String[] nombre, String[] estado, Double[] calorias, Double[] grasas, Double[] proteinas, Double[] carbohidratos, String[] tipo, int cantidad) {
		String introd;
		int cantidadDeAlimentosQue = 0;
		System.out.println("Introduce el nombre del tipo de alimento que desea saber su cantidad: ");
		introd = scanNumeritos.nextLine();
		for(int i = 0; i < cantidad; i++) {
			if(tipo[i].equalsIgnoreCase(introd)) {
				cantidadDeAlimentosQue++;
				}
			}
		System.out.println("Hay unos " + cantidadDeAlimentosQue + " alimentos que coincidan con el tipo introducido.");
	}
	/*
	 * Dado el alimento y el estado, mostrar sus valores nutricionales.
	 */
	public static void mostrarValores(Scanner scanNumeritos, String[] nombre, String[] estado, Double[] calorias, Double[] grasas, Double[] proteinas, Double[] carbohidratos, String[] tipo, int cantidad) {
		String alimentoIntrod;
		String estadoIntrod;
		boolean hayONoTexto = false;
		int posicion = 0;
		System.out.println("Introduzca el alimento que desees: ");
		alimentoIntrod = scanNumeritos.nextLine();
		System.out.println("Ahora, introduzca el estado en el eque desees que esté:");
		estadoIntrod = scanNumeritos.nextLine();
		for(int i = 0; i < cantidad; i++) {
			if(nombre[i].equalsIgnoreCase(alimentoIntrod)) {
				if(estado[i].equalsIgnoreCase(estadoIntrod)) {
					posicion = i;
					hayONoTexto = true;
					break;
				}
			}
		}
		if(hayONoTexto == true) {
			System.out.println("Los valores nutricionales de " + nombre[posicion] + " son: \nCalorías: " + calorias[posicion] + "\nGrasas: " + grasas[posicion] + "\nProteinas: " + proteinas[posicion] +
					"\nCarbohidratos: " + carbohidratos[posicion] + "\nTipo: " + tipo[posicion]);
		} else {
			System.out.println("Ha habido un error, puede que el alimento o el estado introducido no existan...");
		}
	}
	/*
	 * Dado el alimento, mostrar los valores nutricionales según el estado.
	 */
	public static void segunEstado(Scanner scanNumeritos, String[] nombre, String[] estado, Double[] calorias, Double[] grasas, Double[] proteinas, Double[] carbohidratos, String[] tipo, int cantidad) {
		String alimentoIntrod;
		System.out.println("Introduzca el nombre del animento del que quieras ver su valor nutricional: ");
		alimentoIntrod = scanNumeritos.nextLine();
		for(int i = 0; i < cantidad; i++) {
			if(nombre[i].equalsIgnoreCase(alimentoIntrod)){
				System.out.println("Los valores nutricionales de " + nombre[i] + " en el estado de: " + estado[i] + " son: \nCalorías: " + calorias[i] + "\nGrasas: " + grasas[i] + "\nProteinas: " + proteinas[i] +
						"\nCarbohidratos: " + carbohidratos[i] + "\nTipo: " + tipo[i]);
			}
		}
	}
}