import java.util.Scanner;

public class Profesor extends Persona{
	private String titulo, especialidad;
	private String cursoAsignado;
	
	
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getCursoAsigando() {
		return cursoAsignado;
	}

	public void setCursoAsigando(String cursoAsigando) {
		this.cursoAsignado = cursoAsigando;
	}

	public void leer() {
		super.leer();
		Scanner w = new Scanner(System.in);
		System.out.print("Ingrese el titulo: ");
		titulo = w.next();
		System.out.print("Ingrese la especialidad: ");
		especialidad = w.next();
		System.out.print("Ingrese el curso asignado: ");
		cursoAsignado = w.next();
			
	}
	
	public void mostrar() {
		super.mostrar();
		System.out.println("Titulo: " + titulo);
		System.out.println("Especialidad: " + especialidad);
		System.out.println("Curso Asigando: " + cursoAsignado);
		
		
	}

	

}
