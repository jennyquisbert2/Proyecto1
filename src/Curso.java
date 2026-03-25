

import java.util.Scanner;

public class Curso {
	private String nombre;
	private int nroNiños;
	private String[] niños = new String[50];

	// Getters y Setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNroNiños() {
		return nroNiños;
	}

	public void setNroNiños(int nroNiños) {
		this.nroNiños = nroNiños;
	}

	public String[] getNiños() {
		return niños;
	}

	public void setNiños(String[] niños) {
		this.niños = niños;
	}

	
	public void leer() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Ingrese el nombre del curso: ");
		nombre = sc.next();
		System.out.print("Ingrese el número de niños (max 50): ");
		nroNiños = sc.nextInt();
		sc.nextLine(); // limpiar buffer

		for (int i = 0; i < nroNiños; i++) {
			System.out.print("Ingrese nombre del niño " + (i + 1) + ": ");
			niños[i] = sc.next();
		}
	}


	public void mostrar() {
		System.out.println("Curso: " + nombre);
		System.out.println("Número de niños: " + nroNiños);
		System.out.println("Niños inscritos:");
		for (int i = 0; i < nroNiños; i++) {
			System.out.println("- " + niños[i]);
		}
	}
}
