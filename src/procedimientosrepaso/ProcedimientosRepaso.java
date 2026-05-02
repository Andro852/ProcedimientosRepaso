/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package procedimientosrepaso;

import CRUDs.CrudDoctor;
import POJOs.Doctor;

/**
 *
 * @author Jonatan
 */
public class ProcedimientosRepaso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//++++++++++++CODIGO PARA GUARDAR+++++++++++++++
//        Doctor doctor=new Doctor();
//        doctor.setNombreDoctor("rob");
//        doctor.setNoColegiado("dhs");
//        doctor.setClinica("tet");
//        
//        
//        CrudDoctor crudDoctor=new CrudDoctor();
//        crudDoctor.guardarDato(doctor);
//   
//++++++++++++CODIGO PARA MODIFICAR++++++++++++
//        Doctor doctor=new Doctor();
//        doctor.setNombreDoctor("Jose Arana");
//        doctor.setNoColegiado("1234");
//        doctor.setClinica("asdf");
//
//        doctor.setCodigoDoctor(1);
//        
//        CrudDoctor crudDoctor=new CrudDoctor();
//        crudDoctor.modificarDatos(doctor);
     
//+++++++++++CODIGO PARA ELIMINAR+++++++++++++
        Doctor doctor=new Doctor();
        doctor.setCodigoDoctor(1);
        
        CrudDoctor crudDoctor=new CrudDoctor();
        crudDoctor.eliminarDatos(doctor);

//+++++++++++CODIGO PARA ANULAR+++++++++++++++
//        Doctor doctor=new Doctor();
//        doctor.setCodigoDoctor(4);
//        
//        CrudDoctor crudDoctor=new CrudDoctor();
//        crudDoctor.anularDatos(doctor);
    }
    
}
