package classes;

public class Estudiante {
	private String nombre;
	private int code;
	public Estudiante(String nNombre, int nCode) {

		this.nombre=nNombre;
		this.code = nCode;
	}
	public String getNombre() {
		return nombre;
	}
	public int getCode() {
			return code;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setCode(int code) {
		this.code = code;
	}
	

}

