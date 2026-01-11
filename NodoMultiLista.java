/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import cjb.ci.Mensajes;
import java.io.Serializable;
import javax.swing.JFrame;

/**
 *
 * @author andri
 */
public class NodoMultiLista<T> implements Serializable
{

    public T obj;
    public String et;
    public NodoMultiLista sig;
    public NodoMultiLista ant;
    public NodoMultiLista abj;
    NodoMultiLista arb;
    private static final long serialVersionUID = 1L;

    public NodoMultiLista(T obj, String et)
    {
        this.obj = obj;
        this.et = et;
        sig = null;
        ant = null;
        abj = null;
    }

    /**
     * @return the obj
     */
    public T getObj()
    {
        return obj;
    }

    /**
     * @param obj the obj to set
     */
    public void setObj(T obj)
    {
        this.obj = obj;
    }

    /**
     * @return the et
     */
    public String getEt()
    {
        return et;
    }

    /**
     * @param et the et to set
     */
    public void setEt(String et)
    {
        this.et = et;
    }

    /**
     * @return the sig
     */
    public NodoMultiLista getSig()
    {
        return sig;
    }

    /**
     * @param sig the sig to set
     */
    public void setSig(NodoMultiLista sig)
    {
        this.sig = sig;
    }

    /**
     * @return the ant
     */
    public NodoMultiLista getAnt()
    {
        return ant;
    }

    /**
     * @param ant the ant to set
     */
    public void setAnt(NodoMultiLista ant)
    {
        this.ant = ant;
    }

    /**
     * @return the abj
     */
    public NodoMultiLista getAbj()
    {
        return abj;
    }

    /**
     * @param abj the abj to set
     */
    public void setAbj(NodoMultiLista abj)
    {
        this.abj = abj;

    }

    @Override
    public String toString()
    {

        return "Nodo{" + "obj=" + obj + ", et=" + et + ", sig=" + (sig != null ? sig.et : "null") + '}';

    }

    public String toString(NodoMultiLista r, int nivel)
    {
        String s = "";
        if (r != null)
        {
            r = r.getSig();
            NodoMultiLista inicio = r;

            do
            {
                s += noEspacios(nivel) + r.getEt() + "\n";

                if (r.getAbj() != null)
                {
                    s += toString(r.getAbj(), nivel + 1);
                }

                r = r.getSig();

            } while (r != inicio);
        } else
        {

            System.out.println("No hay datos");
        }

        return s;
    }

    public String despDetalleP(Pelicula p)
    {

        String s = "";
        if (p.getDetalleP() != null)
        {
            for (int i = 0; i < p.getDetalleP().size(); i++)
            {
                s += p.getDetalleP().get(i).getHorario() + " (" + p.getDetalleP().get(i).getFecha() + ")" + "\n";
            }
        }

        return s;

    }

    public String noEspacios(int nivel)
    {

        String arr[] = new String[nivel];
        String s = "";

        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = "\t";
        }

        for (int i = 0; i < arr.length; i++)
        {
            s += arr[i];
        }

        return s;
    }

    /**
     * @return the arb
     */
    public NodoMultiLista getArb()
    {
        return arb;
    }

    /**
     * @param arb the arb to set
     */
    public void setArb(NodoMultiLista arb)
    {
        this.arb = arb;
    }

}
