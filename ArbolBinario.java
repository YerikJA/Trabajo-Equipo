/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author andri
 *
 */
public class ArbolBinario implements Serializable
{

    private static final long serialVersionUID = 1L;
    public NodoArbol r;

    public NodoArbol inserta(NodoArbol r, NodoArbol n, Nodo x, NodoMultiLista nm, boolean b)
    {
        if (r == null)
        {
            System.out.println("Se inserta en el arbol");
            n.setCcd(new ColaCircularDinamica());
            n.getCcd().inserta(x);
            return n;
        } else
        {

            if (b == false)
            {
                NodoArbol a = busca(r, n.getEt().toUpperCase());
                if (a != null)
                {
                    a.getCcd().inserta(x);
                    return r;
                }
            }
            if (n.getEt().compareTo(r.getEt()) < 0)
            {
                r.setIzquierda(inserta(r.getIzquierda(), n, x, nm, true));
            }
            if (n.getEt().compareTo(r.getEt()) > 0)
            {
                r.setDerecha(inserta(r.getDerecha(), n, x, nm, true));
            }

        }
        return r;

    }

    public void recOrd(NodoArbol r)
    {

        if (r != null)
        {
            recOrd(r.getIzquierda());
            System.out.print(r.getEt());
            recOrd(r.getDerecha());
        } else
        {
            System.out.println("No se inserta nada");
        }
    }

    public String recComplejo(NodoArbol r, String complejo)
    {

        String nodoArbolVacio = "";
        
        if (r != null)
        {

            recComplejo(r.getIzquierda(), complejo);
            if (r.getCcd() != null)
            {
                ColaCircularDinamica cola = r.getCcd();
                Nodo inicio = cola.a.sig;
                Nodo ultimo = cola.a;

                if (cola.a.getPelicula().getArb().getArb().getEt().equals(complejo) && cola.a.getSig().getPelicula().getArb().getArb().getEt().equals(complejo))
                {
                    System.out.println("Entra en el primer caso");

                    if (cola.a.sig == ultimo)
                    {
                        System.out.println("Solo hay un dato y pone la cola en null");

                        cola = null;
                        nodoArbolVacio = r.getEt();
                    } else
                    {

                        do
                        {
                            Nodo c = cola.elimina();
                            if (cola.a == null)
                            {
                                break;
                            }
                        } while (cola.a.sig.getPelicula().getArb().getArb().getEt().equals(complejo));

                        if (cola.a != null)
                        {
                            Nodo inicio2 = cola.a.sig;

                            do
                            {
                                Nodo c = cola.elimina();
                                if (!c.getPelicula().getArb().getArb().getEt().equals(complejo))
                                {
                                    cola.inserta(c);
                                }
                            } while (cola.a.sig != inicio2);
                        }

                    }

                } else
                {
                    System.out.println("debe recorrer toda la cola");
                    do
                    {
                        Nodo c = cola.elimina();
                        if (!c.getPelicula().getArb().getArb().getEt().equals(complejo))
                        {
                            cola.inserta(c);
                        }

                    } while (cola.a.sig != inicio && cola.a != ultimo);
                }
                r.setCcd(cola);
                if (r.getCcd() == null)
                {
                    nodoArbolVacio = r.getEt();
                }

            }
            recComplejo(r.getDerecha(), complejo);
        }
        return nodoArbolVacio;

    }

    public String recSala(NodoArbol r, String sala, String complejo)
    {

        String nodoArbolVacio = "";
        if (r != null)
        {

            recSala(r.getIzquierda(), sala, complejo);
            if (r.getCcd() != null)
            {
                ColaCircularDinamica cola = r.getCcd();
                Nodo inicio = cola.a.sig;
                Nodo ultimo = cola.a;

                String nomSalaA = cola.a.getPelicula().getArb().getEt();
                String nomComplejoA = cola.a.getPelicula().getArb().getArb().getEt();
                String nomSalaASig = cola.a.sig.getPelicula().getArb().getEt();
                String nomComplejoASig = cola.a.sig.getPelicula().getArb().getArb().getEt();
                if ((nomSalaA.equals(sala) && nomComplejoA.equals(complejo)) && (nomSalaASig.equals(sala) && nomComplejoASig.equals(complejo)))
                {
                    System.out.println("Entra en el primer caso");

                    if (cola.a.sig == ultimo)
                    {
                        System.out.println("Solo hay un dato y pone la cola en null");

                        cola = null;
                        nodoArbolVacio = r.getEt();
                    } else
                    {

                        do
                        {
                            Nodo c = cola.elimina();
                            nomSalaASig = cola.a.sig.getPelicula().getArb().getEt();
                            nomComplejoASig = cola.a.sig.getPelicula().getArb().getArb().getEt();
                            if (cola.a == null)
                            {
                                break;
                            }
                        } while (nomSalaASig.equals(sala) && nomComplejoASig.equals(complejo));

                        if (cola.a != null)
                        {
                            Nodo inicio2 = cola.a.sig;

                            do
                            {
                                Nodo c = cola.elimina();
                                String nomSalaC = c.getPelicula().getArb().getEt();
                                String nomComplejoC = c.getPelicula().getArb().getArb().getEt();
                                if (!(nomSalaC.equals(sala) && nomComplejoC.equals(complejo)))
                                {
                                    cola.inserta(c);
                                }
                            } while (cola.a.sig != inicio2);
                        }

                    }

                } else
                {
                    System.out.println("debe recorrer toda la cola");
                    do
                    {
                        Nodo c = cola.elimina();
                        String nomSalaC = c.getPelicula().getArb().getEt();
                        String nomComplejoC = c.getPelicula().getArb().getArb().getEt();

                        if (!(nomSalaC.equals(sala) && nomComplejoC.equals(complejo)))
                        {
                            cola.inserta(c);
                        }

                    } while (cola.a.sig != inicio && cola.a != ultimo);
                }
                r.setCcd(cola);
                if (r.getCcd() == null)
                {
                    nodoArbolVacio = r.getEt();
                }

            }
            recSala(r.getDerecha(), sala, complejo);
        }
        return nodoArbolVacio;

    }

    public ArrayList recorrerArbol(NodoArbol r, ArrayList arr)
    {

        if (r != null)
        {
            arr = recorrerArbol(r.getIzquierda(), arr);
            arr.add(r.getEt());
            arr = recorrerArbol(r.getDerecha(), arr);
        }
        return arr;
    }

    public void recPreOrd(NodoArbol r)
    {

        if (r != null)
        {
            System.out.print(r.getEt());
            recPreOrd(r.getIzquierda());
            recPreOrd(r.getDerecha());
        }
    }

    public void recPosOrd(NodoArbol r)
    {

        if (r != null)
        {
            recPosOrd(r.getIzquierda());
            recPosOrd(r.getDerecha());
            System.out.print(r.getEt());
        }
    }

    public NodoArbol busca(NodoArbol r, String et)
    {
        et = et.toUpperCase();

        if (r == null)
        {
            return r;
        } else
        {

            if (r.getEt().equalsIgnoreCase(et))
            {
                return r;
            } else
            {

                if (et.compareTo(r.getEt()) < 0)
                {
                    r = busca(r.getIzquierda(), et);
                    return r;
                }

                if (et.compareTo(r.getEt()) > 0)
                {
                    r = busca(r.getDerecha(), et);
                    return r;
                }
            }
        }
        return r;

    }

    public NodoArbol[] elimina(NodoArbol r, String et, NodoArbol arr[])
    {

        if (r == null)
        {
            System.out.println("No hay datos");
            arr[0] = r;
            arr[1] = null;
            return arr;
        } else
        {

            if (r.getEt().equals(et))
            {
                arr[1] = r;
                if (r.getDerecha() == null && r.getIzquierda() == null)
                {
                    arr[0] = null;
                } else
                {
                    if (!(r.getDerecha() != null && r.getIzquierda() != null))
                    {
                        if (r.getDerecha() != null)
                        {
                            arr[0] = r.getDerecha();
                        } else
                        {
                            arr[0] = r.getIzquierda();
                        }
                    } else
                    {
                        NodoArbol aux = r.getDerecha();
                        if (aux.getIzquierda() == null)
                        {
                            arr[0] = aux;
                            aux.setIzquierda(r.getIzquierda());

                        } else
                        {
                            NodoArbol seo = sucesorEO(r.getDerecha());
                            aux = seo.getIzquierda();
                            arr[0] = aux;
                            seo.setIzquierda(aux.getDerecha());
                            aux.setDerecha(r.getDerecha());
                            aux.setIzquierda(r.getIzquierda());
                        }

                    }
                }

                r.setDerecha(null);
                r.setIzquierda(null);

            } else
            {
                if (r.getEt().compareTo(et) > 0)
                {
                    elimina(r.getIzquierda(), et, arr);
                    r.setIzquierda(arr[0]);
                } else
                {

                    elimina(r.getDerecha(), et, arr);
                    r.setDerecha(arr[0]);
                }
                arr[0] = r;
            }
        }
        return arr;
    }

    public NodoArbol sucesorEO(NodoArbol r)
    {

        if (r.getIzquierda().getIzquierda() != null)
        {
            return sucesorEO(r.getIzquierda());
        }
        return r;
    }

    private int altura(NodoArbol r)
    {
        if (r == null)
        {
            return 0;
        }
        return 1 + Math.max(altura(r.getIzquierda()), altura(r.getDerecha()));
    }

    private int fe(NodoArbol r)
    {
        if (r == null)
        {
            return 0;
        }
        return altura(r.getIzquierda()) - altura(r.getDerecha());
    }

    private NodoArbol rotarDerecha(NodoArbol y)
    {
        NodoArbol x = y.getIzquierda();
        NodoArbol temp = x.getDerecha();

        x.setDerecha(y);
        y.setIzquierda(temp);

        return x;
    }

    private NodoArbol rotarIzquierda(NodoArbol x)
    {
        NodoArbol y = x.getDerecha();
        NodoArbol temp = y.getIzquierda();

        y.setIzquierda(x);
        x.setDerecha(temp);

        return y;
    }

    public NodoArbol balancear(NodoArbol r)
    {

        if (r == null)
        {
            return null;
        }

        int fe = fe(r);

        if (fe > 1 && fe(r.getIzquierda()) >= 0)
        {
            return rotarDerecha(r);
        }

        if (fe > 1 && fe(r.getIzquierda()) < 0)
        {
            r.setIzquierda(rotarIzquierda(r.getIzquierda()));
            return rotarDerecha(r);
        }

        if (fe < -1 && fe(r.getDerecha()) <= 0)
        {
            return rotarIzquierda(r);
        }

        if (fe < -1 && fe(r.getDerecha()) > 0)
        {
            r.setDerecha(rotarDerecha(r.getDerecha()));
            return rotarIzquierda(r);
        }

        return r;
    }

    /**
     * @return the r
     */
    public NodoArbol getR()
    {
        return r;
    }

    /**
     * @param r the r to set
     */
    public void setR(NodoArbol r)
    {
        this.r = r;
    }

}
