/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POJOs;

/**
 *
 * @author Jonatan
 */
public class Doctor {
    private Integer codigoDoctor;
    private String nombreDoctor;
    private String noColegiado;
    private String clinica;
    private int estado;

    public Doctor(Integer codigoDoctor, String nombreDoctor, String noColegiado, String clinica, int estado) {
        this.codigoDoctor = codigoDoctor;
        this.nombreDoctor = nombreDoctor;
        this.noColegiado = noColegiado;
        this.clinica = clinica;
        this.estado = estado;
    }
    

    public Doctor() {
    }

    /**
     * @return the codigoDoctor
     */
    public Integer getCodigoDoctor() {
        return codigoDoctor;
    }

    /**
     * @param codigoDoctor the codigoDoctor to set
     */
    public void setCodigoDoctor(Integer codigoDoctor) {
        this.codigoDoctor = codigoDoctor;
    }

    /**
     * @return the nombreDoctor
     */
    public String getNombreDoctor() {
        return nombreDoctor;
    }

    /**
     * @param nombreDoctor the nombreDoctor to set
     */
    public void setNombreDoctor(String nombreDoctor) {
        this.nombreDoctor = nombreDoctor;
    }

    /**
     * @return the noColegiado
     */
    public String getNoColegiado() {
        return noColegiado;
    }

    /**
     * @param noColegiado the noColegiado to set
     */
    public void setNoColegiado(String noColegiado) {
        this.noColegiado = noColegiado;
    }

    /**
     * @return the clinica
     */
    public String getClinica() {
        return clinica;
    }

    /**
     * @param clinica the clinica to set
     */
    public void setClinica(String clinica) {
        this.clinica = clinica;
    }

    /**
     * @return the estado
     */
    public int getEstado() {
        return estado;
    }

    /**
     * @param estado the estado to set
     */
    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    
    
}
