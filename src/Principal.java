
public class Principal {

	public static void main(String[] args) {
		System.out.println("INGRESE DATOS: ");
		Persona p=new Persona();
		p.leer();
		System.out.println("Datos de la Persona Madre/Padre");
		p.mostrar();
		System.out.println("---------------------------------");
		System.out.println("INGRESE DATOS: ");
		Niño n=new Niño();
		n.leer();
		System.out.println("Datos del niño");
		n.mostrar();
		System.out.println("---------------------------------");
		System.out.println("INGRESE DATOS: ");
		Inscripcion i=new Inscripcion();
		i.leer();
		System.out.println("Datos de la inscripcion");
		i.mostrar();
		System.out.println("---------------------------------");
		System.out.println("INGRESE DATOS: ");
		Profesor r=new Profesor();
		r.leer();
		System.out.println("Datos del profesor");
		r.mostrar();
		System.out.println("---------------------------------");
		System.out.println("INGRESE DATOS: ");
		Curso c=new Curso();
		c.leer();
		System.out.println("Datos del curso");
		c.mostrar();
		System.out.println("---------------------------------");
		System.out.println("INGRESE DATOS: ");
		Asistencia a=new Asistencia();
		a.leer();
		System.out.println("Datos de la asistencia");
		a.mostrar();

	}

}
