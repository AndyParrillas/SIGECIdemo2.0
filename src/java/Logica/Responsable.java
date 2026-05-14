package Logica;

import java.util.Date;
import javax.persistence.*;

@Entity
public class Responsable extends Persona{
    
    //private int ind_responsable;
    private String parentesco;

    
    //Constructor sin parametros
    public Responsable() {
    }

    
    //Super Constructor heredado de la clase Persona con las variables locales 

    public Responsable(String parentesco, int id, String dui, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dui, nombre, apellido, telefono, direccion, fecha_nac);
        this.parentesco = parentesco;
    }
    
    

    //Getter y Setter
    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }
    
    
    
}
