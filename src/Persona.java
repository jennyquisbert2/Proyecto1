import java.util.Scanner;

public class Persona {
	private String nombre, apellido, direccion;
	private int ci, edad, telefono;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public int getCi() {
		return ci;
	}
	public void setCi(int ci) {
		this.ci = ci;
	}
	
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	 public void leer() {
		 Scanner sc=new Scanner(System.in);
		    System.out.print("Ingrese el nombre: ");
	        nombre = sc.next();
	        System.out.print("Ingrese el apellido: ");
	        apellido = sc.next();
	        System.out.print("Ingrese la edad: ");
	        edad = sc.nextInt();
	        System.out.print("Ingrese la cédula de identidad: ");
	        ci = sc.nextInt();
	        System.out.print("Ingrese el teléfono: ");
	        telefono = sc.nextInt();
	        System.out.print("Ingrese la dirección: ");
	        direccion = sc.next();
	        
	 }
	 public void mostrar() {
			System.out.println("Nombre: " + nombre);
			System.out.println("Apellido: " + apellido);
			System.out.println("Edad: " + edad);
			System.out.println("Cédula de identidad: " + ci);
			System.out.println("Teléfono: " + telefono);
			System.out.println("Dirección: " + direccion);

	 }
	

}
