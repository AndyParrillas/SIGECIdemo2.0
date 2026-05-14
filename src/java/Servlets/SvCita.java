package Servlets;

import Logica.Turno;
import Persistencai.TurnoJpaController;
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


@WebServlet(name = "SvCita", urlPatterns = {"/SvCita"})
public class SvCita extends HttpServlet {

    TurnoJpaController turnoController = new TurnoJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Turno> listaTurno = new ArrayList<Turno>();
        
        listaTurno = turnoController.findTurnoEntities();
        
        HttpSession sesiont = request.getSession();
        
        sesiont.setAttribute("listaTurno", listaTurno);
        
        System.out.println("Cita:"+listaTurno.get(0));
        response.sendRedirect("vercita.jsp");
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        //Metodo para eliminar cita
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            turnoController.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(SvCita.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        response.sendRedirect("SvCita");
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
