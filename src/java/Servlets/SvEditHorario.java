
package Servlets;

import Logica.Controlador;
import Logica.Horario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvEditHorario", urlPatterns = {"/SvEditHorario"})
public class SvEditHorario extends HttpServlet {

    Controlador horaE = new Controlador();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Horario hora = horaE.traerHorario(id);
        
        HttpSession hEditar = request.getSession();
        hEditar.setAttribute("editarHora", hora);
        
        response.sendRedirect("editarHorario.jsp");
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String horarioI = request.getParameter("horarioI");
        String horarioF = request.getParameter("horarioF");
        
        Horario editH = (Horario) request.getSession().getAttribute("editarHora");
        editH.setHorario_inicio(horarioI);
        editH.setHorario_fin(horarioF);
        
        horaE.editarHorario(editH);
        
        response.sendRedirect("SvHorario");
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
