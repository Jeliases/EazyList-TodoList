package app.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import app.dao.interfaces.ITarea;
import app.modelos.Categoria;
import app.modelos.Tarea;
import app.modelos.Usuario;

public class TareaDAO implements ITarea {

	
	@Override
	public int registrar(Tarea tarea) {
	    int idGenerado = 0;
	    String sql = "INSERT INTO Tarea (Descripcion, Fecha_Creacion, Fecha_Limite, Prioridad, Estado, Fecha_Finalizacion, Categoria_ID) " +
	                 "VALUES (?, ?, ?, ?, ?, ?, ?)";
	    Connection cnx = DataBase.getConexion();

	    try {
	        PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
	        ps.setString(1, tarea.getDescripcion());
	        ps.setString(2, tarea.getFecha_Creacion());
	        ps.setString(3, tarea.getFecha_Limite());
	        ps.setString(4, tarea.getPrioridad());
	        ps.setString(5, tarea.getEstado());
	        ps.setString(6, tarea.getFecha_Finalizacion());
	        ps.setInt(7, tarea.getCategoria().getId());

	        int filasAfectadas = ps.executeUpdate();

	        if (filasAfectadas > 0) {
	            ResultSet rs = ps.getGeneratedKeys();
	            if (rs.next()) {
	                idGenerado = rs.getInt(1);  // Recupera el ID generado automáticamente
	            }
	        }

	        ps.close();
	        cnx.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return idGenerado;
	}

	@Override
	public Tarea buscarPorID(int idTarea) {
		Tarea tareaBuscado = new Tarea();
		String sql = " { CALL SP_BuscarTareaPorID(?) }";
		Connection cnx = DataBase.getConexion();
		
		try {
			CallableStatement cs = cnx.prepareCall(sql);
			cs.setInt(1, idTarea);
			ResultSet rs = cs.executeQuery();
			if (rs.next()) {
			    tareaBuscado.setId(rs.getInt("id"));	
			    tareaBuscado.setDescripcion(rs.getString("Descripcion"));
			    tareaBuscado.setFecha_Creacion(rs.getString("Fecha_Creacion"));
			    tareaBuscado.setFecha_Limite(rs.getString("Fecha_Limite"));
				tareaBuscado.setPrioridad(rs.getString("Prioridad"));
				tareaBuscado.setPrioridad(rs.getString("Prioridad"));
				tareaBuscado.setEstado(rs.getString("Estado"));
				tareaBuscado.setFecha_Finalizacion(rs.getString("Fecha_Finalizacion"));
		        Categoria categoria = new Categoria (rs.getInt("Categoria_ID"),rs.getString("NombreCategoria"));
			    tareaBuscado.setCategoria(categoria);
			}	
			rs.close(); cs.close(); cnx.close();
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return tareaBuscado;
	}

	@Override
	public boolean actualizar(Tarea tarea) {
	    boolean actualizado = false;
	    String sql = "UPDATE Tarea SET Descripcion = ?, Fecha_Creacion = ?, Fecha_Limite = ?, Prioridad = ?, Estado = ?, " +
	                 "Fecha_Finalizacion = ?, Categoria_ID = ? WHERE id = ?";
	    Connection cnx = DataBase.getConexion();

	    try {
	        PreparedStatement ps = cnx.prepareStatement(sql);
	        ps.setString(1, tarea.getDescripcion());
	        ps.setString(2, tarea.getFecha_Creacion());
	        ps.setString(3, tarea.getFecha_Limite());
	        ps.setString(4, tarea.getPrioridad());
	        ps.setString(5, tarea.getEstado());
	        ps.setString(6, tarea.getFecha_Finalizacion());
	        ps.setInt(7, tarea.getCategoria().getId());
	        ps.setInt(8, tarea.getId());

	        int filasAfectadas = ps.executeUpdate();

	        if (filasAfectadas > 0) {
	            actualizado = true;
	        }

	        ps.close();
	        cnx.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return actualizado;
	}

	

	@Override
	public boolean eliminar(int idTarea) {
	    boolean eliminado = false;
	    String sql = "DELETE FROM Tarea WHERE id = ?";
	    Connection cnx = DataBase.getConexion();

	    try {
	        PreparedStatement ps = cnx.prepareStatement(sql);
	        ps.setInt(1, idTarea);

	        int filasAfectadas = ps.executeUpdate();

	        if (filasAfectadas > 0) {
	            eliminado = true;
	        }

	        ps.close();
	        cnx.close();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return eliminado;
	}

	@Override
	public List<Tarea> buscarPorCategoria(int idCategoria) {
	List<Tarea> listaTarea = new ArrayList<Tarea>();
	String sql = " {CALL SP_ObtenerTareasPorCategoria(?)} ";
	Connection cnx = DataBase.getConexion();
	
	try {
		
		CallableStatement cs = cnx.prepareCall(sql);
		cs.setInt(1, idCategoria);
		ResultSet rs = cs.executeQuery();
		while(rs.next()) {
			Tarea tarea = new Tarea();
		    tarea.setId(rs.getInt("id"));	
		    tarea.setDescripcion(rs.getString("Descripcion"));
		    tarea.setFecha_Creacion(rs.getString("Fecha_Creacion"));
		    tarea.setFecha_Limite(rs.getString("Fecha_Limite"));
			tarea.setPrioridad(rs.getString("Prioridad"));
			tarea.setPrioridad(rs.getString("Prioridad"));
			tarea.setEstado(rs.getString("Estado"));
			tarea.setFecha_Finalizacion(rs.getString("Fecha_Finalizacion"));
	        Categoria categoria = new Categoria (rs.getInt("Categoria_ID"),rs.getString("NombreCategoria"));
		    tarea.setCategoria(categoria);
		    listaTarea.add(tarea);
			
		}
		
		rs.close(); cs.close(); cnx.close();
		
	}
	catch (SQLException e) {
		e.printStackTrace();
	}
	
		return listaTarea;
	}

}
