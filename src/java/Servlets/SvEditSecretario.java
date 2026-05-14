package Servlets;

import Logica.Secretario;
import Logica.Usuario;
import Persistencai.SecretarioJpaController;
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


@WebServlet(name = "SvEditSecretario", urlPatterns = {"/SvEditSecretario"})
public class SvEditSecretario extends HttpServlet {

    //Aqui llamamos los datos que necesitamos en nuestro insertar
    UsuarioJpaController usuarioController = new UsuarioJpaController();
    
    SecretarioJpaController secretarioController = new SecretarioJpaController();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        int id = Integer.parseInt(request.getParameter("id"));
        Secretario secre = secretarioController.findSecretario(id);
        
        
        
        //Metodo para traer la lista de Usuario
        List<Usuario> listaUsuario = new ArrayList<Usuario>();
        
        listaUsuario = usuarioController.findUsuarioEntities();
        
        HttpSession misesion = request.getSession();
        
        //metodo para la traida de la info de usuarios
        misesion.setAttribute("listaUsuario", listaUsuario);
        
        misesion.setAttribute("editarSecre", secre);
        
        response.sendRedirect("editarSecretario.jsp");
        
        
        
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Creamos las variables para poder guardar la informacion
        String nombreS = request.getParameter("nombreS");
        String apellidoS = request.getParameter("apellidS");
        String dui = request.getParameter("dui");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac = request.getParameter("fecha_nac");
        String usuarioS = request.getParameter("usuarioS");
        String areaT = request.getParameter("areaT");
        
        Secretario secretario = (Secretario) request.getSession().getAttribute("editarSecre");
        secretario.setNombre(nombreS);
        secretario.setApellido(apellidoS);
        secretario.setDui(dui);
        secretario.setTelefono(telefono);
        secretario.setDireccion(direccion);
        
         //Metodo para ingresar fechas, conrtirlas a date
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = null;
            startDate = sdf.parse(fechaNac);
            secretario.setFecha_nac(startDate);
        } catch (ParseException ex) {
            Logger.getLogger(SvCreateOdonto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        //Metodo para poder convertir a entero la cadena del select en el apartado usuario
        Usuario usuario = new Usuario();
        usuario.setId_usuario(Integer.parseInt(usuarioS));
        secretario.setUsuario(usuario);
        
        secretario.setAreaT(areaT);
        
        
        try {
            //Metodo para editar en la BD
            secretarioController.edit(secretario);
        } catch (Exception ex) {
            Logger.getLogger(SvEditSecretario.class.getName()).log(Level.SEVERE, null, ex);
        }

        response.sendRedirect("SvSecretario");
        
        
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
