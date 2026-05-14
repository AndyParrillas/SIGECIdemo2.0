package Persistencai;

import Logica.Horario;
import Logica.Usuario;
import Persistencai.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControladorP {
    
    HorarioJpaController horaJPA = new HorarioJpaController();
    OdontologoJpaController odontoJPA = new OdontologoJpaController();
    PacienteJpaController pacJPA = new PacienteJpaController();
    PersonaJpaController persJPA = new PersonaJpaController();
    ResponsableJpaController respJPA = new ResponsableJpaController();
    SecretarioJpaController secreJPA = new SecretarioJpaController();
    TurnoJpaController turnJPA = new TurnoJpaController();
    UsuarioJpaController usuJPA = new UsuarioJpaController();

    
    //Aqui estan los metodos
   

    public void crearUsuario(Usuario usu) {
      usuJPA.create(usu);
    }

    public List<Usuario> getUsuarios() {
       return usuJPA.findUsuarioEntities();
    }

    public void borrarUsuario(int id) {
        try {
            usuJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladorP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Usuario traerUsuario(int id) {
         return usuJPA.findUsuario(id);
    }

    public void editarUsuario(Usuario usu) {
        try {
            usuJPA.edit(usu);
        } catch (Exception ex) {
            Logger.getLogger(ControladorP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void crearHorario(Horario hora) {
        horaJPA.create(hora);
    }

    public List<Horario> getHorario() {
        return horaJPA.findHorarioEntities();
    }

    public Horario traerHorario(int id) {
        return horaJPA.findHorario(id);
    }

    public void editarHorario(Horario editH) {
        try {
            horaJPA.edit(editH);
        } catch (Exception ex) {
            Logger.getLogger(ControladorP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void borrarHorario(int id) {
        try {
            horaJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladorP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    
    
}
