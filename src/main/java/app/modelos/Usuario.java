package app.modelos;

public class Usuario {
	
	private int id;
	private String Nombre;
	private String Correo;
	private String Clave;
	

	
	public Usuario() {
		super();
	}

	public Usuario(int id, String nombre, String correo, String clave) {
		super();
		this.id = id;
		this.Nombre = nombre;
		this.Correo = correo;
		this.Clave = clave;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		this.Nombre = nombre;
	}

	public String getCorreo() {
		return Correo;
	}

	public void setCorreo(String correo) {
		this.Correo = correo;
	}

	public String getClave() {
		return Clave;
	}

	public void setClave(String clave) {
		this.Clave = clave;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", Nombre=" + Nombre + ", Correo=" + Correo + ", Clave=" + Clave + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
