/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
import java.sql.Timestamp;
import java.sql.Timestamp; // <--- Importante para las fechas
public class ReclamoGFAA {
    private int id_reclamo;
    private int id_usuario;
    private int id_categoria;
    private Integer id_admin_asignado; // Integer para permitir valores NULL
    private String descripcion;
    private String estado; // Pendiente, En atención, Resuelto
    private Timestamp fecha_registro;
    private Timestamp fecha_actualizacion;

    // Constructor vacío
    public ReclamoGFAA() {
    }
    
    // Getters y Setters (solo se muestran los relevantes para el requisito 3)
    public int getId_reclamo() {
        return id_reclamo;
    }

    public void setId_reclamo(int id_reclamo) {
        this.id_reclamo = id_reclamo;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    // ... incluir el resto de Getters y Setters
    public Integer getId_admin_asignado() {
        return id_admin_asignado;
    }

    public void setId_admin_asignado(Integer id_admin_asignado) {
        this.id_admin_asignado = id_admin_asignado;
    }

    public Timestamp getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Timestamp fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Timestamp getFecha_actualizacion() {
        return fecha_actualizacion;
    }

    public void setFecha_actualizacion(Timestamp fecha_actualizacion) {
        this.fecha_actualizacion = fecha_actualizacion;
    }
}