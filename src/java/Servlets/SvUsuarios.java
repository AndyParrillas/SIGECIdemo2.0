package Servlets;

import Logica.Controlador;
import Logica.Usuario;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvUsuarios", urlPatterns = {"/SvUsuarios"})
public class SvUsuarios extends HttpServlet {

    Controlador control = new Controlador();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      
    }

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        List<Usuario> listaUsuario = new ArrayList<Usuario>();
        
        
       listaUsuario = control.getUsuarios();
       
       HttpSession misesion = request.getSession();
       misesion.setAttribute("listaUsuarios",listaUsuario);
       
      
       
       System.out.println("Usuario:"+listaUsuario.get(0));
       
       response.sendRedirect("verUsuarios.jsp");
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String nombreU= request.getParameter("nombreU");
        String contra = request.getParameter("contrasenia");
        String rol = request.getParameter("rol");
        
        
        control.crearUsuario(nombreU, contra, rol);
        
        response.sendRedirect("SvUsuarios");
        
    }

  
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
