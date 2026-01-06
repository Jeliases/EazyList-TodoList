package app.dao.interfaces;

import java.util.List;

import app.modelos.Tarea;

public interface ITarea {
	
	
	int registrar(Tarea tarea); 
	Tarea buscarPorID(int idTarea);
	boolean actualizar (Tarea tarea);
	boolean eliminar(int idTarea);
	
	
	List<Tarea> buscarPorCategoria(int idCategoria);
	

}
