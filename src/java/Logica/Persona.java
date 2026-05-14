//Clase Principal, esta seria la clase madre para odontologo, paciente y secretario
package Logica;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.persistence.*;

@Entity
@Inheritance(strategy=InheritanceType.TABLE_PER_CLASS)
public class Persona implements Serializable {
  
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private int id;
   private String dui;
   private String nombre;
   private String apellido;
   private String telefono;
   private String direccion;
   @Temporal(TemporalType.DATE)
   private Date fecha_nac;

   
   //Constructor sin parametros
    public Persona() {
    }

    
    //Constructor con parametros

    public Persona(int id, String dui, String nombre, String apellido, String telefono, String direccion, Date fecha_nac) {
        this.id = id;
        this.dui = dui;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.fecha_nac = fecha_nac;
    }

 
    //Getter y Setter de las variables
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDui() {
        return dui;
    }

    public void setDui(String dui) {
        this.dui = dui;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Date getFecha_nac() {
        return fecha_nac;
    }

    public void setFecha_nac(Date fecha_nac) {
        this.fecha_nac = fecha_nac;
    }
   
   public String getFecha_nac_string(){
        String Locale;
              Locale locale = new Locale("es", "ES");
         DateFormat dateFormat = DateFormat.getDateInstance(DateFormat.DEFAULT, locale);
         String date = dateFormat.format(this.fecha_nac);
             System.out.print(date);
             return date;
   }
   
   public String getFecha_nac_format(){
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String date = simpleDateFormat.format(this.fecha_nac);
             return date;
   }
   
   
   
          
    
}
