 package Logica;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;


@Entity
public class Odontologo extends Persona implements Serializable {
    
    //private int id_odontologo;
    private String especialidad;
    @OneToMany(mappedBy="odonto")
    private List<Turno> lisTurno;
    @OneToOne
    private Usuario usuario;
    @OneToOne
    private Horario horario;

    
    //Constructor sin parametros
    public Odontologo() {
    }

    
    //Super constructor que hereda de la clase Persona, tambien utilizamos las variables locales

    public Odontologo(String especialidad, List<Turno> lisTurno, Usuario usuario, Horario horario, int id, String dui, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        super(id, dui, nombre, apellido, telefono, direccion, fecha_nac);
        this.especialidad = especialidad;
        this.lisTurno = lisTurno;
        this.usuario = usuario;
        this.horario = horario;
    }
    
    
    
     //Getter y Setter de las variables locales
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<Turno> getLisTurno() {
        return lisTurno;
    }

    public void setLisTurno(List<Turno> lisTurno) {
        this.lisTurno = lisTurno;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }
    
    
    
}
