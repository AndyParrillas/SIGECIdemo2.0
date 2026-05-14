package Servlets;

import Logica.Paciente;
import Persistencai.PacienteJpaController;
import Persistencai.exceptions.NonexistentEntityException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvPaciente", urlPatterns = {"/SvPaciente"})
public class SvPaciente extends HttpServlet {

    PacienteJpaController pacienteController = new PacienteJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Paciente> listaPaciente = new ArrayList<Paciente>();
        listaPaciente = pacienteController.findPacienteEntities();
        
        HttpSession sesionP = request.getSession();
        sesionP.setAttribute("listaPaciente", listaPaciente);
        
        
        response.sendRedirect("verPacientes.jsp");
        
        
        
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            pacienteController.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(SvPaciente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        response.sendRedirect("SvPaciente");
        
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
