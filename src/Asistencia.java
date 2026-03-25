import java.util.Scanner;

public class Asistencia {
    private String nombreN;
    private String curso;
    private String fecha;
    private String horaEntrada;
    private String horaSalida;

    // Getters y Setters
    public String getNombreN() {
        return nombreN;
    }

    public void setNombreN(String nombreN) {
        this.nombreN = nombreN;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    // Método para leer datos desde consola
    public void leer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del niño: ");
        nombreN = sc.next();
        System.out.print("Ingrese el nombre del curso: ");
        curso = sc.next();
        System.out.print("Ingrese la fecha (dd/mm/yyyy): ");
        fecha = sc.next();
        System.out.print("Ingrese la hora de entrada (HH:mm): ");
        horaEntrada = sc.next();
        System.out.print("Ingrese la hora de salida (HH:mm): ");
        horaSalida = sc.next();
    }

    // Método para mostrar datos
    public void mostrar() {
        System.out.println("Nombre del niño: " + nombreN);
        System.out.println("Curso: " + curso);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora de entrada: " + horaEntrada);
        System.out.println("Hora de salida: " + horaSalida);
    }
}
