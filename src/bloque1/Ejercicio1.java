package bloque1;

import java.util.Scanner;


public class Ejercicio1 {
	private static final double PI = 3.1416;
	private static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args) {
		int radio;
		int area;
		System.out.println("Introduce el radio");
		radio = Integer.parseInt(teclado.nextLine());
		System.out.println("radio: " + radio);
		area = (int) (radio*radio*PI);
		System.out.println("Mensaje: " + area);
	}

}
