package Servlets;

import Logica.Responsable;
import Persistencai.ResponsableJpaController;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvCreateResponsable", urlPatterns = {"/SvCreateResponsable"})
public class SvCreateResponsable extends HttpServlet {

    ResponsableJpaController responsableController = new ResponsableJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        
        //Metodo para mandar a la tabla como vista
        List<Responsable> listaResponsable = new ArrayList<Responsable>();
        
        listaResponsable = responsableController.findResponsableEntities();
        
        HttpSession repsesion = request.getSession();
        repsesion.setAttribute("listaResponsable", listaResponsable);
        
        
        response.sendRedirect("verResponsable.jsp");
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Metodo para insertar datos en la tabla
        String nombreR = request.getParameter("nombreR");
        String apellidoR = request.getParameter("apellidR");
        String dui = request.getParameter("dui");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac = request.getParameter("fecha_nac");
        String parentesco = request.getParameter("parentesco");
        
        //Mandamos la informacion hacia la BD
        Responsable responsable = new Responsable();
        responsable.setNombre(nombreR);
        responsable.setApellido(apellidoR);
        responsable.setDui(dui);
        responsable.setTelefono(telefono);
        responsable.setDireccion(direccion);
        //Metodo para guardar fechas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = null;
            startDate = sdf.parse(fechaNac);
            responsable.setFecha_nac(startDate);
        } catch (ParseException ex) {
            Logger.getLogger(SvCreateOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        responsable.setParentesco(parentesco);
        
        //Insertamos a la BD
        responsableController.create(responsable);
        
        //Si todo esta bien va redireccionar al index
        response.sendRedirect("SvCreateResponsable");
        
        
        
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
