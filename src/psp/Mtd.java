/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package psp;

import edd.Bicola;
import edd.ColasD;
import edd.ListaDL;
import edd.ListaDLCML;
import edd.Multilista;
import edd.Nodo;
import edd.NodoD;
import edd.NodoML;
import poo.Lecturas;
import psp.Datos;
import psp.Especialidad;
import psp.Hospital;

/**
 *
 * @author WorkStation
 */
public class Mtd
{

    /**
     * Metodo que genera la informacion de un menu a imprimir
     *
     * @param tit titulo del menu
     * @param msj mensaje opcional
     * @param dat cadena de opciones
     * @return menu
     */
    public static String genMnu(String tit, String msj, String[] dat)
    {
        String s = "";
        s += "=====" + tit + "=====\n" + msj + "\n";
        for (int i = 0; i < dat.length; i++)
        {
            s += (i + 1) + ".- " + dat[i] + "\n";
        }
        return s;
    }

    /**
     * Metodo para imprimir la informacion de una lista
     *
     * @param r Raiz de la lista, debe ser NODO DOBLEMENTE LIGADO
     * @return
     */
    public static String getInfoLDR(NodoD<Hospital[]> r)
    {
        String s = "";
        if (r != null)
        {
            s += r.getEtiqueta();
            if (r.getSig() != null)
            {
                return s + "\n" + getInfoLDR(r.getSig());
            }
        }
        return s;
    }

    /**
     * Metodo que regresa si existe el hospital en la lista de remodelaciones
     *
     * @param r raiz de la lista
     * @param et etiqueta a buscar
     * @return verdadero si se encuentra, falso si no se encuentra
     */
    public static boolean existeHR(NodoD<Hospital[]> r, String et)
    {
        if (r != null)
        {
            if (r.getEtiqueta().equals(et))
            {
                System.out.println("El hospital existe");
                return true;
            } else if (r.getSig() != null)
            {
                if (r.getSig().getEtiqueta().compareTo(et) > 0)
                {
                    return false;
                } else
                {
                    return existeHR(r.getSig(), et);
                }
            }
        }
        return false;
    }

    /**
     * Metodo que pasa los pacientes de un hospital al siguiente
     *
     * @param src nodo con el hospital a remodelar
     * @param dst nodo con el hospital de apoyo
     */
    public static void pasarEspecialidades(NodoML src, NodoML dst)
    {
        if (src.getAbj() != null)
        {
            NodoML r = src.getAbj();
            NodoML aux = src.getAbj();
            dst.setAbj(src.getAbj());
            src.setAbj(null);
            while (aux != null)
            {
                aux.setArr(dst);
                aux = aux.getSig();
            }
        }
    }

    /**
     * Revisa si existe esta et en la lista de remodelaciones
     *
     * @param l lista de remodelaciones
     * @param et eriqueta del hospital
     * @return true si existe en la lista, false si no
     */
    public static boolean existeEnRemodelacion(ListaDL<Hospital[]> l, String et)
    {
        if (l != null)
        {
            NodoD<Hospital[]> n = l.elimina(et);
            if (n == null)
            {
                return false;
            } else
            {
                l.inserta(n);
                return true;
            }
        }
        return false;
    }

    /**
     * obtiene y regresa la etiqueta sobre la que se debe de operar si existe en
     * remodelacion
     *
     * @param l lista de remodelacion
     * @param et etiqueta del hospital remodelando
     * @return etiqueta para nuevas referencias
     */
    public static String obtenerNmbReferencia(ListaDL<Hospital[]> l, String et)
    {
        if (l != null)
        {
            NodoD<Hospital[]> n = l.elimina(et);
            if (n == null)
            {
                System.out.println("Error inesperado . . .");
                return "";
            } else
            {
                String nmb = n.getObj()[1].getNombre();
                l.inserta(n);
                return nmb;
            }
        }
        return "";
    }

    public static void moverPacientes(NodoML<Datos> aux, NodoML<Datos> a1, NodoML<Datos> a2, ColasD<NodoML> cO, ColasD<NodoML> cN)
    {
        if (aux == null)
        {
            System.out.println("Este hospital está vacío . . .");
        } else
        {
            if (cO != null || cN != null)
            {
                if (a1 != null)
                {
                    if (a1.getObj() instanceof Hospital h)
                    {
                        if (h.getNivel() == 3)
                        {
                            Multilista m = new Multilista();
                            m.setR(a1);
                            if (cO != null)
                            {
                                NodoML obj[] = new NodoML[2];
                                String s[] =
                                {
                                    a1.getEtiqueta(), "Oncologia"
                                };
                                m.elimina(obj, a1, s, 0);
                                m.setR(obj[1]);
                                if (obj[0] != null)
                                {
                                    if (obj[0].getObj() instanceof Especialidad e)
                                    {
                                        ListaDLCML l = new ListaDLCML();
                                        if (obj[0].getAbj() != null)
                                        {
                                            l.setR(obj[0].getAbj());
                                        } else
                                        {
                                            NodoML n = cO.elimina().getObj();
                                            l.setR(new NodoML(n, n.getEtiqueta()));
                                        }
                                        while (camasDisp(e) > 0 && cO.getA() != null)
                                        {
                                            l.inserta(cO.elimina().getObj());
                                        }
                                        m.inserta(l.getR(), m.getR(), s, 0);
                                    }
                                }
                            }
                            if (cN != null)
                            {
                                NodoML obj[] = new NodoML[2];
                                String s[] =
                                {
                                    a1.getEtiqueta(), "Neurocirugia"
                                };
                                m.elimina(obj, a1, s, 0);
                                m.setR(obj[1]);
                                if (obj[0] != null)
                                {
                                    if (obj[0].getObj() instanceof Especialidad e)
                                    {
                                        ListaDLCML l = new ListaDLCML();
                                        if (obj[0].getAbj() != null)
                                        {
                                            l.setR(obj[0].getAbj());
                                        } else
                                        {
                                            NodoML n = cN.elimina().getObj();
                                            l.setR(new NodoML(n, n.getEtiqueta()));
                                        }
                                        while (camasDisp(e) > 0 && cN.getA() != null)
                                        {
                                            l.inserta(cN.elimina().getObj());
                                        }
                                        m.inserta(l.getR(), m.getR(), s, 0);
                                    }
                                }
                            }
                        } else
                        {
                            System.out.println(a1.getEtiqueta() + " es de nivel >3");
                        }
                    } else
                    {
                        System.out.println("a1 instanciado como " + a1.getClass());
                    }
                } else
                {
                    System.out.println("a1 null");
                }
                if (a2 != null)
                {
                    if (a2.getObj() instanceof Hospital h)
                    {
                        if (h.getNivel() == 3)
                        {
                            Multilista m = new Multilista();
                            m.setR(a2);
                            if (cO != null)
                            {
                                NodoML obj[] = new NodoML[2];
                                String s[] =
                                {
                                    a2.getEtiqueta(), "Oncologia"
                                };
                                m.elimina(obj, a2, s, 0);
                                m.setR(obj[1]);
                                if (obj[0] != null)
                                {
                                    if (obj[0].getObj() instanceof Especialidad e)
                                    {
                                        ListaDLCML l = new ListaDLCML();
                                        if (obj[0].getAbj() != null)
                                        {
                                            l.setR(obj[0].getAbj());
                                        } else
                                        {
                                            NodoML n = cO.elimina().getObj();
                                            l.setR(new NodoML(n, n.getEtiqueta()));
                                        }
                                        while (camasDisp(e) > 0 && cO.getA() != null)
                                        {
                                            l.inserta(cO.elimina().getObj());
                                        }
                                        m.inserta(l.getR(), m.getR(), s, 0);
                                    }
                                }
                            }
                            if (cN != null)
                            {
                                NodoML obj[] = new NodoML[2];
                                String s[] =
                                {
                                    a2.getEtiqueta(), "Neurocirugia"
                                };
                                m.elimina(obj, a2, s, 0);
                                m.setR(obj[1]);
                                if (obj[0] != null)
                                {
                                    if (obj[0].getObj() instanceof Especialidad e)
                                    {
                                        ListaDLCML l = new ListaDLCML();
                                        if (obj[0].getAbj() != null)
                                        {
                                            l.setR(obj[0].getAbj());
                                        } else
                                        {
                                            NodoML n = cN.elimina().getObj();
                                            l.setR(new NodoML(n, n.getEtiqueta()));
                                        }
                                        while (camasDisp(e) > 0 && cN.getA() != null)
                                        {
                                            l.inserta(cN.elimina().getObj());
                                        }
                                        m.inserta(l.getR(), m.getR(), s, 0);
                                    }
                                }
                            }
                        }
                    }
                } else
                {
                    System.out.println("a2 null");
                }
//                if (cN != null || cO != null)
//                {
//                    if (a1 != null)
//                    {
//                        if (a1.getAnt() != null)
//                        {
//                            a1 = a1.getSig();
//                        }
//                    }
//                    if (a2 != null)
//                    {
//                        if (a2.getSig() != null)
//                        {
//                            a2 = a2.getSig();
//                        }
//                    }
//                    moverPacientes(aux, a1, a2, cO, cN);
//                }
            }
        }
    }

    /**
     * Metodo que Recorre la multilista para encontrar a qué dependencia
     * pertenece un hospital.
     *
     * @param r raiz de la multilista
     * @param nombreHospital el nombre del hospital que se busca
     * @return el nombre de la Dependencia a la que pertenece o null si no se
     * encuentra
     */
    public static String encontrarDependenciaDeHospital(NodoML r, String nombreHospital)
    {
        while (r != null)
        {
            NodoML hospitalActual = r.getAbj();
            while (hospitalActual != null)
            {
                if (hospitalActual.getEtiqueta().equalsIgnoreCase(nombreHospital))
                {
                    return r.getEtiqueta();
                }
                hospitalActual = hospitalActual.getSig();
            }
            r = r.getSig();
        }
        return null;
    }

    /**
     * Metodo que genera una cola de pacientes al ir eliminando uno por uno
     *
     * @param r nodo de la especialidad
     * @return cola con los pacientes
     */
    public static ColasD<Paciente> genCola(NodoML r)
    {
        if (r == null)
        {
            System.out.println("No se especialidad nula");
            return null;
        } else
        {
            if (r.getAbj() == null)
            {
                System.out.println("No se encontraron pacientes");
                return null;
            } else
            {
                NodoML aux = r.getAbj();
                ColasD c = new ColasD();
                do
                {
                    if (aux.getObj() instanceof Paciente p)
                    {
                        System.out.println("Eliminando a "+p.getNombre());
                        c.insertar(new Nodo(p, p.getNombre()));
                        aux = aux.getSig();
                    } else
                    {
                        System.out.println("obj no es paciente");
                    }
                } while (aux != r.getAbj() && aux != null);
                r.setAbj(null);
                return c;
            }
        }
    }

    /**
     * Metodo que calcula las camas disponibles en una especialidad
     *
     * @param e Especialidad
     * @return int
     */
    public static int camasDisp(Especialidad e)
    {
        return e.getnCamas() - e.getnPacientes();
    }

    public static String validarNmbEsp()
    {
        String s = Lecturas.cadenas();
        while ((s.equalsIgnoreCase("Neurocirugia")) || (s.equalsIgnoreCase("Oncologia")))
        {
            System.out.println("Nombre no valido, intenta uno nuevo");
            s = Lecturas.cadenas();
        }
        return s;
    }

    public static boolean validarNmbEspInterfaz(String s)
    {
        if ((s.equalsIgnoreCase("neurocirugia")) || (s.equalsIgnoreCase("oncologia")))
        {
            System.out.println("Nombre no valido, intenta uno nuevo");
            return false;
        } else
        {
            return true;
        }
    }

    // CLASES DE PRUEBA 
    //
    //
    /**
     * Busca y retorna el nodo correspondiente a un hospital dentro de una
     * dependencia específica. Este método recorre la multilista a partir del
     * nodo raíz, localizando primero la dependencia y luego buscando el
     * hospital entre sus hospitales hijos (nivel inferior).
     *
     * @param raizMultilista Nodo raíz de la multilista (nivel de dependencias)
     * @param dependencia Nombre o etiqueta de la dependencia (ej. "D1")
     * @param hospital Nombre o etiqueta del hospital que se desea localizar
     * (ej. "H1")
     * @return NodoML correspondiente al hospital si se encuentra, o null si no
     * existe
     */
    public static NodoML<Datos> localizaHospital(NodoML<Datos> raizMultilista, String dependencia, String hospital)
    {
        NodoML<Datos> dep = raizMultilista;
        while (dep != null)
        {
            if (dep.getEtiqueta().equals(dependencia))
            {
                NodoML<Datos> hosp = dep.getAbj();
                while (hosp != null)
                {
                    if (hosp.getEtiqueta().equals(hospital))
                    {
                        return hosp;
                    }
                    hosp = hosp.getSig();
                }
            }
            dep = dep.getSig();
        }
        return null;
    }

    /**
     * Busca y retorna el nodo de una especialidad dentro de un hospital
     * específico. Este método recorre los nodos hijos del hospital (nivel
     * inferior) buscando una coincidencia por nombre.
     *
     * @param hospital NodoML del hospital al cual pertenece la especialidad
     * @param especialidad Nombre de la especialidad a buscar (ej. "Oncologia" o
     * "Neurologia")
     * @return NodoML correspondiente a la especialidad si se encuentra, o null
     * en caso contrario
     */
    public static NodoML<Datos> localizaEspecialidad(NodoML<Datos> hospital, String especialidad)
    {
        NodoML<Datos> esp = hospital.getAbj();
        while (esp != null)
        {
            if (esp.getEtiqueta().equalsIgnoreCase(especialidad))
            {
                return esp;
            }
            esp = esp.getSig();
        }
        return null;
    }

    /**
     * Verifica si una especialidad aún cuenta con camas disponibles. Compara la
     * cantidad actual de pacientes con el número de camas totales.
     *
     * @param e Objeto de tipo Especialidad a evaluar
     * @return true si la especialidad tiene al menos una cama libre, false en
     * caso contrario
     */
    public static boolean tieneLugar(Especialidad e)
    {
        return e.getnPacientes() < e.getnCamas();
    }

    /**
     * Inserta un paciente al final de la lista doblemente ligada simple de una
     * especialidad. El paciente se conecta con el último de la lista y se
     * actualiza el contador de pacientes.
     *
     * @param esp NodoML de la especialidad destino
     * @param paciente NodoML del paciente a insertar
     */
    public static void insertarPacienteEn(NodoML<Datos> esp, NodoML<Datos> paciente)
    {
        if (esp.getObj() instanceof Especialidad e)
        {
            paciente.setSig(null);
            paciente.setAnt(null);
            paciente.setArr(esp);

            // Si no hay pacientes aún
            if (esp.getAbj() == null)
            {
                esp.setAbj(paciente);
            } else
            {
                NodoML<Datos> aux = esp.getAbj();
                while (aux.getSig() != null)
                {
                    aux = aux.getSig();
                }
                aux.setSig(paciente);
                paciente.setAnt(aux);
            }

            // Actualiza el contador de pacientes
            e.setnPacientes(e.getnPacientes() + 1);
        }
    }

    /**
     * Extrae y retorna el primer paciente de la lista de una especialidad
     * (nivel inferior). Elimina el nodo del paciente y actualiza los
     * apuntadores y el contador de pacientes.
     *
     * @param esp NodoML de la especialidad origen
     * @return NodoML correspondiente al paciente extraído, o null si no había
     * pacientes
     */
    public static NodoML<Datos> extraerPrimerPaciente(NodoML<Datos> esp)
    {
        if (esp == null || esp.getAbj() == null)
        {
            return null;
        }

        NodoML<Datos> primero = esp.getAbj(); // primer paciente

        // Si solo hay uno
        if (primero.getSig() == null)
        {
            esp.setAbj(null);
        } else
        {
            esp.setAbj(primero.getSig());
            esp.getAbj().setAnt(null);
        }

        primero.setSig(null);
        primero.setAnt(null);
        primero.setArr(null);

        if (esp.getObj() instanceof Especialidad e)
        {
            e.setnPacientes(e.getnPacientes() - 1);
        }

        return primero;
    }

    /**
     * Recorre hospitales vecinos (a izquierda o derecha) dentro de la misma
     * dependencia buscando alguno que sea de nivel 3 y cuente con la
     * especialidad indicada con camas disponibles.
     *
     * @param hospitalOrigen NodoML del hospital que se está bajando de nivel
     * @param nombreEspecialidad Especialidad que se desea reubicar (ej.
     * "Oncologia")
     * @param haciaIzquierda true si se recorre hacia la izquierda, false si es
     * hacia la derecha
     * @return NodoML de la especialidad receptora encontrada, o null si no se
     * encontró ninguna válida
     */
    public static NodoML<Datos> buscarHospitalVecino(
            NodoML<Datos> hospitalOrigen,
            String nombreEspecialidad,
            boolean haciaIzquierda
    )
    {
        NodoML<Datos> actual = haciaIzquierda ? hospitalOrigen.getAnt() : hospitalOrigen.getSig();
        String dependencia = (hospitalOrigen.getArr() != null) ? hospitalOrigen.getArr().getEtiqueta() : null;

        while (actual != null)
        {
            if (actual.getObj() instanceof Hospital h
                    && h.getNivel() == 3
                    && actual.getArr() != null
                    && actual.getArr().getEtiqueta().equals(dependencia))
            {
                // Buscar especialidad dentro del hospital vecino
                NodoML<Datos> espVecina = localizaEspecialidad(actual, nombreEspecialidad);
                if (espVecina != null
                        && espVecina.getObj() instanceof Especialidad e
                        && tieneLugar(e))
                {
                    return espVecina;
                }
            }

            // Mover al siguiente hospital vecino
            actual = haciaIzquierda ? actual.getAnt() : actual.getSig();
        }

        return null; // No se encontró ningún hospital receptor válido
    }

    /**
     * Vacía todos los pacientes de una especialidad (Oncología o Neurología)
     * desde un hospital de nivel 3. Intenta moverlos a hospitales vecinos
     * dentro de la misma dependencia que tengan camas. Si no hay espacio, se
     * mandan a la bicola correspondiente. Finalmente, elimina la especialidad.
     *
     * @param hospitalOrigen Nodo del hospital origen
     * @param nombreEspecialidad Nombre de la especialidad a vaciar
     * @param bicola Bicola estática donde se colocan pacientes sin espacio
     * @param esNeuro true si la especialidad es Neurología (para bicola)
     */
    public static void vaciarEspecialidadCompleta(
            NodoML<Datos> hospitalOrigen,
            String nombreEspecialidad,
            Bicola<Paciente> bicola,
            boolean esNeuro
    )
    {
        NodoML<Datos> nodoEspecialidad = localizaEspecialidad(hospitalOrigen, nombreEspecialidad);
        if (nodoEspecialidad == null)
        {
            return;
        }

        while (true)
        {
            NodoML<Datos> pacienteActual = extraerPrimerPaciente(nodoEspecialidad);

            if (pacienteActual == null)
            {
                break;
            }

            pacienteActual.setArr(null);
            boolean insertado = false;

            // Buscar hospital a la derecha
            NodoML<Datos> actualDer = hospitalOrigen.getSig();
            while (actualDer != null && !insertado)
            {
                if (puedeRecibir(actualDer, nombreEspecialidad, hospitalOrigen.getArr()))
                {
                    insertarEnVecino(actualDer, pacienteActual, nombreEspecialidad);
                    insertado = true;
                }
                actualDer = actualDer.getSig();
            }

            // Buscar hospital a la izquierda
            NodoML<Datos> actualIzq = hospitalOrigen.getAnt();
            while (actualIzq != null && !insertado)
            {
                if (puedeRecibir(actualIzq, nombreEspecialidad, hospitalOrigen.getArr()))
                {
                    insertarEnVecino(actualIzq, pacienteActual, nombreEspecialidad);
                    insertado = true;
                }
                actualIzq = actualIzq.getAnt();
            }

            // Si no se pudo insertar, mandamos a bicola
            if (!insertado && pacienteActual.getObj() instanceof Paciente p)
            {
                if (esNeuro)
                {
                    bicola.setA2(bicola.inserta(p, bicola.getA2(), 0, -1));
                } else
                {
                    bicola.setA1(bicola.inserta(p, bicola.getA1(), bicola.getArr().length - 1, 1));
                }
            }
        }

        // Eliminar la especialidad
        String[] ruta = new String[]
        {
            hospitalOrigen.getArr() != null ? hospitalOrigen.getArr().getEtiqueta() : "??",
            hospitalOrigen.getEtiqueta(),
            nombreEspecialidad
        };

        NodoML[] obj = new NodoML[2];
        Multilista<Datos> auxM = new Multilista<>();
        auxM.setR(hospitalOrigen);
        auxM.elimina(obj, auxM.getR(), ruta, 0);

        if (hospitalOrigen.getAbj() == nodoEspecialidad && obj[1] != hospitalOrigen)
        {
            hospitalOrigen.setAbj(obj[1]);
        } else
        {
            NodoML<Datos> prev = hospitalOrigen.getAbj();
            while (prev != null && prev.getSig() != null)
            {
                if (prev.getSig() == nodoEspecialidad)
                {
                    prev.setSig(obj[1]);
                    break;
                }
                prev = prev.getSig();
            }
        }
    }

    /**
     * Verifica si un hospital vecino puede recibir un paciente de una
     * especialidad específica. Para ello, debe: - Ser un hospital de nivel 3 -
     * Estar dentro de la misma dependencia - Tener la especialidad requerida
     * con camas disponibles
     *
     * @param hospitalDestino NodoML del hospital vecino
     * @param nombreEsp Nombre de la especialidad a evaluar
     * @param dependencia NodoML de la dependencia original del hospital origen
     * @return true si el hospital cumple con las condiciones, false si no
     */
    public static boolean puedeRecibir(NodoML<Datos> hospitalDestino, String nombreEsp, NodoML<Datos> dependencia)
    {
        if (!(hospitalDestino.getObj() instanceof Hospital h))
        {
            System.out.println("❌ " + hospitalDestino.getEtiqueta() + " no es instancia de Hospital");
            return false;
        }

        if (h.getNivel() != 3)
        {
            System.out.println("❌ " + hospitalDestino.getEtiqueta() + " no es nivel 3");
            return false;
        }

        if (hospitalDestino.getArr() == null)
        {
            //   System.out.println("❌ " + hospitalDestino.getEtiqueta() + " tiene apuntador arr == null");
            return false;
        }

        if (dependencia == null)
        {
            //System.out.println("❌ Dependencia original es null");
            return false;
        }

        // System.out.println("🔍 Verificando si " + hospitalDestino.getEtiqueta() + " pertenece a dependencia " + hospitalDestino.getArr().getEtiqueta() + " (esperado: " + dependencia.getEtiqueta() + ")");
        if (!hospitalDestino.getArr().getEtiqueta().equalsIgnoreCase(dependencia.getEtiqueta()))
        {
            // System.out.println("❌ Dependencia no coincide");
            return false;
        }

        NodoML<Datos> esp = localizaEspecialidad(hospitalDestino, nombreEsp);
        if (esp == null)
        {
            System.out.println("❌ No se encontró especialidad '" + nombreEsp + "' en " + hospitalDestino.getEtiqueta());
            return false;
        }

        if (!(esp.getObj() instanceof Especialidad e))
        {
            //System.out.println("❌ Objeto de especialidad no es instancia de Especialidad");
            return false;
        }

        if (e.getnPacientes() >= e.getnCamas())
        {
            System.out.println("❌ No hay camas disponibles en " + nombreEsp + " de " + hospitalDestino.getEtiqueta());
            return false;
        }

        // System.out.println("✅ " + hospitalDestino.getEtiqueta() + " puede recibir en especialidad " + nombreEsp);
        return true;
    }

//    public static boolean puedeRecibir(NodoML<Datos> hospitalDestino, String nombreEsp, NodoML<Datos> dependencia)
//    {
//        if (!(hospitalDestino.getObj() instanceof Hospital h))
//        {
//            return false;
//        }
//
//        if (h.getNivel() != 3)
//        {
//            return false;
//        }
//
//        if (hospitalDestino.getArr() == null || dependencia == null)
//        {
//            return false;
//        }
//
//        if (!hospitalDestino.getArr().getEtiqueta().equalsIgnoreCase(dependencia.getEtiqueta()))
//        {
//            return false;
//        }
//
//        NodoML<Datos> esp = localizaEspecialidad(hospitalDestino, nombreEsp);
//        if (esp == null || !(esp.getObj() instanceof Especialidad e))
//        {
//            return false;
//        }
//
//        return e.getnPacientes() < e.getnCamas();
//    }
    /**
     * Inserta un paciente en la especialidad especificada de un hospital
     * vecino. Asume que el hospital y la especialidad ya fueron validados
     * previamente.
     *
     * @param hospital NodoML del hospital receptor
     * @param paciente NodoML del paciente a insertar
     * @param especialidad Nombre de la especialidad en la que se insertará
     */
    public static void insertarEnVecino(NodoML<Datos> hospital, NodoML<Datos> paciente, String especialidad)
    {
        NodoML<Datos> esp = localizaEspecialidad(hospital, especialidad);
        if (esp != null)
        {
            insertarPacienteEn(esp, paciente);
            System.out.println("Paciente '" + paciente.getEtiqueta() + "' movido a hospital '"
                    + hospital.getEtiqueta() + "' en especialidad '" + especialidad + "'");
        }
    }

    /**
     * Imprime en consola todos los pacientes registrados dentro de una
     * especialidad. Muestra nombre y clave del paciente, uno por línea.
     *
     * @param esp NodoML correspondiente a la especialidad
     */
    public static void mostrarPacientes(NodoML<Datos> esp)
    {
        if (esp == null || esp.getAbj() == null)
        {
            System.out.println("No hay pacientes en esta especialidad.");
            return;
        }

        NodoML<Datos> aux = esp.getAbj();
        System.out.println("Pacientes en especialidad '" + esp.getEtiqueta() + "':");

        while (aux != null)
        {
            if (aux.getObj() instanceof Paciente p)
            {
                System.out.println("- " + p.getNombre() + " (" + p.getCveP() + ")");
            } else
            {
                System.out.println("- Nodo sin instancia válida de Paciente: " + aux.getEtiqueta());
            }
            aux = aux.getSig();
        }
    }

    /**
     * Inserta un paciente en la bicola estática según su especialidad. Se
     * utiliza cuando no hay espacio en ningún hospital vecino de nivel 3.
     *
     * @param b Bicola estática compartida
     * @param p Paciente a insertar
     * @param especialidad Nombre de la especialidad ("Oncologia" o
     * "Neurologia")
     */
    public static void agregarPacienteNoAsignado(Bicola<Paciente> b, Paciente p, String especialidad)
    {
        if (especialidad.equalsIgnoreCase("Oncologia"))
        {
            System.out.println("Enviando paciente " + p.getNombre() + " a bicola izquierda (Oncología)");
            b.setA1(b.inserta(p, b.getA1(), b.getArr().length - 1, 1)); // izquierda
        } else if (especialidad.equalsIgnoreCase("Neurocirugia"))
        {
            System.out.println("Enviando paciente " + p.getNombre() + " a bicola derecha (Neurocirugia)");
            b.setA2(b.inserta(p, b.getA2(), 0, -1)); // derecha
        } else
        {
            System.out.println("Especialidad desconocida para la bicola: " + especialidad);
        }
    }

    //
    //
    //FIN CLASES DE PRUEBA
}
