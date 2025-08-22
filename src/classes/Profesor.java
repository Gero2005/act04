package classes;

import java.util.ArrayList;

public class Profesor {
	private String nombre;
	private ArrayList<Estudiante> estudiantes;
	public Profesor(String nNombre) {

		this.nombre=nNombre;
		this.estudiantes = new ArrayList<>();
	} 
	public String getNombre() {
		return nombre;
	}
	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void addEstudiantes(Estudiante estudiante) {
		this.estudiantes.add(estudiante);
	}

}
