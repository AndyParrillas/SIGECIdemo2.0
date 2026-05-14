package Servlets;

import Logica.Controlador;
import Logica.Horario;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvHorario", urlPatterns = {"/SvHorario"})
public class SvHorario extends HttpServlet {

    Controlador horaC = new Controlador();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Horario> listaHorario = new ArrayList<Horario>();
        
        listaHorario = horaC.getHorario();
        
        HttpSession horaL = request.getSession();
        horaL.setAttribute("listaHorario", listaHorario);
        
        
        response.sendRedirect("verHorarios.jsp");
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String horarioI = request.getParameter("horarioI");
        String horarioF = request.getParameter("horarioF");
        
        horaC.crearHorario(horarioI, horarioF);
        
        response.sendRedirect("SvHorario");
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
