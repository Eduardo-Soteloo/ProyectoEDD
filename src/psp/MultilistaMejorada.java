/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psp;

import edd.MultilistaDLC; 
import edd.NodoML;
public class MultilistaMejorada<T> extends MultilistaDLC<T> {
   /**
     
     * @param ruta 
     * @return
     */
    public NodoML<T> buscarNodoPorRuta(String[] ruta) {
        
        return buscarNodoRecursivo(super.getR(), ruta, 0); 
    }

    private NodoML<T> buscarNodoRecursivo(NodoML<T> r, String[] ruta, int nivel) {
        if (r == null || nivel >= ruta.length) {
            return null; 
        }

      
        NodoML<T> nodoEncontrado = super.busca(r, ruta[nivel]);

        if (nodoEncontrado == null) {
            return null; 
        }

        
        if (nivel == ruta.length - 1) {
            return nodoEncontrado;
        } else {
            return buscarNodoRecursivo(nodoEncontrado.getAbj(), ruta, nivel + 1);
        }
    }
}
