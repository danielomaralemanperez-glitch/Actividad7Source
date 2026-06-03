package es.dsw.app;

import es.dsw.models.Profesor;
import es.dsw.models.Alumno;

public class Actividad7Application {

	public static void main(String[] args) {
		
		Profesor objProfesor = new Profesor("Pepito", "Pérez", "Sanchez", "44332234L");
		System.out.println("El nuevo profesor se llama " + objProfesor.getNombre());
		
		Alumno objAlumno = new Alumno("Pepita", "Sánchez", "Martín", "44332234L");
		System.out.println("El nuevo alumno se llama " + objAlumno.getNombre());

		
		




		
	}

}
