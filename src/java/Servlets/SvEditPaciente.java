
package Servlets;

import Logica.Paciente;
import Logica.Responsable;
import Persistencai.PacienteJpaController;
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


@WebServlet(name = "SvEditPaciente", urlPatterns = {"/SvEditPaciente"})
public class SvEditPaciente extends HttpServlet {

    //Metodo para conectarse a los JPA controllers 
    PacienteJpaController pacienteController = new PacienteJpaController();
    
    ResponsableJpaController responsableController = new ResponsableJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        int id = Integer.parseInt(request.getParameter("id"));
        Paciente pacien = pacienteController.findPaciente(id);
        
        //Metodo para traerse la informacion de otra tabla
        List<Responsable> listaResponsable = new ArrayList<Responsable>();
        
        //traemos la lista
        listaResponsable = responsableController.findResponsableEntities();
        
        HttpSession sesiopacie = request.getSession();
        
        //Para llevar la lista de responsables
        sesiopacie.setAttribute("listaResponsable", listaResponsable);
        
        //Para llamar solo el que queremos editar
        sesiopacie.setAttribute("editarPaciente", pacien);
        
        response.sendRedirect("editarPaciente.jsp");
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        
        String nombreP = request.getParameter("nombreP");
        String apellidoP = request.getParameter("apellidP");
        String dui = request.getParameter("dui");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac = request.getParameter("fecha_nac");
        String tipoSangre = request.getParameter("tipoSangre");
        boolean seguro = Boolean.parseBoolean(request.getParameter("seguro"));
        String responsableP = request.getParameter("responsable");
        
        
        Paciente paciente = (Paciente) request.getSession().getAttribute("editarPaciente");
        paciente.setNombre(nombreP);
        paciente.setApellido(apellidoP);
         paciente.setDui(dui);
        paciente.setTelefono(telefono);
        paciente.setDireccion(direccion);
        //Metodo para ingresar fechas, conrtirlas a date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = null;
            startDate = sdf.parse(fechaNac);
            paciente.setFecha_nac(startDate);
        } catch (ParseException ex) {
            Logger.getLogger(SvCreateOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        paciente.setTipoSangre(tipoSangre);
        paciente.setSeguro(seguro);
        //Metodo para poder convertir a entero la cadena del select en el apartado responsable
        Responsable responsable = new Responsable();
        responsable.setId(Integer.parseInt(responsableP));
        paciente.setResponsable(responsable);
        
        //Metodo para editar
        try {
            pacienteController.edit(paciente);
        } catch (Exception ex) {
            Logger.getLogger(SvEditPaciente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        response.sendRedirect("SvPaciente");
        
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    
    }
}
