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
public abstract class Datos implements Serializable
{
    private String nombre;
    private static int cve;

    public Datos()
    {
    }
    
    public Datos(String nombre)
    {
        this.nombre = nombre;
    }
        
    /**
     * @return the nombre
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    /**
     * @return the no
     */
    public static int getNo()
    {
        return cve;
    }

    /**
     * @param aNo the no to set
     */
    public static void setNo(int aNo)
    {
        cve = aNo;
    }
    
    public static String genCVE(char tipo)
    {
        String s=""+cve++;
        while (s.length()!=3)
        {            
            s="0"+s;
        }
        return tipo+s;
    }

    @Override
    public String toString()
    {
        return "nombre=" + nombre + '\n';
    }
    
}
