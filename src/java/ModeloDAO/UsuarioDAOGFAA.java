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
import Modelo.UsuarioGFAA;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Modelo.RolGFAA;

public class UsuarioDAOGFAA {
    ClsConexionGFAA cnGFAA = new ClsConexionGFAA();

    // NOTA: Se eliminó el parámetro 'ipCliente'
    public UsuarioGFAA validar(String email, String password) { 
        // Inicializamos el objeto a retornar como nulo
        UsuarioGFAA uGFAA = null; 
        
        String sql = "SELECT u.*, r.nombre_rol " +
                     "FROM Usuario u " +
                     "INNER JOIN Rol r ON u.id_rol = r.id_rol " +
                     "WHERE u.email = ? AND u.password = ?";
        
        // Uso de try-with-resources para el cierre automático y seguro
        try (Connection con = cnGFAA.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);
            
            // ResultSet también se cierra automáticamente
            try (ResultSet rs = ps.executeQuery()) {
                
                if (rs.next()) {
                    uGFAA = new UsuarioGFAA(); // Inicializamos solo si encontramos el usuario
                    
                    // Lógica de Asignación de datos (Se eliminó toda la verificación de IP)
                    String nombreRol = rs.getString("nombre_rol");
                    
                    uGFAA.setId_usuario(rs.getInt("id_usuario"));
                    uGFAA.setEmail(email);
                    uGFAA.setNombre_usuario(rs.getString("nombre_usuario"));
                    uGFAA.setId_rol(rs.getInt("id_rol"));
                    // uGFAA.setIp_designada(ipDesignada); // Esto ya no es necesario
                    uGFAA.setRolGFAA(new RolGFAA(rs.getInt("id_rol"), nombreRol));
                    
                } // Si rs.next() es false, uGFAA permanece nulo (credenciales incorrectas)
            } 
        } catch (Exception e) {
            System.out.println("Error en UsuarioDAOGFAA.validar: " + e.getMessage());
            uGFAA = null; 
        }
        return uGFAA;
    }
    
    // Aquí irían los métodos CRUD para el control de usuarios (Requisito 7)
}