package Servlets;

import Logica.Horario;
import Logica.Odontologo;
import Logica.Usuario;
import Persistencai.HorarioJpaController;
import Persistencai.OdontologoJpaController;
import Persistencai.UsuarioJpaController;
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


@WebServlet(name = "SvEditOdonto", urlPatterns = {"/SvEditOdonto"})
public class SvEditOdonto extends HttpServlet {

    //Instancias para llamar las listas de las tablas
    UsuarioJpaController usuarioController = new UsuarioJpaController();
    
    HorarioJpaController horarioController = new HorarioJpaController();
   
    OdontologoJpaController odontologoController = new OdontologoJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        
        int id = Integer.parseInt(request.getParameter("id"));
        Odontologo odonE = odontologoController.findOdontologo(id);
        
       
        //Creamos las listas que vamos a necesitar
        List<Usuario> listaUsuario = new ArrayList<Usuario>();
        
       List<Horario> listaHorario = new ArrayList<Horario>(); 
       
        
       //Instancia para mandar a llamar la lista de los controladores Usuario 
       listaUsuario = usuarioController.findUsuarioEntities();
       
       //Instancia para mandar a llamar la lista de los controladores Horario
       listaHorario = horarioController.findHorarioEntities();
      
       
       
       HttpSession misesion = request.getSession();
       
       //Traern lista de usuarios
       misesion.setAttribute("listaUsuarios",listaUsuario);
       
       
       //traer lista de horarios
       misesion.setAttribute("listaHorario",listaHorario);
       
       //traer lista de odontologos
      
       
       misesion.setAttribute("editarOdontologo", odonE );
       
       //mandamos la informacion al jsp 
       response.sendRedirect("editarOdontologo.jsp");
        
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //declaramos variables 
        String nombre= request.getParameter("nombreO");
        String apellido = request.getParameter("apellidO");
        String dui = request.getParameter("dui");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac = request.getParameter("fecha_nac");
        String especialidad = request.getParameter("especialidad");
        String horaO = request.getParameter("horario");
        String usuO = request.getParameter("usuario");
        
        //Mandamos los parametros con la informacion para llenar la tabla 
        Odontologo odontologo = (Odontologo) request.getSession().getAttribute("editarOdontologo");
        odontologo.setNombre(nombre);
        odontologo.setApellido(apellido);
        odontologo.setDui(dui);
        odontologo.setTelefono(telefono);
        odontologo.setDireccion(direccion);
        
        //Metodo para ingresar fechas, conrtirlas a date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = null;
            startDate = sdf.parse(fechaNac);
            odontologo.setFecha_nac(startDate);
        } catch (ParseException ex) {
            Logger.getLogger(SvCreateOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        odontologo.setEspecialidad(especialidad);
        
        //Metodo para poder convertir a entero la cadena del select en el apartado horario
        Horario horario = new Horario();
        horario.setId_horario(Integer.parseInt(horaO));
        odontologo.setHorario(horario);
        
        
        //Metodo para poder convertir a entero la cadena del select en el apartado usuario
        Usuario usuario = new Usuario();
        usuario.setId_usuario(Integer.parseInt(usuO));
        odontologo.setUsuario(usuario);
        
        //Mandamos a editar en la BD
        try {
            odontologoController.edit(odontologo);
        } catch (Exception ex) {
            Logger.getLogger(SvEditOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
        response.sendRedirect("SvOdontologo");
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
