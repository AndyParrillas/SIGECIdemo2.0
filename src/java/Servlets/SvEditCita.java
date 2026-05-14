package Servlets;

import Logica.Odontologo;
import Logica.Paciente;
import Logica.Turno;
import Persistencai.OdontologoJpaController;
import Persistencai.PacienteJpaController;
import Persistencai.TurnoJpaController;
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


@WebServlet(name = "SvEditCita", urlPatterns = {"/SvEditCita"})
public class SvEditCita extends HttpServlet {

    //Metodos para traer informacion de otra tablas
    OdontologoJpaController odontologoController = new OdontologoJpaController();
    
    PacienteJpaController pacienteController = new PacienteJpaController();
    
    TurnoJpaController turnoController = new TurnoJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        Turno turnoE = turnoController.findTurno(id);
        
        //Creamos las listas que vamos a mostrar en los select
        List<Odontologo> listaOdontologo = new ArrayList<Odontologo>();
        
        List<Paciente> listaPaciente = new ArrayList<Paciente>();
        
        //Instancia para traer la lista de odontologo
        listaOdontologo = odontologoController.findOdontologoEntities();
        
        //Instancia para traer la lista de paciente
        listaPaciente = pacienteController.findPacienteEntities();
        
        HttpSession sesioncita = request.getSession();
       
        //Mandamos la lista a los select caso Odontologo
        sesioncita.setAttribute("listaOdontologo", listaOdontologo);
       
        //Mandamos la lista a los select caso Paciente
        sesioncita.setAttribute("listaPaciente", listaPaciente);
        
        //Para listar la edicion
        sesioncita.setAttribute("editarTurno", turnoE);
        
        
        response.sendRedirect("editarCita.jsp");
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       
        String fechaCita = request.getParameter("fechaCita");
        String horaCita = request.getParameter("horaCita");
        String tratamient = request.getParameter("tratamiento");
        String pacienteC = request.getParameter("odontologo");
        String odontologoC = request.getParameter("paciente");
        
        
        Turno turno = (Turno) request.getSession().getAttribute("editarTurno");
        //Metodo para ingresar fechas, conrtirlas a date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = null;
            startDate = sdf.parse(fechaCita);
            turno.setFecha_turno(startDate);
        } catch (ParseException ex) {
            Logger.getLogger(SvCreateOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        turno.setHora_turno(horaCita);
        turno.setTratamiento(tratamient);
        
        
        
        //Metodo para convetir las variables a int
        Paciente paciente = new Paciente();
        paciente.setId(Integer.parseInt(pacienteC));
        turno.setPaciente(paciente);
        
        //Metrodo para convertir las variables a int
        Odontologo odontologo = new Odontologo();
        odontologo.setId(Integer.parseInt(odontologoC));
        turno.setOdontologo(odontologo);
        
        
        try {
            turnoController.edit(turno);
        } catch (Exception ex) {
            Logger.getLogger(SvEditCita.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        response.sendRedirect("SvCita");
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
