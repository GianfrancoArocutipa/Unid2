/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author HP
 */

/**
 *
 * @author HP
 */
public class ClsConexionGFAA {
    
    // Eliminamos la variable de instancia 'con' ya que la conexión se creará bajo demanda.
    private String url = "jdbc:mysql://localhost:3306/gfaasisreclamos";
    private String user = "root";
    private String password = "";
    
    // Eliminamos el constructor, ya que no inicializa el objeto Connection
    // public ClsConexionGFAA(){ ... }

    // El método getConnection() ahora crea y devuelve una conexión nueva
    public Connection getConnection(){
        Connection con = null;
        try{
            // La carga del driver solo se hace una vez al inicio de la aplicación,
            // pero es seguro y común dejarlo aquí para entornos legacy.
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        }catch(ClassNotFoundException | SQLException e ){
            // Es crucial que esto se muestre si hay un error de conexión
            System.out.println("Error de Conexión GFAA: " + e.getMessage()); 
        }
        return con;
    }
}
