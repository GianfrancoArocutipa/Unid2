/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class UsuarioGFAA {
    private int id_usuario;
    private int id_rol;
    private String nombre_usuario;
    private String email;
    private String password;
    private String ip_designada;
    // Opcional: Para cargar el objeto Rol
    private RolGFAA rolGFAA; 

    // Constructor vacío
    public UsuarioGFAA() {
    }

    // Constructor con parámetros (solo datos de login/registro)
    public UsuarioGFAA(int id_usuario, int id_rol, String nombre_usuario, String email, String password, String ip_designada) {
        this.id_usuario = id_usuario;
        this.id_rol = id_rol;
        this.nombre_usuario = nombre_usuario;
        this.email = email;
        this.password = password;
        this.ip_designada = ip_designada;
    }

    // Getters y Setters
    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
    // ... (rest of the getters and setters for the other properties)
    public int getId_rol() {
        return id_rol;
    }

    public void setId_rol(int id_rol) {
        this.id_rol = id_rol;
    }

    public String getNombre_usuario() {
        return nombre_usuario;
    }

    public void setNombre_usuario(String nombre_usuario) {
        this.nombre_usuario = nombre_usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIp_designada() {
        return ip_designada;
    }

    public void setIp_designada(String ip_designada) {
        this.ip_designada = ip_designada;
    }

    public RolGFAA getRolGFAA() {
        return rolGFAA;
    }

    public void setRolGFAA(RolGFAA rolGFAA) {
        this.rolGFAA = rolGFAA;
    }
}