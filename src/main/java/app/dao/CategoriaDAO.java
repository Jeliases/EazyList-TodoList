package app.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import app.dao.interfaces.ICategoria;
import app.modelos.Categoria;

public class CategoriaDAO implements ICategoria {

	@Override
	public List<Categoria> listarTodo() {
	  List<Categoria> listaCategorias = new ArrayList<Categoria>();
	  
	  Connection cnx = DataBase.getConexion();
	  String sql = "SELECT * FROM Categoria";
	  try {
		  PreparedStatement ps = cnx.prepareStatement(sql);
		  ResultSet rs = ps.executeQuery();
		  while(rs.next()) {
			  Categoria categoria = new Categoria();
			  categoria.setId(rs.getInt("ID"));
			  categoria.setNombre(rs.getString("Nombre"));
			  listaCategorias.add(categoria);
			  
	       }
		  rs.close(); ps.close(); cnx.close();
	}
	  catch (SQLException e) {
		  e.printStackTrace();

	}
		return listaCategorias;
	}

}
