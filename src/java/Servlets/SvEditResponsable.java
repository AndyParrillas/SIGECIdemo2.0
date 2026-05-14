package Servlets;

import Logica.Responsable;
import Persistencai.ResponsableJpaController;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvEditResponsable", urlPatterns = {"/SvEditResponsable"})
public class SvEditResponsable extends HttpServlet {

    ResponsableJpaController responsableController = new ResponsableJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        
        //Metodo para listar la tabla Responsable y poder mostrarla en el editar Responsable para poder editarla
        int id = Integer.parseInt(request.getParameter("id"));
        Responsable resp = responsableController.findResponsable(id);
        
        HttpSession respsession = request.getSession();
        respsession.setAttribute("editarResponsable", resp);
        
        response.sendRedirect("editarResponsable.jsp");
        
        
        
        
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
        
        Responsable responsable = (Responsable) request.getSession().getAttribute("editarResponsable");
        //Mandamos la informacion hacia la BD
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
        
        //Metodo para editar en la tabla
        try {
            responsableController.edit(responsable);
        } catch (Exception ex) {
            Logger.getLogger(SvEditResponsable.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        //Si todo esta bien lo redirecciona a la vista
        response.sendRedirect("SvCreateResponsable");
        
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
