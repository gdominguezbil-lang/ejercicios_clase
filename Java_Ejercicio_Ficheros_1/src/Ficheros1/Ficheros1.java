package Ficheros1;
import java.io.*;
import java.util.Scanner;


public class Ficheros1 {

	public static void main(String[] args) {
		
		/*
		 * Vamos a declarar unas variables, para contador, el codigo de usuario, la opción del menú, y el número de usuarios del banco.
		 */
		
		Scanner sc = new Scanner(System.in);
		int cont = 0;
		String codigUs = "";
		int numeritos = 0;
		int nUsuarios;
		
		/*
		 * Hacemos el try-catch, donde leeremos la información del fichero
		 */
		
		try {
			File file = new File("C:\\Users\\1AWA-6\\eclipse-workspace\\Java_Ejercicio_Ficheros_1\\src\\Ficheros1\\bezeroak.txt");
			FileReader reader = new FileReader(file);
			BufferedReader buffer = new BufferedReader(reader);
			
			String linea = buffer.readLine();
			while (linea != null) {
				linea = buffer.readLine();
				cont++;
			}
			nUsuarios = cont;
			
			reader.close();
			buffer.close();
			
			/*
			 * Creamos los arrays, dependiendo de la cantidad de usuarios que haya
			 */
			
			String[] arrayID = new String[cont];
			String[] arrayNom = new String [cont];
			String[] arrayApell = new String [cont];
			double[] arraySaldo = new double [cont];
			String[] campos;
			
			/*
			 * Volvemos a abrir el reader y el buffer para leer la información y dependiendo de las lineas, mientras la linea que se lea, no sea nula
			 * el array de campos lo vamos a ir llenando tras separar la informacion con los ":", dandole a la posición 0 el ID, el 1, el nombre, el 2, 
			 * el apellido y el 3, para el saldo. 
			 */
			
			cont = 0;
			reader = new FileReader(file);
			buffer = new BufferedReader(reader);
			
			linea = buffer.readLine();
			while (linea != null) {
				
				campos = linea.split(":");
				
				arrayID[cont] = campos[0];
				arrayNom[cont] = campos[1];
				arrayApell[cont] = campos[2];
				arraySaldo[cont] = Double.valueOf(campos[3]);
				
				linea = buffer.readLine();
				cont++;
			}
			
			reader.close();
			buffer.close();
			int userPos=-1;
			
			/*
			 * Cerramos el reader y el buffer y creamos una variable para determinar la posición del usuario. Con esto haremos una petición del código del banco,
			 * y dependiendo de cuál código se ponga, la "userPos", será igual al número del contador del for, y en caso de que ninguno coincida, el "userPos" será -1
			 * y con este valor, saldrá del programa.
			 */
		
				System.out.println("Introduce tu código de usuario del banco: ");
				codigUs = sc.next();
				for (int i = 0; i < nUsuarios; i++) {
					if(codigUs.equals(arrayID[i])) {
						userPos=i;
						break;
					} 
				}
				if(userPos == -1) {
					System.out.println("Introduce un código válido \n Saliendo...");
				} else {
					do {
						System.out.println("Bienvinid@ " + arrayNom[userPos] + " " + arrayApell[userPos] + ". \n Tu saldo es de " + arraySaldo[userPos]);
						System.out.println("Introduce una de las siguientes opciones: \n ---------------------------------------------------------------------- \n "
								+ "[1] = Ingresar dinero \n [2] = Retirar dinero \n [3] = Salir \n [4] = Guardar Cambios \n [5] = Sistema de cambio de nombre \n ----------------------------------------------------------------------");
						numeritos = sc.nextInt();
						
						/*
						 * Se hace un switch-case con todas las opciones viables, estas sinedo las de Ingresas, Retirar, Salir, y Guardar cambios (Osea, escribirlo en el
						 * fichero). Para cada caso donde haya un proceso largo, se harán funciones.
						 */
						
						switch(numeritos) {
						case 1:
							arraySaldo[userPos] = ingresarDinero(sc, userPos, arraySaldo);
							break;
							
						case 2:
							arraySaldo[userPos] = retiro(sc, userPos, arraySaldo);
							break;
							
						case 3:
							System.out.println("Gracias por usar nuestro servicio...");
							break;
							
						case 4:
							System.out.println("Quieres guardar los cambios? [s/n]");
							char SoN = (sc.next()).charAt(0);
							if(SoN == 's') {
								guardado(nUsuarios, arrayID, arrayNom, arrayApell, arraySaldo);
							} else if (SoN == 'n') {
								break;
							}
							break;
							
						case 5:
							System.out.println("Bienvenido al sistema de cambio de nombre: \n estás seguro de que quieres cambiar el nombre? [s/n]");
							SoN = (sc.next().charAt(0));
							if (SoN == 's') {
								cambioNombre(sc, arrayNom, arrayApell, userPos);
							} else if (SoN == 'n') {
								break;
							}
							break;
							
						default:
							System.out.println("Introduce un número válido");
							}
					} while (numeritos != 3);
					System.out.println("¡Gracias por usar nuestro programa!");
				}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		sc.close();
		
	}
	
	/*
	 * Aquí están las 3 funciones principales que van dentro del switch-case o menú; para ingresar, para retirar y para guardar.
	 */
	
	public static double ingresarDinero(Scanner sc, int userPos, double[] arraySaldo) {
		System.out.println("Cuando dinero quieres ingresar? ");
		double dinIngresado = sc.nextDouble();
		
		arraySaldo[userPos] = arraySaldo[userPos] + dinIngresado;
		System.out.println("Tu nuevo saldo es de " + arraySaldo[userPos] + ". \n ----------------------------------------------------------------------");
		return arraySaldo[userPos];
	}
	public static double retiro(Scanner sc, int userPos, double[] arraySaldo) {
		System.out.println("Cuando dinero quieres retirar? ");
		double dinIngresado = sc.nextDouble();
		
		arraySaldo[userPos] = arraySaldo[userPos] - dinIngresado;
		System.out.println("Tu nuevo saldo es de " + arraySaldo[userPos] + ". \n ----------------------------------------------------------------------");
		return arraySaldo[userPos];
		
		/*
		 * Aquí para guardar tendremos que usar el FileWriter y el PrintWriter
		 */
		
	}
	
	public static void guardado(int nUsuarios, String[]arrayID, String[]arrayNom, String[]arrayApell, double[]arraySaldo) {
		try {
			System.out.println("Guardando datos...");
			File file = new File("C:\\Users\\1AWA-6\\eclipse-workspace\\Java_Ejercicio_Ficheros_1\\src\\Ficheros1\\bezeroak.txt");
			FileWriter writer = new FileWriter (file);
			PrintWriter pw = new PrintWriter (writer);
			
			for(int i = 0; i < nUsuarios; i++) {
				pw.println(arrayID[i] + ":" + arrayNom[i] + ":" + arrayApell[i] + ":" + arraySaldo[i]);
			}
			
			pw.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public static String cambioNombre(Scanner sc, String[]arrayNom, String[]arrayApell, int userPos) {
	System.out.println("¿Que nuevo nombre deseas?");
	String nNombre = sc.next();
	System.out.println("¿Que dices del apellido?");
	String nApellido = sc.next ();
	
	arrayNom[userPos] = nNombre;
	arrayApell[userPos] = nApellido;
	System.out.println("¡Muy bién! Tu nuevo nombre es: " + nNombre + " " + nApellido);
	return (arrayNom[userPos]);
}
	
	
}
