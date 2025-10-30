/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ModeloDAO;

/**
 *
 * @author HP
 */
import Config.ClsConexionGFAA;
import Modelo.ReclamoGFAA;
import Modelo.CategoriaGFAA;
import Modelo.SeguimientoGFAA;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReclamoDAOGFAA {
    ClsConexionGFAA cnGFAA = new ClsConexionGFAA();

    // Método auxiliar para listar categorías (Necesario para el JSP)
    public List<CategoriaGFAA> listarCategorias() {
        List<CategoriaGFAA> lista = new ArrayList<>();
        String sql = "SELECT * FROM Categoria";
        
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                CategoriaGFAA cGFAA = new CategoriaGFAA();
                cGFAA.setId_categoria(rs.getInt("id_categoria"));
                cGFAA.setNombre_categoria(rs.getString("nombre_categoria"));
                lista.add(cGFAA);
            }
        } catch (Exception e) {
            System.out.println("Error en ReclamoDAOGFAA.listarCategorias: " + e.getMessage());
        }
        return lista;
    }
    
    // Método para registrar el reclamo (Requisito 3)
    public boolean guardarReclamo(ReclamoGFAA rGFAA) {
        // id_usuario, id_categoria, descripcion, estado, fecha_registro
        String sql = "INSERT INTO Reclamo (id_usuario, id_categoria, descripcion) VALUES (?, ?, ?)";
        boolean exito = false;
        
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, rGFAA.getId_usuario());
            ps.setInt(2, rGFAA.getId_categoria());
            ps.setString(3, rGFAA.getDescripcion());
            
            // Nota: estado por defecto es 'Pendiente' en la base de datos

            if (ps.executeUpdate() > 0) {
                exito = true;
            }
        } catch (Exception e) {
            System.out.println("Error en ReclamoDAOGFAA.guardarReclamo: " + e.getMessage());
        }
        return exito;
    }
    
    // ... (Métodos listarCategorias y guardarReclamo permanecen iguales) ...

    // Método para listar reclamos de un usuario (Requisito 4: Criterio)
    public List<ReclamoGFAA> listarReclamosPorUsuario(int idUsuario) {
        List<ReclamoGFAA> lista = new ArrayList<>();
        // Se unen tablas para obtener la categoría, pero se podría buscar el nombre en la vista.
        // Aquí simplificamos la consulta para obtener los datos base.
        String sql = "SELECT R.* FROM Reclamo R WHERE R.id_usuario = ? ORDER BY R.fecha_registro DESC";
        
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idUsuario);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ReclamoGFAA rGFAA = new ReclamoGFAA();
                    rGFAA.setId_reclamo(rs.getInt("id_reclamo"));
                    rGFAA.setId_usuario(rs.getInt("id_usuario"));
                    rGFAA.setId_categoria(rs.getInt("id_categoria"));
                    rGFAA.setDescripcion(rs.getString("descripcion"));
                    rGFAA.setEstado(rs.getString("estado"));
                    rGFAA.setFecha_registro(rs.getTimestamp("fecha_registro"));
                    lista.add(rGFAA);
                }
            }
        } catch (Exception e) {
            System.out.println("Error en ReclamoDAOGFAA.listarReclamosPorUsuario: " + e.getMessage());
        }
        return lista;
    }

    // Método para obtener el historial de seguimiento por reclamo (Requisito 4: Descripción)
    public List<SeguimientoGFAA> listarSeguimientoPorReclamo(int idReclamo) {
        List<SeguimientoGFAA> lista = new ArrayList<>();
        // Unir con Usuario para saber quién realizó la acción (para el historial funcional)
        String sql = "SELECT S.*, U.nombre_usuario FROM Seguimiento S "
                   + "INNER JOIN Usuario U ON S.id_usuario_accion = U.id_usuario "
                   + "WHERE S.id_reclamo = ? ORDER BY S.fecha_accion ASC";
        
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idReclamo);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SeguimientoGFAA sGFAA = new SeguimientoGFAA();
                    sGFAA.setId_seguimiento(rs.getInt("id_seguimiento"));
                    sGFAA.setId_reclamo(rs.getInt("id_reclamo"));
                    sGFAA.setId_usuario_accion(rs.getInt("id_usuario_accion"));
                    sGFAA.setTipo_accion(rs.getString("tipo_accion"));
                    sGFAA.setObservacion(rs.getString("observacion"));
                    sGFAA.setFecha_accion(rs.getTimestamp("fecha_accion"));
                    sGFAA.setNombre_usuario_accion(rs.getString("nombre_usuario"));
                    lista.add(sGFAA);
                }
            }
        } catch (Exception e) {
            System.out.println("Error en ReclamoDAOGFAA.listarSeguimientoPorReclamo: " + e.getMessage());
        }
        return lista;
    }
    
    // Método auxiliar para obtener un reclamo por ID (necesario para ver detalle)
    public ReclamoGFAA obtenerReclamoPorId(int idReclamo) {
        ReclamoGFAA rGFAA = null;
        String sql = "SELECT R.*, C.nombre_categoria FROM Reclamo R "
                   + "INNER JOIN Categoria C ON R.id_categoria = C.id_categoria "
                   + "WHERE R.id_reclamo = ?";
        
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idReclamo);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    rGFAA = new ReclamoGFAA();
                    rGFAA.setId_reclamo(rs.getInt("id_reclamo"));
                    rGFAA.setDescripcion(rs.getString("descripcion"));
                    rGFAA.setEstado(rs.getString("estado"));
                    rGFAA.setFecha_registro(rs.getTimestamp("fecha_registro"));
                    // Se pueden añadir más atributos si es necesario para el detalle
                }
            }
        } catch (Exception e) {
            System.out.println("Error en ReclamoDAOGFAA.obtenerReclamoPorId: " + e.getMessage());
        }
        return rGFAA;
    }
}