package Logica;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;



@Entity
public class Paciente  extends Persona implements Serializable{
    
    //private int id_paciente;
    private boolean seguro;
    private String tipoSangre;
    @OneToOne
    private Responsable responsable;
    @OneToMany(mappedBy="paciente")
    private List<Turno> lisTurno;

    
    //Constructor sin parametros
    public Paciente() {
    }

    
    //Super Constructor donde ocupamos parametros de la clase Persona y las variables locales

    public Paciente(boolean seguro, String tipoSangre, Responsable responsable, List<Turno> lisTurno, int id, String dui, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dui, nombre, apellido, telefono, direccion, fecha_nac);
        this.seguro = seguro;
        this.tipoSangre = tipoSangre;
        this.responsable = responsable;
        this.lisTurno = lisTurno;
    }
    


    

    //Getter y Setter de las variables locales
    public boolean isSeguro() {
        return seguro;
    }

    public void setSeguro(boolean seguro) {
        this.seguro = seguro;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public Responsable getResponsable() {
        return responsable;
    }

    public void setResponsable(Responsable responsable) {
        this.responsable = responsable;
    }

    public List<Turno> getLisTurno() {
        return lisTurno;
    }

    public void setLisTurno(List<Turno> lisTurno) {
        this.lisTurno = lisTurno;
    }
    
    
    
    
    
}
