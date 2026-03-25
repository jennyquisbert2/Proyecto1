import java.util.Scanner;

public class Inscripcion extends Niño {
	private String cursoAsignado,fechaIngreso, fechaSalida;

	
	public String getCursoAsignado() {
		return cursoAsignado;
	}
	public void setCursoAsignado(String cursoAsignado) {
		this.cursoAsignado = cursoAsignado;
	}
	public String getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(String fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public String getFechaSalida() {
		return fechaSalida;
	}
	public void setFechaSalida(String fechaSalida) {
		this.fechaSalida = fechaSalida;
	}
	public void leer() {
		super.leer();
		 Scanner w=new Scanner(System.in);
		 System.out.print("Ingrese el nombre del curso: ");
		 cursoAsignado=w.next();
		 System.out.print("Ingrese la fecha de ingreso: ");
		 fechaIngreso=w.next();
		 System.out.print("Ingrese la fecha de salida: ");
		 fechaSalida=w.next();
			
	}
	public void mostrar() {
		System.out.println("Curso Asigando: " + cursoAsignado);
		System.out.println("Fecha de Ingreso: " + fechaIngreso);
		System.out.println("Fecha de Salida: " + fechaSalida);
		
		
		
	}

}
