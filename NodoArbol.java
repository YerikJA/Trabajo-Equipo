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
public class NodoArbol implements Serializable
{

    public ColaCircularDinamica ccd;
    public String et;
    public NodoArbol izquierda;
    public NodoArbol derecha;

    /**
     * @return the et
     */
    public String getEt()
    {
        return et;
    }

    public NodoArbol(ColaCircularDinamica ccd, String et)
    {
        this.ccd = ccd;
        this.et = et;

    }

    /**
     * @param et the et to set
     */
    public void setEt(String et)
    {
        this.et = et;
    }

    /**
     * @return the izquierda
     */
    public NodoArbol getIzquierda()
    {
        return izquierda;
    }

    /**
     * @param izquierda the izquierda to set
     */
    public void setIzquierda(NodoArbol izquierda)
    {
        this.izquierda = izquierda;
    }

    /**
     * @return the derecha
     */
    public NodoArbol getDerecha()
    {
        return derecha;
    }

    /**
     * @param derecha the derecha to set
     */
    public void setDerecha(NodoArbol derecha)
    {
        this.derecha = derecha;
    }

    /**
     * @return the ccd
     */
    public ColaCircularDinamica getCcd()
    {
        return ccd;
    }

    /**
     * @param ccd the ccd to set
     */
    public void setCcd(ColaCircularDinamica ccd)
    {
        this.ccd = ccd;
    }

}
