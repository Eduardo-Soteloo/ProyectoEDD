/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psp;

import java.io.Serializable;

/**
 *
 * @author WorkStation
 */
public class Especialidad extends Datos
{
    private String cveE;
    private int nCamas;
    private int nMedicos;
    private int nPacientes;
    
    public Especialidad(int nCamas, int nMedicos, String nombre)
    {
        super(nombre);
        this.cveE = genCVE('E');
        this.nCamas = nCamas;
        this.nMedicos = nMedicos;
    }
    
    /**
     * @return the cveE
     */
    public String getCveE()
    {
        return cveE;
    }

    /**
     * @param cveE the cveE to set
     */
    public void setCveE(String cveE)
    {
        this.cveE = cveE;
    }

    /**
     * @return the nCamas
     */
    public int getnCamas()
    {
        return nCamas;
    }

    /**
     * @param nCamas the nCamas to set
     */
    public void setnCamas(int nCamas)
    {
        this.nCamas = nCamas;
    }

    /**
     * @return the nMedicos
     */
    public int getnMedicos()
    {
        return nMedicos;
    }

    /**
     * @param nMedicos the nMedicos to set
     */
    public void setnMedicos(int nMedicos)
    {
        this.nMedicos = nMedicos;
    }
    
    
    /**
     * @return the nPacientes
     */
    public int getnPacientes()
    {
        return nPacientes;
    }

    /**
     * @param nPacientes the nPacientes to set
     */
    public void setnPacientes(int nPacientes)
    {
        this.nPacientes = nPacientes;
    }

    @Override
    public String toString()
    {
        return getNombre();
    }    
}
