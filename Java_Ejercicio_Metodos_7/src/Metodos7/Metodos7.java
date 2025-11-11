package Metodos7;
import java.util.Scanner;
public class Metodos7 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean es;
		es = esPrimo(500);
		System.out.println(es);
		sc.close();
	}

	public static boolean esPrimo(int numeritos) {
		boolean esONoEs = true;
		for (int i = (numeritos - 1); i > 1; i--) {
			if(numeritos%i == 0) {
				esONoEs = true;
				System.out.println("Que el número " + (i+1) + " sea primo es " + esONoEs);
			} else {
				esONoEs = false;
				System.out.println("Que el número " + (i+1) + " sea primo es " + esONoEs);
			}
		}
		return esONoEs;
	}
}
