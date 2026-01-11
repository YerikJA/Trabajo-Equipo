/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;

/**
 *
 * @author andri Modificar esta clase a una lista doblemente ligada circular
 */
public class ListaDoblementeLigadaCircularM implements Serializable
{

    public transient NodoMultiLista r;
    private static final long serialVersionUID = 1L;

    /**
     * @return the r
     */
    public NodoMultiLista getR()
    {
        return r;
    }

    /**
     * @param r the r to set
     */
    public void setR(NodoMultiLista r)
    {
        this.r = r;
    }

    //primera correción
    public void inserta(NodoMultiLista n)
    {
        if (n == null)
        {
            return;
        }

        if (r == null)
        {
            r = n;
            r.setSig(r);
            r.setAnt(r);
            return;
        }

        NodoMultiLista aux = r.getSig();

        do
        {

            if (n.getEt().compareTo(aux.getEt()) < 0)
            {
                break;
            }

            if (n.getEt().compareTo(r.getEt()) >= 0)
            {
                aux = r.getSig();
                break;
            }

            aux = aux.getSig();

        } while (aux != r.getSig());

        NodoMultiLista anterior = aux.getAnt();

        n.setAnt(anterior);
        n.setSig(aux);
        anterior.setSig(n);
        aux.setAnt(n);

        if (n.getEt().compareTo(r.getEt()) >= 0)
        {
            r = n;
        }
    }

    public NodoMultiLista elimina(String et)
    {

        if (r != null)
        {
            if (et.compareTo(r.getSig().getEt()) < 0 && et.compareTo(r.getEt()) > 0)
            {
                System.out.println("El nodo que se quiere eliminar no existe");
            } else
            {

                NodoMultiLista aux = r;
                if (aux.getSig() == r && r.getEt().equals(et))
                {
                    r.setSig(null);
                    r.setAnt(null);
                    r = null;
                    return r;
                } else
                {

                    do
                    {
                        if (aux.getSig().getEt().equals(et))
                        {

                            NodoMultiLista e = aux.getSig();
//                        
                            aux.setSig(e.getSig());
                            e.setSig(null);
                            e.setAnt(null);
                            aux.getSig().setAnt(aux);
                            if (e == r)
                            {
                                r = aux;
                            }
                            return e;
                        } else
                        {

                            aux = aux.getSig();
                        }
                    } while (aux != r);
                }

            }
        }
        return null;
    }

    public String toString(NodoMultiLista r)
    {
        String s = "";

        if (r != null)
        {
            String et = "";
            et = r.getEt();

            do
            {
                s += r.getSig().getObj().toString() + "\n";
                r = r.getSig();
            } while (r.getEt() != et);
        } else
        {

            s += "No hay datos";
        }

        return s;
    }

    public String toString2(NodoMultiLista x)
    {
        String s = "";

        if (r != null)
        {

            do
            {
                s += x.getSig().getObj().toString() + "\n";
                x = x.getSig();
            } while (x != r);
        } else
        {

            s += "No hay datos";
        }

        return s;
    }

    /*
    
    El método debe llamarse con b en falso
     */
    public String toStringR(NodoMultiLista x, boolean b)
    {
        String s = "";

        if (r != null)
        {

            if (x == r && b == false)
            {
                x = r.getSig();
                s = x.getObj() + "\n" + toStringR(x.getSig(), true);
            } else
            {

                if (x != r)
                {
                    s = x.getObj() + "\n" + toStringR(x.getSig(), true);
                } else
                {

                    s = x.getObj() + "\n";
                }
            }
            x = x.getAnt();
            if (x != r)
            {
                s += x.getObj() + "\n";
            }
        } else
        {

            System.out.println("No hay datos");
        }

        return s;
    }

}
