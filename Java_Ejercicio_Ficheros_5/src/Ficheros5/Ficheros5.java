package Ficheros5;
import java.io.*;
import java.util.Scanner;

public class Ficheros5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String fraseMod = "";
		try {
			File file = new File("C:\\Users\\1AWA-6\\eclipse-workspace\\Java_Ejercicio_Ficheros_5\\src\\Ficheros5\\Filetext.txt");
			FileReader reader = new FileReader(file);
			BufferedReader buffer = new BufferedReader(reader);
			
			String linea = buffer.readLine();
			char caracteraContar = 'a';
			int contador = 0;
			
			for(int i = 0; i < linea.length(); i++) {
				if(linea.charAt(i) == caracteraContar) {
					contador++;
				}
			}
			
			String lineaMod = linea.replace('a', '*');
			fraseMod = lineaMod;
			
			System.out.println("Antes: " + linea + "\nAhora: " + lineaMod + "\nCantidad de 'a'es: " + contador);
			
			reader.close();
			buffer.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			File file = new File("C:\\Users\\1AWA-6\\eclipse-workspace\\Java_Ejercicio_Ficheros_5\\src\\Ficheros5\\Filetext.txt");
			FileWriter writer;
			writer = new FileWriter (file);
			PrintWriter pw = new PrintWriter (writer);
			
			pw.println(fraseMod);
			
			pw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		sc.close();
	}

}
