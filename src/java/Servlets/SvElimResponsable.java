package Servlets;

import Persistencai.ResponsableJpaController;
import Persistencai.exceptions.NonexistentEntityException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(name = "SvElimResponsable", urlPatterns = {"/SvElimResponsable"})
public class SvElimResponsable extends HttpServlet {

    ResponsableJpaController responsableController = new ResponsableJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
       
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            responsableController.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(SvElimResponsable.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        response.sendRedirect("SvCreateResponsable");
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
