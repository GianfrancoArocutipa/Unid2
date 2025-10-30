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

public class SeguimientoGFAA {
    private int id_seguimiento;
    private int id_reclamo;
    private int id_usuario_accion; // ID del Administrador que actuó
    private String tipo_accion;
    private String observacion;
    private Timestamp fecha_accion;
    private String nombre_usuario_accion; // Para mostrar quién realizó la acción

    // Constructor vacío
    public SeguimientoGFAA() {
    }

    // Getters y Setters
    public int getId_seguimiento() { return id_seguimiento; }
    public void setId_seguimiento(int id_seguimiento) { this.id_seguimiento = id_seguimiento; }

    public int getId_reclamo() { return id_reclamo; }
    public void setId_reclamo(int id_reclamo) { this.id_reclamo = id_reclamo; }

    public int getId_usuario_accion() { return id_usuario_accion; }
    public void setId_usuario_accion(int id_usuario_accion) { this.id_usuario_accion = id_usuario_accion; }

    public String getTipo_accion() { return tipo_accion; }
    public void setTipo_accion(String tipo_accion) { this.tipo_accion = tipo_accion; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public Timestamp getFecha_accion() { return fecha_accion; }
    public void setFecha_accion(Timestamp fecha_accion) { this.fecha_accion = fecha_accion; }

    public String getNombre_usuario_accion() { return nombre_usuario_accion; }
    public void setNombre_usuario_accion(String nombre_usuario_accion) { this.nombre_usuario_accion = nombre_usuario_accion; }
}