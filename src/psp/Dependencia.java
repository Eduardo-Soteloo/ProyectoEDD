/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psp;

/**
 *
 * @author WorkStation
 */
public class Dependencia extends Datos
{
    private String cveD;
    private char tipo;

    public Dependencia(char tipo, String nombre)
    {
        super(nombre);
        this.cveD = genCVE('D');
        this.tipo = tipo;
    }
    
    /**
     * @return the cveD
     */
    public String getCveD()
    {
        return cveD;
    }

    /**
     * @param cveD the cveD to set
     */
    public void setCveD(String cveD)
    {
        this.cveD = cveD;
    }

    /**
     * @return the tipo
     */
    public char getTipo()
    {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(char tipo)
    {
        this.tipo = tipo;
    }

    @Override
    public String toString()
    {
        return getNombre();
    }
}
