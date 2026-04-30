package Ejercicio5;

public class principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Curso objeto1 = new Curso();
		Profesor objeto2 = new Profesor();
		Estudiante objeto3 = new Estudiante();
		
		System.out.println("Que idioma ingles o español");
		
		
		objeto1.hacerExamen();
		objeto2.prepararClase();
		objeto3.atender();
	}

}
