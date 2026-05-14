package Logica;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.persistence.*;

@Entity
@Table(name="turno",
        uniqueConstraints=
                @UniqueConstraint(columnNames={"fecha_turno","hora_turno"}))
public class Turno implements Serializable {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id_turno;
    @Temporal(TemporalType.DATE)
    @Column(name="fecha_turno")
    private Date fecha_turno;
    @Column(name="hora_turno")
    private String hora_turno;
    private String tratamiento;
    
    
    //Objeto para mapear los turnos
    @ManyToOne
    @JoinColumn(name="id_Odonto")
    private Odontologo odonto;

    //Objeto para mapear los pacientes por turno
    @ManyToOne
    @JoinColumn(name="id_Pacien")
    private Paciente paciente;
    
    
    
    //Constructor sin parametros
    public Turno() {
    }

    
    //Constructor con parametros
    public Turno(int id_turno, Date fecha_turno, String hora_turno, String tratamiento) {
        this.id_turno = id_turno;
        this.fecha_turno = fecha_turno;
        this.hora_turno = hora_turno;
        this.tratamiento = tratamiento;
    }

    
    //Getter y Setter
    public int getId_turno() {
        return id_turno;
    }

    public void setId_turno(int id_turno) {
        this.id_turno = id_turno;
    }

    public Date getFecha_turno() {
        return fecha_turno;
    }

    public void setFecha_turno(Date fecha_turno) {
        this.fecha_turno = fecha_turno;
    }

    public String getHora_turno() {
        return hora_turno;
    }

    public void setHora_turno(String hora_turno) {
        this.hora_turno = hora_turno;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }
    
    public void setPaciente(Paciente paciente){
        this.paciente = paciente;
    }
    
    public Paciente getPaciente(){
        return paciente;
    }
    
    
    public void setOdontologo(Odontologo odontologo){
        this.odonto = odontologo;
    }
    
    public Odontologo getOdontologo(){
        return odonto;
    }
    
    
    public String getFecha_turno_string(){
        String Locale;
              Locale locale = new Locale("es", "ES");
         DateFormat dateFormat = DateFormat.getDateInstance(DateFormat.DEFAULT, locale);
         String date = dateFormat.format(this.fecha_turno);
             System.out.print(date);
             return date;
   }
     public String getFecha_turno_format(){
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String date = simpleDateFormat.format(this.fecha_turno);
             return date;
   }
    
}
