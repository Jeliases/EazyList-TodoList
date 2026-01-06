package app.controladores;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import app.dao.TareaDAO;
import app.modelos.Tarea;

/**
 * Servlet implementation class TareaDetalleServlet
 */
@WebServlet("/detalle")
public class TareaDetalleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Cambiar 'ID' por 'id' para que coincida con el parámetro que envías desde el enlace
        int idTarea = Integer.parseInt(request.getParameter("id"));
        TareaDAO tareaDAO = new TareaDAO();
        Tarea tareaBuscado = tareaDAO.buscarPorID(idTarea);
        request.setAttribute("atrTareaDetalle", tareaBuscado);
        request.getRequestDispatcher("/libro/detalle.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/libro/detalle.jsp").forward(request, response);
    }
}
