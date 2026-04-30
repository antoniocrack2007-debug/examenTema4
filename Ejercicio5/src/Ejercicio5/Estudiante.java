package Ejercicio5;

public class Estudiante {
	
	Curso alumno = new Curso();
	public String localidad;
	public int edad;
	public boolean repetidor;

	public Estudiante() {
		
	}
	
	public void estudiar() {
		System.out.println("Metodo estudiar");
	}
	
	public void atender() {
		System.out.println("Metodo atender");
	}
	
}