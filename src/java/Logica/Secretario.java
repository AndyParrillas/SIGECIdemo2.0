
package Logica;

import java.util.Date;
import javax.persistence.*;

@Entity
public class Secretario extends Persona {
    
    
    //private int id_secretario;
    private String areaT;
    @OneToOne
    private Usuario usuario;

    
    //Constructor Vacio sin variables
    public Secretario() {
    }

    //Super Constructor con las variables heredadas y las variables locales

    public Secretario(String areaT, Usuario usuario, int id, String dui, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dui, nombre, apellido, telefono, direccion, fecha_nac);
        this.areaT = areaT;
        this.usuario = usuario;
    }

    
    

    //Getter y Setter de las variables
    public String getAreaT() {
        return areaT;
    }

    public void setAreaT(String areaT) {
        this.areaT = areaT;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
    
    
}
