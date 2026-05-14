package Servlets;

import Logica.Odontologo;
import Persistencai.OdontologoJpaController;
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


@WebServlet(name = "SvOdontologo", urlPatterns = {"/SvOdontologo"})
public class SvOdontologo extends HttpServlet {

    OdontologoJpaController odontoV = new OdontologoJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Odontologo> listaOdontologo = new ArrayList<Odontologo>();
        
        listaOdontologo = odontoV.findOdontologoEntities();
        HttpSession sesionO = request.getSession();
        sesionO.setAttribute("listaOdontologo", listaOdontologo);
        
        response.sendRedirect("verOdonto.jsp");
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        try {
            odontoV.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(SvOdontologo.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        response.sendRedirect("SvOdontologo");
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
