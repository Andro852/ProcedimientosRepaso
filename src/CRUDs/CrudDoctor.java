/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import POJOs.Doctor;
import procedimientosrepaso.Conexion;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Jonatan
 */
public class CrudDoctor {

    public void guardarDato(Doctor doctor){
        String sql="INSERT INTO doctor_87 (ESTADO,NOMBRE_DOCTOR_87,NO_COLEGIADO_87,CLINICA_87) values (?,?,?,?)";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
            
            ps.setBoolean(1, true);
            ps.setString(2, doctor.getNombreDoctor());
            ps.setString(3, doctor.getNoColegiado());
            ps.setString(4, doctor.getClinica());

            
           
            ps.execute();
            System.out.println("--REGISTRO INGRESADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL INSERTAR "+e);
        }
    }
    
    public void modificarDatos(Doctor doctor){
        String sql="UPDATE doctor_87 set NOMBRE_DOCTOR_87=?,NO_COLEGIADO_87=?,CLINICA_87=? WHERE ID_DOCTOR_87=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
            
        
            ps.setString(1, doctor.getNombreDoctor());
            ps.setString(2, doctor.getNoColegiado());
            ps.setString(3, doctor.getClinica());
            ps.setInt(4, doctor.getCodigoDoctor());
            
            ps.execute();
            System.out.println("--REGISTRO MODIFICADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL MODIFICAR "+e);
        }
    }
    
    public void eliminarDatos(Doctor doctor){
        String sql="DELETE FROM doctor_87 WHERE ID_DOCTOR_87=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
       
            ps.setInt(1, doctor.getCodigoDoctor());
            ps.execute();
            
            System.out.println("--REGISTRO ELIMINADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL ELIMINAR "+e);
        }
    }
    public void anularDatos(Doctor doctor){
        String sql="UPDATE doctor_87 SET estado=0 WHERE ID_DOCTOR_87=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
       
            ps.setInt(1, doctor.getCodigoDoctor());
            ps.execute();
            System.out.println("--REGISTRO ANULADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
    }
    public List<Doctor>mostrarDoctor(){
        List<Doctor>lista=new ArrayList<>();
        String sql="select * from doctor_87 order by ID_DOCTOR_87 desc";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
            ){
            while(rs.next()){
               Doctor doctor=new Doctor();
               doctor.setCodigoDoctor(rs.getInt("ID_DOCTOR_87"));
               doctor.setNombreDoctor(rs.getString("NOMBRE_DOCTOR_87"));
               doctor.setNoColegiado(rs.getString("NO_COLEGIADO_87"));
               doctor.setClinica(rs.getString("CLINICA_87"));
               doctor.setEstado(rs.getInt("ESTADO"));
               
               lista.add(doctor);
               
            }  
            
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
        return lista;
    }



}
