package Metodos5;
import java.util.Scanner;

public class Metodos5 {
/*
 * Tenemos que calcular el area de un triangulo, para eso haremos una funcion que lo haga por nosotros
 * y haremos el publuc static void main y la funcion de areaTriangulo
 */
	public static void main(String[] args) {
		/*
		 * Declaramos las variables, las pongo en euskera par poder diferenciarlas de las variables que llamamos en
		 * la funcion
		 */
		double oinarria;
		double altuera;
		double area;
		Scanner sc = new Scanner(System.in);
		/*
		 * Ahora pedimos por pantalla la base y la altura y la guardamos en las variables
		 */
		System.out.println("Vamos a calcular el area de un Triángulo, para eso necesitaré que introduzcas primero la base: ");
		oinarria = sc.nextDouble();
		System.out.println("Y ahora, introduce la altura: ");
		altuera = sc.nextDouble();
		/*
		 * Llamamos la función, otorgandole las variables en el orden puesto en la función de base, altura
		 */
		area = areaTriangulo(oinarria, altuera);
		
		System.out.println("-------------------------------------------------------------------- \n el area del triángulo es de " 
		+ String.format("%.3f", area)
		+ "u²\n--------------------------------------------------------------------");
		
		sc.close();
	}
	/*
	 * Hacemos la función, donde ya sabemos que el area de un triangulo es (B*A)/2, para evitar complicaciones lo vamos a
	 * separar en dos pasos
	 */
	public static double areaTriangulo(double base, double altura) {
		double areaT;
		areaT = base * altura;
		areaT = areaT/2;
		return areaT;
	}

}
