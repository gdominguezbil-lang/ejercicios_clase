package Metodos3;
import java.util.Scanner;

public class Metodos3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char entrada;
		char salida;
		Double monto = 0.0;
		
		System.out.println("Introduce que moneda quieres cambiar: ");
		entrada = sc.next().charAt(0);
		System.out.println("Ahora la moneda a la que quieras cambiar: ");
		salida = sc.next().charAt(0);
		System.out.println("Ahora la cantidad que deaseas cambiar: ");
		monto = sc.nextDouble();
		
		cambio(monto, entrada, salida);
		sc.close();
	}
	
	public static void cambio (double cantidad, char monedaIn, char monedaOut) {
		System.out.println("El cambio de " + cantidad + " en " + monedaIn + " a " + monedaOut + " son...");
		if(monedaIn == 'E') {
			if(monedaOut == 'D') {
				cantidad = cantidad * 1.17;
			} else if (monedaOut == 'B') {
				cantidad = cantidad * 0.000011;
			} else if (monedaOut == 'E') {
				cantidad = cantidad * 1;
			} else {
				System.out.println("Introduzca un caracter valido");
			}
		} else if (monedaIn == 'D') {
			if(monedaOut == 'E') {
				cantidad = cantidad * 0.85;
			} else if (monedaOut == 'B') {
				cantidad = cantidad * 0.0000094;
			} else if (monedaOut == 'D') {
				cantidad = cantidad * 1;
			} else {
				System.out.println("Introduzca un caracter valido");
			}
		} else if (monedaIn == 'B' ) {
			if(monedaOut == 'E') {
				cantidad = cantidad * 91029.82;
			} else if (monedaOut == 'D') {
				cantidad = cantidad * 106559.80;
			} else if (monedaOut == 'B') {
				cantidad = cantidad * 1;
			} else {
				System.out.println("Introduce un caracter válido");
			}
		} else {
			System.out.println("Introduce un caracter válido.");
		}
		System.out.println(cantidad);
	}

}
