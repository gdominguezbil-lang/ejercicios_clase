package Metodos6;
import java.util.Scanner;
public class Metodos6 {
	
	public static void main(String[] args) {
		int numintrod;
		Scanner sc = new Scanner(System.in);
		do {
			boolean es;
			System.out.println("Introduce cualquien numero y te diré si es primo o no: ");
			numintrod = sc.nextInt();
			es = esPrimo(numintrod);
			System.out.println(es);
		} while (numintrod != 775623);
		System.out.println("Saliendo...");
		sc.close();
	}

	public static boolean esPrimo(int numeritos) {
		boolean esONoEs = true;
		for (int i = (numeritos - 1); i > 1; i--) {
			if(numeritos%i == 0) {
				esONoEs = false;
				break;
			} else {
				esONoEs = true;
			}
		}
		return esONoEs;
	}
}
