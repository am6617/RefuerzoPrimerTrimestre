package bloque1;

import java.util.Scanner;

public class Ejercicio2 {
	private static final int EDAD_MINIMA_PARA_BEBER = 18;
	private static Scanner teclado = new Scanner (System.in);
	
	public static void main(String[] args) {
		int edad;
		System.out.println("Introduzca su edad:");
		edad = Integer.parseInt(teclado.nextLine());
		if (edad >= EDAD_MINIMA_PARA_BEBER) {
			System.out.println("Usted puede beber alcohol ya que usted tiene " + edad + " años");
		}	else {
			if (edad < EDAD_MINIMA_PARA_BEBER) {
				System.out.println("Usted no puede beber alcohol ya que usted tiene " + edad + " años");
			}
		}
	}

}
