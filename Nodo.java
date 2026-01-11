/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;

/**
 *
 * @author andri
 */
public class Nodo implements Serializable
{

    public String et;
    public Nodo sig;
    private NodoMultiLista pelicula;

    public Nodo(String et, NodoMultiLista pelicula)
    {

        this.et = et;
        this.pelicula = pelicula;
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
    public Nodo getSig()
    {
        return sig;
    }

    /**
     * @param sig the sig to set
     */
    public void setSig(Nodo sig)
    {
        this.sig = sig;
    }

    @Override
    public String toString()
    {

        return "Nodo{" + "et=" + et + ", sig=" + sig + "nMulti= " + getPelicula() + '}';
    }

    /**
     * @return the pelicula
     */
    public NodoMultiLista getPelicula()
    {
        return pelicula;
    }

    /**
     * @param pelicula the pelicula to set
     */
    public void setPelicula(NodoMultiLista pelicula)
    {
        this.pelicula = pelicula;
    }

}
