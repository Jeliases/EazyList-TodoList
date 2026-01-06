	package app.modelos;
	
	public class Tarea {
		private int id;
		private String Descripcion;
		private String Fecha_Creacion;
		private String Fecha_Limite;
		private String Fecha_Finalizacion;
		private String Prioridad;
		private String Estado;
		private Categoria categoria;
		private Usuario usuario;
		
		
		
		public Tarea() {
	       id=0;
	       Descripcion="";
	       Fecha_Creacion="";
	       Fecha_Limite="";
	       Fecha_Finalizacion="";
	       Prioridad="";
	       Estado="";
	       categoria = new Categoria();
	       usuario = new Usuario();
		}
		
		public Tarea( String descripcion, String fecha_Creacion, String fecha_Limite, String fecha_Finalizacion,
				String prioridad, String estado, Categoria categoria, Usuario usuario) {
		
		
			this.Descripcion = descripcion;
			this.Fecha_Creacion = fecha_Creacion;
			this.Fecha_Limite = fecha_Limite;
			this.Fecha_Finalizacion = fecha_Finalizacion;
			this.Prioridad = prioridad;
			this.Estado = estado;
			this.categoria = categoria;
			this.usuario = usuario;
		}
	
	
		
		public Tarea(int id, String descripcion, String fecha_Creacion, String fecha_Limite, String fecha_Finalizacion,
				String prioridad, String estado, Categoria categoria, Usuario usuario) {
			super();
			this.id = id;
			this.Descripcion = descripcion;
			this.Fecha_Creacion = fecha_Creacion;
			this.Fecha_Limite = fecha_Limite;
			this.Fecha_Finalizacion = fecha_Finalizacion;
			this.Prioridad = prioridad;
			this.Estado = estado;
			this.categoria = categoria;
			this.usuario = usuario;
		}
	

	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getDescripcion() {
		return Descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.Descripcion = descripcion;
	}


	public String getFecha_Creacion() {
		return Fecha_Creacion;
	}


	public void setFecha_Creacion(String fecha_Creacion) {
		this.Fecha_Creacion = fecha_Creacion;
	}


	public String getFecha_Limite() {
		return Fecha_Limite;
	}


	public void setFecha_Limite(String fecha_Limite) {
		this.Fecha_Limite = fecha_Limite;
	}


	public String getFecha_Finalizacion() {
		return Fecha_Finalizacion;
	}


	public void setFecha_Finalizacion(String fecha_Finalizacion) {
		this.Fecha_Finalizacion = fecha_Finalizacion;
	}


	public String getPrioridad() {
		return Prioridad;
	}


	public void setPrioridad(String prioridad) {
		this.Prioridad = prioridad;
	}


	public String getEstado() {
		return Estado;
	}


	public void setEstado(String estado) {
		this.Estado = estado;
	}


	public Categoria getCategoria() {
		return categoria;
	}


	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}


	public Usuario getUsuario() {
		return usuario;
	}


	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	

 



  
	
	
	
	

}
