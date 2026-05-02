/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package procedimientosrepaso;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Jonatan
 */
public class Conexion {
    private static Connection conn;
    private static final String URL = "jdbc:mysql://localhost:3306/repaso2?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Elm@drid14";

    public static Connection getConexion() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            return conn;
        }
        
        try {
            // Cargar el driver correcto para la versión 5.1.49
            Class.forName("com.mysql.jdbc.Driver");  // ← ¡CORREGIDO!
            
            // Crear la conexión
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexión exitosa a 'repaso2'");
            
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: Driver de MySQL no encontrado");
            System.out.println("Asegúrate de tener mysql-connector-java-5.1.49.jar agregado al proyecto");
            e.printStackTrace();
            conn = null;
            
        } catch (SQLException e) {
            System.out.println("ERROR: No se pudo conectar a la base de datos");
            System.out.println("URL: " + URL);
            System.out.println("Usuario: " + USER);
            System.out.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
            conn = null;
        }
        
        return conn;
    }
    
}
