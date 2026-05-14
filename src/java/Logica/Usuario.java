package Logica;

import java.io.Serializable;
import javax.persistence.*;


@Entity
public class Usuario implements Serializable {
    
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id_usuario;
    private String nombreU;
    private String contrasenia;
    private String rol;

    //Constructor sin parametros
    public Usuario() {
    }

    //Constructor con parametros
    public Usuario(int id_usuario, String nombreU, String contrasenia, String rol) {
        this.id_usuario = id_usuario;
        this.nombreU = nombreU;
        this.contrasenia = contrasenia;
        this.rol = rol;
    }

    
    //Getter y Setter
    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombreU() {
        return nombreU;
    }

    public void setNombreU(String nombreU) {
        this.nombreU = nombreU;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    
    
    
    
    
}
