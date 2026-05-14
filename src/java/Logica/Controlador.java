package Logica;

import Persistencai.ControladorP;
import java.util.ArrayList;
import java.util.List;


public class Controlador {
    
    ControladorP ctrlp = new ControladorP();
    
    //Esta clase controladora sirve para intermediaria con los JPA controllers que se conectan con la base de datos
    //Aqui estaran hechos los crud de horarios y usuarios como ejemplos
    //Metodo para crear usuario en la controladora de la persistencia
    public void crearUsuario (String nombreU, String contrasenia, String rol){
        Usuario usu = new Usuario();
        usu.setNombreU(nombreU);
        usu.setContrasenia(contrasenia);
        usu.setRol(rol);
        ctrlp.crearUsuario(usu);
    }

    //metodo para traer la lista de usuario en la controladora de la persistencia
    public List<Usuario> getUsuarios() {
        return ctrlp.getUsuarios();
    }

    //Metodo para borrar el usuario en la controladora de la persistencia
    public void borrarUsuario(int id) {
        ctrlp.borrarUsuario(id);
    }

    //Metodo para traer la informacion por id, metodo para editar usuarios
    public Usuario traerUsuario(int id) {
        return ctrlp.traerUsuario(id);
    }

    //Metodo para editar Usuario en la controladora de la persistencia
    public void editarUsuario(Usuario usu) {
        ctrlp.editarUsuario(usu);
    }

    //Metodo para crear el Horario en la controladora de la persistencia
    public void crearHorario(String horarioI, String horarioF) {
        Horario hora = new Horario();
        hora.setHorario_inicio(horarioI);
        hora.setHorario_fin(horarioF);
        ctrlp.crearHorario(hora);
    }
    
    

    //Metodo para traer una lista de horarios
    public List<Horario> getHorario() {
        return ctrlp.getHorario();
    }

    //Metodo para traer un horario, sirve para mandar al servlet
    public Horario traerHorario(int id) {
        return ctrlp.traerHorario(id);
    }

    //Metodo para editar el horario en la peristencia
    public void editarHorario(Horario editH) {
        ctrlp.editarHorario(editH);
    }

    //Metodo para borrar el horario en la persistencia
    public void borrarHorario(int id) {
        ctrlp.borrarHorario(id);
    }

    
    //Metodopara validar el usuario en el login
    public boolean comprobarIngreso(String usuario, String contrasenia) {
        
        boolean ingreso = false;
        
        List<Usuario> listaUsuario = new ArrayList<Usuario>();
        listaUsuario = ctrlp.getUsuarios();
        
        for(Usuario usu:listaUsuario){
            if(usu.getNombreU().equals(usuario)){
                if(usu.getContrasenia().equals(contrasenia)){
                    ingreso = true;
                }
                else{
                    ingreso = false;
                }
            }
        }
        return ingreso;
    }
    
    
}
