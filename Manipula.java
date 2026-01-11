/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

/**
 *
 * @author andri
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class Manipula
{

    public static Date sumarDias(Date fechaBase, int diasASumar)
    {

        Calendar calendario = Calendar.getInstance();
        calendario.setTime(fechaBase);
        calendario.add(Calendar.DATE, diasASumar);
        Date nuevaFecha = calendario.getTime();

        return nuevaFecha;
    }

    public static String[] inserta(String arr[], String obj)
    {

        if (arr == null)
        {
            String nvo[] = new String[1];
            nvo[0] = obj;
            return nvo;
        } else
        {
            String nvo[] = new String[arr.length + 1];
            System.arraycopy(arr, 0, nvo, 0, arr.length);
            nvo[arr.length] = obj;
            return nvo;
        }

    }

    public static Pelicula[] insertaPeliculas(Pelicula arr[], Pelicula obj)
    {

        if (arr == null)
        {
            Pelicula nvo[] = new Pelicula[1];
            nvo[0] = obj;
            return nvo;
        } else
        {
            Pelicula nvo[] = new Pelicula[arr.length + 1];
            System.arraycopy(arr, 0, nvo, 0, arr.length);
            nvo[arr.length] = obj;
            return nvo;
        }

    }

    public static String[] despX(NodoMultiLista r, String arr[], int nivel)
    {

        if (r != null)
        {
            if (arr.length - 1 == nivel)
            {
                String datos[] = null;
                NodoMultiLista inicio = r;
                do
                {
                    if (r.getEt() != null)
                    {
                        datos = inserta(datos, r.getEt());
                    }
                    r = r.getSig();
                } while (r != inicio);

                return datos;
            } else
            {

                NodoMultiLista x = MultiListaDoblementeLigadaCircular.busca(r, arr[nivel]);

                if (x != null)
                {
                    return despX(x.getAbj(), arr, nivel + 1);
                } else
                {
                    return null;
                }
            }
        }

        System.out.println("No existe el dato que quieres");
        return null;
    }

    public static long calcularDiferenciaDias(Date fechaEstreno, Date fechaCorte)
    {
        Calendar calInicio = Calendar.getInstance();
        calInicio.setTime(fechaEstreno);
        calInicio.set(Calendar.HOUR_OF_DAY, 0);
        calInicio.set(Calendar.MINUTE, 0);
        calInicio.set(Calendar.SECOND, 0);
        calInicio.set(Calendar.MILLISECOND, 0);

        Calendar calFin = Calendar.getInstance();
        calFin.setTime(fechaCorte);
        calFin.set(Calendar.HOUR_OF_DAY, 0);
        calFin.set(Calendar.MINUTE, 0);
        calFin.set(Calendar.SECOND, 0);
        calFin.set(Calendar.MILLISECOND, 0);

        long milisegundos = calFin.getTimeInMillis() - calInicio.getTimeInMillis();

        if (milisegundos < 0)
        {
            return 0;
        }

        return milisegundos / 86400000L;
    }

    public static Object buscaMultinivel(NodoMultiLista r, String[] ruta, int nivel)
    {
        if (r != null)
        {
            NodoMultiLista nodoEncontrado = MultiListaDoblementeLigadaCircular.busca(r, ruta[nivel]);
            if (nodoEncontrado == null)
            {
                return null;

            } else
            {
                if (nivel == ruta.length - 1)
                {
                    return nodoEncontrado.getObj();

                } else
                {
                    return buscaMultinivel(nodoEncontrado.getAbj(), ruta, nivel + 1);
                }

            }
        } else
        {
            return null;
        }
    }

    public static NodoMultiLista buscaNodo(NodoMultiLista r, String[] ruta, int nivel)
    {
        if (r == null || nivel >= ruta.length)
        {
            return null;
        }

        NodoMultiLista nodoEncontrado = MultiListaDoblementeLigadaCircular.busca(r, ruta[nivel]);

        if (nodoEncontrado == null)
        {
            return null;
        }

        if (nivel == ruta.length - 1)
        {
            return nodoEncontrado;
        } else
        {
            return buscaNodo(nodoEncontrado.getAbj(), ruta, nivel + 1);
        }
    }

    public static NodoMultiLista insertaVinculado(MultiListaDoblementeLigadaCircular ml, TablaHash th, NodoMultiLista r, String[] arr, int nivel, NodoMultiLista n)
    {

        r = ml.inserta(r, arr, nivel, n);
        NodoMultiLista nm = null;

        NodoMultiLista n0 = MultiListaDoblementeLigadaCircular.busca(r, arr[0]);
        if (n0 != null)
        {
            System.out.println("Encontro la ciudad y busca el complejo");
            NodoMultiLista n1 = MultiListaDoblementeLigadaCircular.busca(n0.getAbj(), arr[1]);
            if (n1 != null)
            {
                System.out.println("Encontro el complejo y busca la sala");
                NodoMultiLista n2 = MultiListaDoblementeLigadaCircular.busca(n1.getAbj(), arr[2]);
                if (n2 != null)
                {
                    System.out.println("Encontro la sala y busca la pelicula");
                    NodoMultiLista n3 = MultiListaDoblementeLigadaCircular.busca(n2.getAbj(), n.getEt());
                    if (n3 != null)
                    {
                        nm = n3;
                        System.out.println("Encuentra el nodo");
                    }
                }
            }
        }
        if (nm != null)
        {
            Nodo x = new Nodo(nm.getEt().toUpperCase(), nm);
            NodoArbol na = new NodoArbol(null, nm.getEt().toUpperCase());

            th.setArr(th.inserta(th.getArr(), na, x, nm));

        }

        return r;
    }

    public static NodoMultiLista eliminaVinculado(MultiListaDoblementeLigadaCircular ml, TablaHash th, NodoMultiLista r, String[] arr, int nivel, String et)
    {

        NodoMultiLista arrNM[] = new NodoMultiLista[2];

        arrNM = ml.elimina(r, arr, nivel, et);

        if (arrNM[0] != null)
        {
            System.out.println(arrNM[0].getEt() + "akljdfasskaksdlfjlkasjdflk");

            ArbolBinario ab = TablaHash.busca(th, arrNM[0].getEt().toUpperCase());
            if (ab != null)
            {
                System.out.println("Encuentra el arbol");
                NodoArbol nodoP = ab.busca(ab.r, arrNM[0].getEt().toUpperCase());

                if (nodoP != null)
                {
                    System.out.println("Encuentra el nodo");
                    ColaCircularDinamica ccd = nodoP.getCcd();
                    if (ccd.a != null)
                    {
                        System.out.println("Encuentra algo en la cola");

                        Nodo inicio = ccd.a.sig;
                        Nodo ultimo = ccd.a;
                        int i = 0;
                        if (ultimo.sig == ultimo && ultimo.getPelicula() == arrNM[0])
                        {
                            ccd.elimina();
                        } else
                        {

                            do
                            {
                                Nodo c = ccd.elimina();

                                if (c.getPelicula() == arrNM[0])
                                {
                                    System.out.println("Elimino la pelicula del arbol");

                                    break;

                                } else
                                {
                                    ccd.inserta(c);
                                }

                            } while (inicio != ccd.a.sig && ccd.a != ultimo);
                        }
                        if (ccd.a.getSig() != inicio)
                        {
                            while (ccd.a.getSig() != inicio && ccd.a != ultimo)
                            {

                                ccd.inserta(ccd.elimina());
                            }
                        }

                        if (ccd.a == null)
                        {
                            NodoArbol arrNA[] = new NodoArbol[2];
                            arrNA = ab.elimina(ab.getR(), arrNM[0].getEt().toUpperCase(), arrNA);
                            ab.r = arrNA[0];
                        }
                    }
                }
            }
        }
        return arrNM[1];

    }

    public static NodoMultiLista eliminaVinculadoPorDias(MultiListaDoblementeLigadaCircular ml, TablaHash th, NodoMultiLista r, String[] arr, int nivel, String et)
    {
        NodoMultiLista arrNM[] = new NodoMultiLista[2];
        arrNM = ml.elimina(r, arr, nivel, et);

        r = arrNM[1];

        NodoMultiLista nodoBorrado = arrNM[0];

        if (nodoBorrado != null)
        {
            ArbolBinario ab = TablaHash.busca(th, nodoBorrado.getEt().toUpperCase());
            if (ab != null)
            {
                NodoArbol nodoP = ab.busca(ab.r, nodoBorrado.getEt().toUpperCase());

                if (nodoP != null)
                {
                    ColaCircularDinamica ccd = nodoP.getCcd();
                    if (ccd.a != null)
                    {
                        Nodo inicio = ccd.a;
                        do
                        {
                            Nodo c = ccd.elimina();
                            if (c.getPelicula() == nodoBorrado)
                            {
                                break;
                            } else
                            {
                                ccd.inserta(c);
                            }
                        } while (inicio != ccd.a && ccd.a != null);

                        if (ccd.a == null)
                        {
                            NodoArbol arrNA[] = new NodoArbol[2];
                            arrNA = ab.elimina(ab.getR(), nodoBorrado.getEt().toUpperCase(), arrNA);
                            ab.r = arrNA[0];
                        }
                    }
                }
            }
        }
        return r;
    }

    public static ArrayList<ArrayList<NodoMultiLista>> buscaPeliculas(String nombre, TablaHash th)
    {

        ArrayList<ArrayList<NodoMultiLista>> mat = null;
        nombre = nombre.toUpperCase();
        ArbolBinario ab = TablaHash.busca(th, nombre);
        NodoArbol na = ab.busca(ab.r, nombre);
        if (na != null)
        {
            if (na.ccd != null)
            {
                Nodo inicio = na.ccd.a.sig;
                Nodo actual = inicio;
                int i = 0;

                mat = new ArrayList<>();
                do
                {

                    mat.add(new ArrayList<>());
                    NodoMultiLista peli = actual.getPelicula();
                    NodoMultiLista sala = peli.getArb();
                    NodoMultiLista complejo = sala.getArb();
                    NodoMultiLista ciudad = complejo.getArb();

                    mat.get(i).add(peli);
                    mat.get(i).add(sala);
                    mat.get(i).add(complejo);
                    mat.get(i).add(ciudad);

                    actual = actual.sig;
                    i++;

                } while (actual != inicio);
            } else
            {

                NodoArbol arr[] = new NodoArbol[2];
                arr = ab.elimina(ab.r, na.getEt(), arr);
                ab.setR(arr[0]);

            }

        }

        return mat;

    }

    public static NodoMultiLista eliminaVinculadoComplejo(MultiListaDoblementeLigadaCircular ml, TablaHash th, NodoMultiLista r, String[] arr, int nivel, String et)
    {

        NodoMultiLista arrNM[] = new NodoMultiLista[2];
        arrNM = ml.elimina(r, arr, nivel, et);

        for (int i = 0; i < th.getArr().length; i++)
        {
            if (th.getArr()[i].getR() != null)
            {
                System.out.println("Encuentra un arbol " + i);
                String s = th.getArr()[i].recComplejo(th.getArr()[i].r, et);
                if (!s.equals(""))
                {
                    NodoArbol na[] = new NodoArbol[2];
                    th.getArr()[i].elimina(th.getArr()[i].getR(), s, na);
                    th.getArr()[i].setR(na[0]);
                }

            }
        }

        return arrNM[1];
    }

    public static NodoMultiLista eliminaVinculadoSala(MultiListaDoblementeLigadaCircular ml, TablaHash th, NodoMultiLista r, String[] arr, int nivel, String sala, String complejo)
    {

        NodoMultiLista arrNM[] = new NodoMultiLista[2];
        arrNM = ml.elimina(r, arr, nivel, sala);

        for (int i = 0; i < th.getArr().length; i++)
        {
            if (th.getArr()[i].getR() != null)
            {
                System.out.println("Encuentra un arbol " + i);
                String s = th.getArr()[i].recSala(th.getArr()[i].r, sala, complejo);
                if (!s.equals(""))
                {
                    NodoArbol na[] = new NodoArbol[2];
                    na = th.getArr()[i].elimina(th.getArr()[i].getR(), s, na);
                    th.getArr()[i].setR(na[0]);
                }

            }
        }

        return arrNM[1];
    }

    public static boolean verificaDup(String[] lista, String nombre)
    {
        if (lista != null)
        {
            for (int i = 0; i < lista.length; i++)
            {
                if (nombre.toUpperCase().equalsIgnoreCase(lista[i].toUpperCase()))
                {
                    System.out.println("Elemento repetido");
                    return false;
                }
            }
        }
        return true;
    }

}
