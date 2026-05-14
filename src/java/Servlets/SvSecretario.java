package Servlets;

import Logica.Secretario;
import Persistencai.SecretarioJpaController;
import Persistencai.exceptions.NonexistentEntityException;
import java.io.IOException;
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


@WebServlet(name = "SvSecretario", urlPatterns = {"/SvSecretario"})
public class SvSecretario extends HttpServlet {

    SecretarioJpaController secretarioController = new SecretarioJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        List<Secretario> listaSecretario = new ArrayList<Secretario>();
        listaSecretario = secretarioController.findSecretarioEntities();
        
        HttpSession sesionsecre =  request.getSession();
        sesionsecre.setAttribute("listaSecretario", listaSecretario);
        
        response.sendRedirect("verSecretario.jsp");
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        int id = Integer.parseInt(request.getParameter("id"));
        
        try {
            secretarioController.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(SvSecretario.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        response.sendRedirect("SvSecretario");
        
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
