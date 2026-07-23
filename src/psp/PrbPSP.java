/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package psp;

import clase.ManipulaArchivos;
import edd.Bicola;
import edd.ColasD;
import edd.ListaDL;
import edd.ListaDLCML;
import edd.Multilista;
import edd.NodoML;
import edd.MultilistaDLC;
import edd.NodoD;
import poo.Lecturas;

/**
 *
 * @author WorkStation
 */
public class PrbPSP
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        MultilistaDLC<Datos> m;
        ListaDL<Hospital[]> listaR;
        Bicola<Paciente> b;
        m = (MultilistaDLC) ManipulaArchivos.cargar("multilista.dat");
        if (m == null)
        {
            m = new MultilistaDLC();
        }
        listaR = (ListaDL<Hospital[]>) ManipulaArchivos.cargar("listaRemodelacion.dat");
        if (listaR == null)
        {
            listaR = new ListaDL<>();
        }
        b = (Bicola) ManipulaArchivos.cargar("bicola.dat");
        if (b == null)
        {
            b = new Bicola(new Paciente[100]);
        }

        String m1[] =
        {
            "Añadir", "Eliminar", "Editar", "Mandar hospital a remodelar", "Terminar remodelación",
            "Subir a tercer nivel", "Bajar de tercer nivel", "Alta de pacientes", "Mostrar", "Salir"
        };
        //añadir
        String m2[] =
        {
            "Dependencia", "Hospital", "Especialidad", "Paciente", "Cancelar"
        };
        String edD[] =
        {
            "Nombre", "Tipo"
        };
        String edH[] =
        {
            "Nombre", "Direccion", "Nivel"
        };
        String edE[] =
        {
            "Nombre", "Num camas", "Num medicos"
        };
        String edP[] =
        {
            "Nombre", "Estatus", "Vigencia"
        };
        int op1 = 0;
        do
        {
            System.out.println(Mtd.genMnu("Bienvenido", "Elija una opción a realizar", m1));
            op1 = Lecturas.enterosPositivos(true);
            switch (op1)
            {
                case 1:
                    //añadir
                    System.out.println(Mtd.genMnu("Añadir", "Elige el tipo de dato a ingresar", m2));
                    int op2 = Lecturas.enterosPositivos(true);
                    switch (op2)
                    {
                        case 1:
                            String sD[] = new String[1];
                            System.out.println("Tipo: ");
                            char tipD = Lecturas.caracter();
                            System.out.println("Nombre: ");
                            sD[0] = Lecturas.cadenas();
                            NodoML nD = new NodoML(new Dependencia(tipD, sD[0]), sD[0]);
                            m.setR(m.inserta(nD, m.getR(), sD, 0));
                            break;
                        case 2:
                            String sH[] = new String[2];
                            System.out.println("Ingresa la dependencia del hospital");
                            sH[0] = Lecturas.cadenas();
                            System.out.println("Direccion: ");
                            String dir = Lecturas.cadenas();
                            System.out.println("Nivel: ");
                            int nivel = Lecturas.enterosPositivos(true);
                            System.out.println("Nombre: ");
                            sH[1] = Lecturas.cadenas();
                            NodoML nH = new NodoML(new Hospital(dir, nivel, sH[1]), sH[1]);
                            m.setR(m.inserta(nH, m.getR(), sH, 0));
                            if (nivel >= 3)
                            {
                                String sE[] = new String[3];
                                sE[0] = sH[0];
                                sE[1] = sH[1];
                                sE[2] = "Neurocirugia";
                                m.setR(m.inserta(new NodoML(new Especialidad(10, 3, sE[2]), sE[2]), m.getR(), sE, 0));
                                sE[2] = "Oncologia";
                                m.setR(m.inserta(new NodoML(new Especialidad(10, 3, sE[2]), sE[2]), m.getR(), sE, 0));
                            }
                            break;
                        case 3:
                            String sE[] = new String[3];
                            System.out.println("Ingresa la dependencia del hospital");
                            sE[0] = Lecturas.cadenas();
                            System.out.println("Ingresa el nombre del hospital");
                            sE[1] = Lecturas.cadenas();
                            if (Mtd.existeEnRemodelacion(listaR, sE[1]))
                            {
                                System.out.println("AVISO: Este hospital está en remodelacion");
                                sE[1] = Mtd.obtenerNmbReferencia(listaR, sE[1]);
                            }
                            System.out.println("Camas: ");
                            int nCamas = Lecturas.enterosPositivos(true);
                            System.out.println("Medicos: ");
                            int nMedicos = Lecturas.enterosPositivos(true);
                            System.out.println("Nombre de la especialidad");
                            sE[2] = Mtd.validarNmbEsp();
                            NodoML nE = new NodoML(new Especialidad(nCamas, nMedicos, sE[2]), sE[2]);
                            m.setR(m.inserta(nE, m.getR(), sE, 0));
                            break;
                        case 4:
                            String sP[] = new String[4];
                            String sEsp[] = new String[3];
                            System.out.println("Ingresa la dependencia del hospital");
                            sP[0] = Lecturas.cadenas();
                            sEsp[0] = sP[0];
                            System.out.println("Ingresa el nombre del hospital");
                            sP[1] = Lecturas.cadenas();
                            sEsp[1] = sP[1];
                            if (Mtd.existeEnRemodelacion(listaR, sP[1]))
                            {
                                System.out.println("AVISO: Este hospital está en remodelacion");
                                sEsp[1] = Mtd.obtenerNmbReferencia(listaR, sP[1]);
                            }
                            System.out.println("Ingresa el nombre de la especialidad");
                            sP[2] = Lecturas.cadenas();
                            sEsp[2] = sP[2];
                            NodoML[] objEsp = new NodoML[2];
                            m.elimina(objEsp, m.getR(), sEsp, 0);
                            m.setR(objEsp[1]);
                            if (objEsp[0] != null)
                            {
                                m.inserta(objEsp[0], m.getR(), sEsp, 0);
                                if (objEsp[0].getObj() instanceof Especialidad e)
                                {
                                    if (Mtd.camasDisp(e) > 0)
                                    {
                                        System.out.println("Estatus: ");
                                        char status = Lecturas.caracter();
                                        System.out.println("Vigencia: ");
                                        String vigencia = Lecturas.cadenas();
                                        System.out.println("Sexo: ");
                                        char sexo = Lecturas.caracter();
                                        System.out.println("Nombre: ");
                                        sP[3] = Lecturas.cadenas();
                                        NodoML nP = new NodoML(new Paciente(status, vigencia, sexo, sP[3]), sP[3]);
                                        e.setnPacientes(e.getnPacientes() + 1);
                                        m.setR(m.inserta(nP, m.getR(), sP, 0));
                                    } else
                                    {
                                        System.out.println("No hay camas disponibles en esta especialidad");
                                    }
                                } else
                                {
                                    System.out.println("Esp no insttanciada como esp");
                                }
                            } else
                            {
                                System.out.println("No se encontro la especialidad");
                            }
                            break;
                        case 5:
                            System.out.println("Cancelando...");
                            break;
                        default:
                            System.out.println("Opc no valida");
                            break;
                    }
                    break;
                case 2:
                    //eliminar
                    System.out.println(Mtd.genMnu("Cancelar", "Elija un tipo de dato a eliminar", m2));
                    int op3 = Lecturas.enterosPositivos(true);
                    switch (op3)
                    {
                        case 1:
                            String eD[] = new String[1];
                            System.out.println("Ingrese la dependencia");
                            eD[0] = Lecturas.cadenas();
                            NodoML[] obj = new NodoML[2];
                            m.elimina(obj, m.getR(), eD, 0);
                            m.setR(obj[1]);
                            if (obj[0] != null)
                            {
                                System.out.println("Nodo eliminado= " + obj[0].getEtiqueta());
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 2:
                            String eH[] = new String[2];
                            System.out.println("Ingresa la dependencia del hospital");
                            eH[0] = Lecturas.cadenas();
                            System.out.println("Ingresa el nombre del hospital");
                            eH[1] = Lecturas.cadenas();
                            NodoML[] objH = new NodoML[2];
                            m.elimina(objH, m.getR(), eH, 0);
                            m.setR(objH[1]);
                            if (objH[0] != null)
                            {
                                System.out.println("Nodo eliminado= " + objH[0].getEtiqueta());
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 3:
                            String eE[] = new String[3];
                            System.out.println("Ingresa la dependencia del hospital");
                            eE[0] = Lecturas.cadenas();
                            System.out.println("Ingresa el nombre del hospital");
                            eE[1] = Lecturas.cadenas();
                            System.out.println("Ingresa el nombre de la especialidad");
                            eE[2] = Lecturas.cadenas();
                            NodoML[] objE = new NodoML[2];
                            m.elimina(objE, m.getR(), eE, 0);
                            m.setR(objE[1]);
                            if (objE[0] != null)
                            {
                                System.out.println("Nodo eliminado= " + objE[0].getEtiqueta());
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 4:
                            String eP[] = new String[4];
                            String ePE[] = new String[3];
                            System.out.println("Ingresa la dependencia del hospital");
                            eP[0] = Lecturas.cadenas();
                            ePE[0] = eP[0];
                            System.out.println("Ingresa el nombre del hospital");
                            eP[1] = Lecturas.cadenas();
                            ePE[1] = eP[1];
                            System.out.println("Ingresa el nombre de la especialidad");
                            eP[2] = Lecturas.cadenas();
                            ePE[2] = eP[2];
                            NodoML[] nElimPE = new NodoML[2];
                            m.elimina(nElimPE, m.getR(), ePE, 0);
                            m.setR(nElimPE[1]);
                            if (nElimPE[0] == null)
                            {
                                System.out.println("No se encontro la especialidad");
                            } else
                            {
                                m.inserta(nElimPE[0], m.getR(), ePE, 0);
                                if (nElimPE[0].getObj() instanceof Especialidad e)
                                {
                                    e.setnCamas(e.getnCamas() + 1);
                                    System.out.println("Ingresa el nombre del paciente");
                                    eP[3] = Lecturas.cadenas();
                                    NodoML objP[] = new NodoML[4];
                                    m.elimina(objP, m.getR(), eP, 0);
                                    m.setR(objP[1]);
                                    if (objP[0] != null)
                                    {
                                        System.out.println("Nodo eliminado= " + objP[0].getEtiqueta());
                                    } else
                                    {
                                        System.out.println("No se pudo eliminar");
                                    }
                                } else
                                {
                                    System.out.println("Error de instancia");
                                }
                            }
                            break;
                        default:
                            System.out.println("Opc no valida");
                            break;
                    }
                    break;
                case 3:
                    //editar
                    System.out.println(Mtd.genMnu("Editar", "Elija un tipo de dato a editar", m2));
                    int op4 = Lecturas.enterosPositivos(true);
                    switch (op4)
                    {
                        case 1:
                            String eD[] = new String[1];
                            System.out.println("Ingrese la dependencia");
                            eD[0] = Lecturas.cadenas();
                            NodoML[] obj = new NodoML[2];
                            m.elimina(obj, m.getR(), eD, 0);
                            m.setR(obj[1]);
                            if (obj[0] != null)
                            {
                                if (obj[0].getObj() instanceof Dependencia)
                                {
                                    System.out.println(Mtd.genMnu("Dependencia", "Elija un aspecto de la dependencia a editar", edD));
                                    Dependencia d = (Dependencia) obj[0].getObj();
                                    int hEd = Lecturas.enterosPositivos(true);
                                    switch (hEd)
                                    {
                                        case 1:
                                            System.out.println("Ingrese el nuevo nombre para " + d.getNombre());
                                            d.setNombre(Lecturas.cadenas());
                                            break;
                                        case 2:
                                            System.out.println("Ingrese el nuevo tipo para " + d.getNombre());
                                            d.setTipo(Lecturas.caracter());
                                            break;
                                        default:
                                            System.out.println("Opc no valida");
                                            break;
                                    }
                                    obj[0].setObj(d);
                                    obj[0].setEtiqueta(d.getNombre());
                                    eD[0] = d.getNombre();
                                    m.setR(m.inserta(obj[0], m.getR(), eD, 0));
                                } else
                                {
                                    System.out.println("Objeto no instanciado como dependencia");
                                }
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 2:
                            String eH[] = new String[2];
                            System.out.println("Ingrese la dependencia");
                            eH[0] = Lecturas.cadenas();
                            System.out.println("Ingrese el hospital");
                            eH[1] = Lecturas.cadenas();
                            if (Mtd.existeEnRemodelacion(listaR, eH[1]))
                            {
                                System.out.println("AVISO: Este hospital está en remodelacion");
                            }
                            NodoML[] objEH = new NodoML[2];
                            m.elimina(objEH, m.getR(), eH, 0);
                            m.setR(objEH[1]);
                            if (objEH[0] != null)
                            {
                                if (objEH[0].getObj() instanceof Hospital)
                                {
                                    System.out.println(Mtd.genMnu("Dependencia", "Elija un aspecto de la dependencia a editar", edH));
                                    Hospital d = (Hospital) objEH[0].getObj();
                                    int hEd = Lecturas.enterosPositivos(true);
                                    switch (hEd)
                                    {
                                        case 1:
                                            System.out.println("Ingrese el nuevo nombre para " + d.getNombre());
                                            d.setNombre(Lecturas.cadenas());
                                            break;
                                        case 2:
                                            System.out.println("Ingrese la nueva direccion para " + d.getNombre());
                                            d.setDir(Lecturas.cadenas());
                                            break;
                                        case 3:
                                            System.out.println("Ingrese el nuevo nivel para " + d.getNombre());
                                            d.setNivel(Lecturas.enterosPositivos(true));
                                            if (d.getNivel() == 3)
                                            {
                                                System.out.println("Cambios jajaj");
                                            }
                                        default:
                                            System.out.println("Opc no valida");
                                            break;
                                    }
                                    objEH[0].setObj(d);
                                    objEH[0].setEtiqueta(d.getNombre());
                                    eH[1] = d.getNombre();
                                    m.setR(m.inserta(objEH[0], m.getR(), eH, 0));
                                } else
                                {
                                    System.out.println("objeto no instanciado como hospital");
                                }
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 3:
                            String eE[] = new String[3];
                            System.out.println("Ingrese la dependencia");
                            eE[0] = Lecturas.cadenas();
                            System.out.println("Ingrese el hospital");
                            eE[1] = Lecturas.cadenas();
                            if (Mtd.existeEnRemodelacion(listaR, eE[1]))
                            {
                                System.out.println("AVISO: Este hospital está en remodelacion");
                                eE[1] = Mtd.obtenerNmbReferencia(listaR, eE[1]);
                            }
                            System.out.println("Ingrese el nombre de la especialidad");
                            eE[2] = Lecturas.cadenas();
                            System.out.println("");
                            NodoML[] objEE = new NodoML[2];
                            m.elimina(objEE, m.getR(), eE, 0);
                            m.setR(objEE[1]);
                            if (objEE[0] != null)
                            {
                                if (objEE[0].getObj() instanceof Especialidad)
                                {
                                    System.out.println(Mtd.genMnu("Especialidad", "Elija un aspecto de la dependencia a editar", edE));
                                    Especialidad d = (Especialidad) objEE[0].getObj();
                                    int hEd = Lecturas.enterosPositivos(true);
                                    switch (hEd)
                                    {
                                        case 1:
                                            System.out.println("Ingrese el nuevo nombre para " + d.getNombre());
                                            d.setNombre(Mtd.validarNmbEsp());
                                            break;
                                        case 2:
                                            System.out.println("Ingrese el nuevo numero de camas para " + d.getNombre());
                                            d.setnCamas(Lecturas.enterosPositivos(true));
                                            break;
                                        case 3:
                                            System.out.println("Ingrese el numero de medicos para " + d.getNombre());
                                            d.setnMedicos(Lecturas.enterosPositivos(true));
                                        default:
                                            System.out.println("Opc no valida");
                                            break;
                                    }
                                    objEE[0].setObj(d);
                                    objEE[0].setEtiqueta(d.getNombre());
                                    eE[2] = d.getNombre();
                                    m.setR(m.inserta(objEE[0], m.getR(), eE, 0));
                                } else
                                {
                                    System.out.println("objeto no instanciado como hospital");
                                }
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        case 4:
                            String eP[] = new String[4];
                            System.out.println("Ingrese la dependencia");
                            eP[0] = Lecturas.cadenas();
                            System.out.println("Ingrese el hospital");
                            eP[1] = Lecturas.cadenas();
                            if (Mtd.existeEnRemodelacion(listaR, eP[1]))
                            {
                                System.out.println("AVISO: Este hospital está en remodelacion");
                                eP[1] = Mtd.obtenerNmbReferencia(listaR, eP[1]);
                            }
                            System.out.println("Ingrese el nombre de la especialidad");
                            eP[2] = Lecturas.cadenas();
                            System.out.println("Ingrese el nombre del paciente");
                            eP[3] = Lecturas.cadenas();
                            System.out.println("");
                            NodoML[] objEP = new NodoML[2];
                            m.elimina(objEP, m.getR(), eP, 0);
                            m.setR(objEP[1]);
                            if (objEP[0] != null)
                            {
                                if (objEP[0].getObj() instanceof Paciente)
                                {
                                    System.out.println(Mtd.genMnu("Paciente", "Elija un aspecto del paciente a editar", edP));
                                    Paciente d = (Paciente) objEP[0].getObj();
                                    int hEd = Lecturas.enterosPositivos(true);
                                    switch (hEd)
                                    {
                                        case 1:
                                            System.out.println("Ingrese el nuevo nombre para " + d.getNombre());
                                            d.setNombre(Lecturas.cadenas());
                                            break;
                                        case 2:
                                            System.out.println("Ingrese el nuevo estatus para " + d.getNombre());
                                            d.setStatus(Lecturas.caracter());
                                            break;
                                        case 3:
                                            System.out.println("Ingrese la nueva vigencia " + d.getNombre());
                                            d.setVigencia(Lecturas.cadenas());
                                        default:
                                            System.out.println("Opc no valida");
                                            break;
                                    }
                                    objEP[0].setObj(d);
                                    objEP[0].setEtiqueta(d.getNombre());
                                    eP[3] = d.getNombre();
                                    m.setR(m.inserta(objEP[0], m.getR(), eP, 0));
                                } else
                                {
                                    System.out.println("objeto no instanciado como hospital");
                                }
                            } else
                            {
                                System.out.println("No se pudo eliminar");
                            }
                            break;
                        default:
                            System.out.println("Opc no valida");
                            break;
                    }
                    break;
                case 4:
                    System.out.println("====HOSPITAL EN REMODELACION====");
                    String hR[] = new String[2];
                    System.out.println("Ingrese la dependencia del hospital");
                    hR[0] = Lecturas.cadenas();
                    System.out.println("Ingrese el nombre del hospital a remodelar");
                    hR[1] = Lecturas.cadenas();
                    if (Mtd.existeEnRemodelacion(listaR, hR[1]))
                    {
                        System.out.println("Este hospital ya está en remodelacion");
                        break;
                    }
                    NodoML[] objHR = new NodoML[2];
                    m.elimina(objHR, m.getR(), hR, 0);
                    m.setR(objHR[1]);
                    if (objHR[0] != null)
                    {
                        String nmb;
                        do
                        {
                            System.out.println("Ingrese el nombre del hospital auxiliar");
                            nmb = Lecturas.cadenas();
                        } while (Mtd.existeHR(listaR.getR(), nmb));
                        System.out.println("Direccion: ");
                        String dir = Lecturas.cadenas();
                        System.out.println("Nivel: ");
                        int nivel = Lecturas.enterosPositivos(true);
                        Hospital hAux = new Hospital(dir, nivel, nmb);
                        NodoML nH = new NodoML(hAux, nmb);
                        Mtd.pasarEspecialidades(objHR[0], nH);
                        //inserta los dos hospitales (remodelado y temporal)
                        m.inserta(objHR[0], m.getR(), hR, 0);
                        m.inserta(nH, m.getR(), hR, 0);
                        //inserta los hospitales a la lista de temporales
                        Hospital[] arH =
                        {
                            (Hospital) objHR[0].getObj(), hAux
                        };
                        listaR.inserta(new NodoD<>(arH, hR[1]));
                    } else
                    {
                        System.out.println("No se encontro el hospital");
                    }
                    break;
                case 5:
                    System.out.println("====TERMINAR REMODELACION====");
                    String hT[] = new String[2];
                    System.out.println("Ingrese la dependencia del hospital");
                    hT[0] = Lecturas.cadenas();
                    System.out.println("Ingrese el nombre del hospital remodelado");
                    hT[1] = Lecturas.cadenas();
                    NodoML[] objRem = new NodoML[2];
                    m.elimina(objRem, m.getR(), hT, 0);
                    m.setR(objRem[1]);
                    if (objRem[0] != null)
                    {
                        NodoD<Hospital[]> nH = listaR.elimina(hT[1]);
                        if (nH != null)
                        {
                            NodoML[] objAux = new NodoML[2];
                            String arrAux[] =
                            {
                                hT[0], nH.getObj()[1].getNombre()
                            };
                            m.elimina(objAux, m.getR(), arrAux, 0);
                            m.setR(objAux[1]);
                            if (objAux[0] != null)
                            {
                                Mtd.pasarEspecialidades(objAux[0], objRem[0]);
                                System.out.println("Especialidades y pacientes movidos");
                            } else
                            {
                                System.out.println("Error inesperado . . .\nSe encontro el auxiliar en lista y no en la multilista");
                            }
                        } else
                        {
                            System.out.println("Hospital no encontrado en la lista de remodelaciones");
                        }
                        m.inserta(objRem[0], m.getR(), hT, 0);
                    } else
                    {
                        System.out.println("No se encontro el hospital");
                    }
                    break;
                case 6:
                    System.out.println("====SUBIR DE NIVEL====");
                    String hS[] = new String[2];
                    System.out.println("Ingrese la dependencia del hospital");
                    hS[0] = Lecturas.cadenas();
                    System.out.println("Ingrese el nombre del hospital a subir de nivel");
                    hS[1] = Lecturas.cadenas();
                    NodoML[] objUp = new NodoML[2];
                    m.elimina(objUp, m.getR(), hS, 0);
                    m.setR(objUp[1]);
                    if (objUp[0] != null)
                    {

                        if (objUp[0].getObj() instanceof Hospital h)
                        {
                            if (h.getNivel() == 3)
                            {
                                System.out.println("El hospital ya es de nivel 3");
                                m.inserta(objUp[0], m.getR(), hS, 0);
                            } else
                            {
                                h.setNivel(3);
                                objUp[0].setObj(h);
                                m.inserta(objUp[0], m.getR(), hS, 0);
                                String sE[] = new String[3];
                                sE[0] = hS[0];
                                sE[1] = hS[1];
                                if (Mtd.existeEnRemodelacion(listaR, sE[1]))
                                {
                                    System.out.println("AVISO: Este hospital está en remodelacion");
                                    sE[1] = Mtd.obtenerNmbReferencia(listaR, sE[1]);
                                }
                                sE[2] = "Neurocirugia";
                                m.setR(m.inserta(new NodoML(new Especialidad(10, 3, sE[2]), sE[2]), m.getR(), sE, 0));
                                sE[2] = "Oncologia";
                                m.setR(m.inserta(new NodoML(new Especialidad(10, 3, sE[2]), sE[2]), m.getR(), sE, 0));
                                System.out.println("El hospital " + hS[1] + " ha subido de nivel, Felicidades!");
                            }
                        }
                    } else
                    {
                        System.out.println("No se encontro el hospital");
                    }
                    break;
                case 7:
                    System.out.println("====BAJAR DE NIVEL====");

                    String hB[] = new String[2];
                    System.out.println("Ingrese la dependencia del hospital");
                    hB[0] = Lecturas.cadenas();
                    System.out.println("Ingrese el nombre del hospital a bajar de nivel");
                    hB[1] = Lecturas.cadenas();

                    NodoML<Datos>[] objDn = new NodoML[2];
                    m.elimina(objDn, m.getR(), hB, 0);
                    m.setR(objDn[1]);

                    if (objDn[0] == null)
                    {
                        System.out.println("No se encontró el hospital.");
                        break;
                    }

                    if (objDn[0].getObj() instanceof Hospital h)
                    {
                        if (h.getNivel() < 3)
                        {
                            if (h.getNivel() == 2)
                            {
                                System.out.println("El hospital " + h.getNombre() + " es ahora nivel 1");
                                h.setNivel(1);
                            } else
                            {
                                System.out.println("El hospital ya tiene el nivel mas bajo");
                            }
                            m.inserta(objDn[0], m.getR(), hB, 0);
                            break;
                        } else
                        {
                            Multilista hospital = new Multilista();
                            hospital.setR(objDn[0]);
                            ColasD<Paciente> colaN = new ColasD<>();
                            ColasD<Paciente> colaO = new ColasD<>();

                            String s[] =
                            {
                                h.getNombre(), "Oncologia"
                            };
                            NodoML[] arr = new NodoML[2];
                            hospital.elimina(arr, hospital.getR(), s, 0);
                            hospital.setR(arr[1]);

                            if (arr[0] == null)
                            {
                                System.out.println("No se encontro oncologia");
                            } else
                            {
                                System.out.println("Borrando oncologia . . .");
                                colaO = Mtd.genCola(arr[0]);
                            }

                            String ss[] =
                            {
                                h.getNombre(), "Neurocirugia"
                            };
                            arr = new NodoML[2];
                            hospital.elimina(arr, hospital.getR(), ss, 0);
                            hospital.setR(arr[1]);

                            if (arr[0] == null)
                            {
                                System.out.println("No se encontro neurocirugia");
                            } else
                            {
                                System.out.println("Borrando neurocirugia . . .");
                                colaN = Mtd.genCola(arr[0]);
                            }

                            System.out.println("El hospital " + h.getNombre() + " es ahora nivel 2");
                            h.setNivel(2);
                            m.inserta(objDn[0], m.getR(), hB, 0);
                            String ub = "";
                            //Recorrer los hospitales e insertar si hay espacio si es que las colas tienen datos
                            if ((colaN.getF() != null) || (colaO.getF() != null))
                            {
                                NodoML izq = hospital.getR().getAnt();
                                NodoML der = hospital.getR().getSig();
                                while (((izq != hospital.getR()) && (izq != null)) || ((der != hospital.getR()) && (der != null)))
                                {
                                    //RECORRIDO A LA IZQUIERDA
                                    if ((izq != hospital.getR()) && (izq != null))
                                    {
                                        if (izq.getObj() instanceof Hospital hh)
                                        {
                                            if (hh.getNivel() == 3)
                                            {
                                                Multilista haux = new Multilista();
                                                haux.setR(izq);
                                                //Mover neuro
                                                if (colaN.getF() != null)
                                                {
                                                    NodoML[] ar = new NodoML[2];
                                                    String[] sss =
                                                    {
                                                        izq.getEtiqueta(), "Neurocirugia"
                                                    };
                                                    haux.elimina(ar, haux.getR(), sss, 0);
                                                    haux.setR(ar[1]);
                                                    if (ar[0] == null)
                                                    {
                                                        System.out.println("Inesperadamente no se encontro neuro");
                                                    } else
                                                    {
                                                        if (ar[0].getObj() instanceof Especialidad e)
                                                        {
                                                            haux.inserta(ar[0], haux.getR(), sss, 0);
                                                            while ((colaN.getF() != null) && (Mtd.camasDisp(e) > 0))
                                                            {
                                                                Paciente pMov = colaN.elimina().getObj();
                                                                String[] ssss =
                                                                {
                                                                    izq.getEtiqueta(), "Neurocirugia", pMov.getNombre()
                                                                };
                                                                haux.inserta(new NodoML(pMov, pMov.getNombre()), haux.getR(), ssss, 0);
                                                                ub += pMov + " se encuentra en " + izq.getEtiqueta() + "\n";
                                                                e.setnPacientes(e.getnPacientes() + 1);
                                                            }
                                                        } else
                                                        {
                                                            System.out.println("Error linea 759");
                                                        }
                                                    }
                                                }
                                                //Mover onco
                                                if (colaO.getF() != null)
                                                {
                                                    NodoML[] ar = new NodoML[2];
                                                    String[] sss =
                                                    {
                                                        izq.getEtiqueta(), "Oncologia"
                                                    };
                                                    haux.elimina(ar, haux.getR(), sss, 0);
                                                    haux.setR(ar[1]);
                                                    if (ar[0] == null)
                                                    {
                                                        System.out.println("Inesperadamente no se encontro onco");
                                                    } else
                                                    {
                                                        if (ar[0].getObj() instanceof Especialidad e)
                                                        {
                                                            haux.inserta(ar[0], haux.getR(), sss, 0);
                                                            while ((colaO.getF() != null) && (Mtd.camasDisp(e) > 0))
                                                            {
                                                                Paciente pMov = colaO.elimina().getObj();
                                                                String[] ssss =
                                                                {
                                                                    izq.getEtiqueta(), "Oncologia", pMov.getNombre()
                                                                };
                                                                haux.inserta(new NodoML(pMov, pMov.getNombre()), haux.getR(), ssss, 0);
                                                                ub += pMov + " se encuentra en " + izq.getEtiqueta() + "\n";
                                                                e.setnPacientes(e.getnPacientes() + 1);
                                                            }
                                                        } else
                                                        {
                                                            System.out.println("Error linea 800");
                                                        }
                                                    }
                                                }
                                            }
                                        } else
                                        {
                                            System.out.println("ERROR DE INSTANCIA");
                                        }
                                        izq = izq.getAnt();
                                    }
                                    //RECORRIDO A LA DERECHA
                                    if (((der != hospital.getR()) && (der != null)))
                                    {
                                        if (der.getObj() instanceof Hospital hh)
                                        {
                                            if (hh.getNivel() == 3)
                                            {
                                                Multilista haux = new Multilista();
                                                haux.setR(der);
                                                //Mover neuro
                                                if (colaN.getF() != null)
                                                {
                                                    NodoML[] ar = new NodoML[2];
                                                    String[] sss =
                                                    {
                                                        der.getEtiqueta(), "Neurocirugia"
                                                    };
                                                    haux.elimina(ar, haux.getR(), sss, 0);
                                                    haux.setR(ar[1]);
                                                    if (ar[0] == null)
                                                    {
                                                        System.out.println("Inesperadamente no se encontro neuro");
                                                    } else
                                                    {
                                                        if (ar[0].getObj() instanceof Especialidad e)
                                                        {
                                                            haux.inserta(ar[0], haux.getR(), sss, 0);
                                                            while ((colaN.getF() != null) && (Mtd.camasDisp(e) > 0))
                                                            {
                                                                Paciente pMov = colaN.elimina().getObj();
                                                                String[] ssss =
                                                                {
                                                                    der.getEtiqueta(), "Neurocirugia", pMov.getNombre()
                                                                };
                                                                haux.inserta(new NodoML(pMov, pMov.getNombre()), haux.getR(), ssss, 0);
                                                                ub += pMov + " se encuentra en " + der.getEtiqueta() + "\n";
                                                                e.setnPacientes(e.getnPacientes() + 1);
                                                            }
                                                        } else
                                                        {
                                                            System.out.println("Error linea 858");
                                                        }
                                                    }
                                                }
                                                //Mover onco
                                                if (colaO.getF() != null)
                                                {
                                                    NodoML[] ar = new NodoML[2];
                                                    String[] sss =
                                                    {
                                                        der.getEtiqueta(), "Oncologia"
                                                    };
                                                    haux.elimina(ar, haux.getR(), sss, 0);
                                                    haux.setR(ar[1]);
                                                    if (ar[0] == null)
                                                    {
                                                        System.out.println("Inesperadamente no se encontro onco");
                                                    } else
                                                    {
                                                        if (ar[0].getObj() instanceof Especialidad e)
                                                        {
                                                            haux.inserta(ar[0], haux.getR(), sss, 0);
                                                            while ((colaO.getF() != null) && (Mtd.camasDisp(e) > 0))
                                                            {
                                                                Paciente pMov = colaO.elimina().getObj();
                                                                String[] ssss =
                                                                {
                                                                    der.getEtiqueta(), "Oncologia", pMov.getNombre()
                                                                };
                                                                haux.inserta(new NodoML(pMov, pMov.getNombre()), haux.getR(), ssss, 0);
                                                                ub += pMov + " se encuentra en " + der.getEtiqueta() + "\n";
                                                                e.setnPacientes(e.getnPacientes() + 1);
                                                            }
                                                        } else
                                                        {
                                                            System.out.println("Error linea 893");
                                                        }
                                                    }
                                                }
                                            }
                                        } else
                                        {
                                            System.out.println("ERROR DE INSTANCIA");
                                        }
                                        der = der.getSig();
                                    }
                                }
                            }

                            //En caso de aun tener pacientes se vacian en la bicola
                            if (colaN.getF() != null)
                            {
                                do
                                {
                                    Paciente pac = colaN.elimina().getObj();
                                    ub += pac.getNombre() + " se encuentra en la lista de espera\n";
                                    b.setA2(b.inserta(pac, b.getA2(), b.getA1(), -1));
                                } while (colaN.getF() != null);
                            }
                            if (colaO.getF() != null)
                            {
                                do
                                {
                                    Paciente pac = colaO.elimina().getObj();
                                    ub += pac.getNombre() + " se encuentra en la lista de espera\n";
                                    b.setA1(b.inserta(pac, b.getA1(), b.getA2(), 1));
                                } while (colaO.getF() != null);
                            }
                            if (ub.equals(""))
                            {
                                System.out.println("No se detectaron movimientos de pacientes");
                            } else
                            {
                                System.out.println("===Resultados===");
                                System.out.println(ub);
                            }
                        }
                    } else
                    {
                        System.out.println("No es hospital");
                    }
                    break;
                case 8:
                    System.out.println("====ALTA DE PACIENTES====");
                    String eP[] = new String[4];
                    System.out.println("Ingresa la dependencia del hospital");
                    eP[0] = Lecturas.cadenas();
                    System.out.println("Ingresa el nombre del hospital");
                    eP[1] = Lecturas.cadenas();
                    System.out.println("Ingresa el nombre de la especialidad");
                    eP[2] = Lecturas.cadenas();
                    System.out.println("Ingresa el nombre del paciente");
                    eP[3] = Lecturas.cadenas();

                    NodoML[] arAl = new NodoML[2];
                    m.elimina(arAl, m.getR(), eP, 0);
                    m.setR(arAl[1]);
                    if (arAl[0] == null)
                    {
                        System.out.println("No se encontro al paciente");
                    } else
                    {
                        if ((eP[2].equalsIgnoreCase("neurocirugia")))
                        {
                            Object[] de = b.elimina(b.getA2(), b.getArr().length-1, -1);
                            b.setA2((int) de[1]);
                            if (de[0] == null)
                            {
                                System.out.println("Paciente " + arAl[0].getEtiqueta() + " dado de alta");
                            } else
                            {
                                Paciente pnv = (Paciente) de[0];
                                m.inserta(new NodoML(pnv, pnv.getNombre()), m.getR(), eP, 0);
                                System.out.println("Paciente " + arAl[0].getEtiqueta() + " dado de alta");
                                System.out.println("Se ingreso al paciente " + pnv.getNombre() + " desde la lista de espera");
                            }
                        } else if (eP[2].equalsIgnoreCase("oncologia"))
                        {
                            Object[] de = b.elimina(b.getA1(), 0, 1);
                            b.setA1((int) de[1]);
                            if (de[0] == null)
                            {
                                System.out.println("Paciente " + arAl[0].getEtiqueta() + " dado de alta");
                            } else
                            {
                                Paciente pnv = (Paciente) de[0];
                                m.inserta(new NodoML(pnv, pnv.getNombre()), m.getR(), eP, 0);
                                System.out.println("Paciente " + arAl[0].getEtiqueta() + " dado de alta");
                                System.out.println("Se ingreso al paciente " + pnv.getNombre() + " desde la lista de espera");
                            }
                        } else
                        {
                            System.out.println("Paciente " + arAl[0].getEtiqueta() + " dado de alta");
                        }
                    }
                    break;
                case 9:
                    //mostrar
                    System.out.println("=== MULTILISTA ===");
                    System.out.println(m.desp(m.getR(), ""));
                    System.out.println("=== LISTA DE REMODELACION ===");
                    System.out.println(Mtd.getInfoLDR(listaR.getR()));
                    break;
                case 10:
                    //salir
                    System.out.println("Saliendo...");
                    ManipulaArchivos.guardar(m, "multilista.dat");
                    ManipulaArchivos.guardar(listaR, "listaRemodelacion.dat");
                    ManipulaArchivos.guardar(b, "bicola.dat");
                    break;
                default:
                    System.out.println("Opc no valida");
                    break;
            }
        } while (op1 != m1.length);
        System.out.println("Sistema cerrado exitosamente . . .");
    }
}
