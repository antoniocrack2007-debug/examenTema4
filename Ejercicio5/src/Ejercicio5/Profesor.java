package Ejercicio5;

public class Profesor {
	Curso profesor = new Curso();
	public String materia;

	public Profesor() {
		
	}
	
	public void prepararClase() {
		String idioma1 = "Metodo preparar clase";
		System.out.println(idioma1);
	}
	
	public void corregir() {
		String Idioma2 = "Metodo corregir";
		System.out.println(Idioma2);
	}

	public void explicar() {
		System.out.println("Metodo explicar");
	}
}
