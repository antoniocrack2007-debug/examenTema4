package Ejercicio5;

public class Curso {
	
	String nombreCurso;
	String nombre;
	String apellidos;
	
	public Curso() {
		super();
	}
	
	
	public String getNombreCurso() {
		return nombreCurso;
	}


	public void setNombreCurso(String nombreCurso) {
		this.nombreCurso = nombreCurso;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public void DarClase() {
		System.out.println("metodo dar clase");
	}
	
	public void irExcursion() {
		System.out.println("metodo ir excursion");
	}
	
	public void hacerExamen() {
		System.out.println("metodo hacer examen");
	}
	
	
	
}
