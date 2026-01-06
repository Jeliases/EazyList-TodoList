package app.controladores;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import app.dao.CategoriaDAO;
import app.dao.TareaDAO;
import app.modelos.Categoria;
import app.modelos.Tarea;
import app.modelos.Usuario;

/**
 * Servlet implementation class TareaIndexServlet
 */
@WebServlet("/buscar")
public class TareaIndexServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private void prepararVista(HttpServletRequest request) {
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Categoria> listCategorias = categoriaDAO.listarTodo();
        request.setAttribute("atrListaCategorias", listCategorias);    
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        prepararVista(request);
        request.getRequestDispatcher("/libro/index.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        prepararVista(request);   
        
        String accion = request.getParameter("accion");

        // Registrar tarea
        if ("registrar".equals(accion)) {
            registrarTarea(request, response);
        }
        // Actualizar tarea
        else if ("actualizar".equals(accion)) {
            actualizarTarea(request, response);
        }
        // Eliminar tarea
        else if ("eliminar".equals(accion)) {
            eliminarTarea(request, response);
        }
        // Buscar por categoría (acción predeterminada)
        else {
            int id_categoria = Integer.parseInt(request.getParameter("cmbCategoria"));
            TareaDAO tareaDAO = new TareaDAO();
            List<Tarea> listaTareas = tareaDAO.buscarPorCategoria(id_categoria);
            request.setAttribute("atrListaTareas", listaTareas);
            request.getRequestDispatcher("/libro/index.jsp").forward(request, response);
        }
    }

    private void registrarTarea(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Obtiene los datos del formulario
        String descripcion = request.getParameter("Descripcion");
        String fechaCreacion = request.getParameter("Fecha_Creacion");
        String fechaLimite = request.getParameter("Fecha_Limite");
        String prioridad = request.getParameter("Prioridad");
        String estado = request.getParameter("Estado");
        String fechaFinalizacion = request.getParameter("Fecha_Finalizacion");
        int categoriaId = Integer.parseInt(request.getParameter("Categoria_ID"));
        
        // Crea un Usuario (vacío o predeterminado)
        Usuario usuario = new Usuario();  // Si necesitas un Usuario específico, reemplázalo aquí.

        // Crea la tarea con los datos obtenidos
        Categoria categoria = new Categoria(categoriaId, "Categoria Nombre"); // Aquí debes obtener el nombre real de la categoría
        Tarea tarea = new Tarea(descripcion, fechaCreacion, fechaLimite, prioridad, estado, fechaFinalizacion, categoria, usuario);
        
        // Llama al método registrar
        int idGenerado = new TareaDAO().registrar(tarea);
        
        if (idGenerado > 0) {
            response.sendRedirect("tareas.jsp?mensaje=Tarea registrada con éxito");
        } else {
            response.sendRedirect("tareas.jsp?mensaje=Error al registrar tarea");
        }
    }

    private void actualizarTarea(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        int idTarea = Integer.parseInt(request.getParameter("ID"));
        String descripcion = request.getParameter("Descripcion");
        String fechaCreacion = request.getParameter("Fecha_Creacion");
        String fechaLimite = request.getParameter("Fecha_Limite");
        String prioridad = request.getParameter("Prioridad");
        String estado = request.getParameter("Estado");
        String fechaFinalizacion = request.getParameter("Fecha_Finalizacion");
        int categoriaId = Integer.parseInt(request.getParameter("Categoria_ID"));
        
       
        Usuario usuario = new Usuario(); 

 
        Categoria categoria = new Categoria(categoriaId, "Categoria Nombre"); // Aquí debes obtener el nombre real de la categoría
        Tarea tarea = new Tarea(idTarea, descripcion, fechaCreacion, fechaLimite, prioridad, estado, fechaFinalizacion, categoria, usuario);
        
   
        boolean actualizado = new TareaDAO().actualizar(tarea);
        
        if (actualizado) {
            response.sendRedirect("detalle.jsp?mensaje=Tarea actualizada con éxito");
        } else {
            response.sendRedirect("detalle.jsp?mensaje=Error al actualizar tarea");
        }
    }

    private void eliminarTarea(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idTarea = Integer.parseInt(request.getParameter("id"));
        
  
        boolean eliminado = new TareaDAO().eliminar(idTarea);
        
        if (eliminado) {
            response.sendRedirect("detalle.jsp?mensaje=Tarea eliminada con éxito");
        } else {
            response.sendRedirect("detalle.jsp?mensaje=Error al eliminar tarea");
        }
    }
}

