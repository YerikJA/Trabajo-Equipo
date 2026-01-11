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
public class Sala implements Serializable
{

    private int num;
    private int numFilas;
    private int[] numAsiento;
    private double precio;
    private double recaudacion;
    private static final long serialVersionUID = 1L;

    public Sala(int num, int numFilas, int[] numAsiento, double precio)
    {
        this.num = num;
        this.numFilas = numFilas;
        this.numAsiento = numAsiento;
        this.precio = precio;

    }

    /**
     * @return the num
     */
    public int getNum()
    {
        return num;
    }

    /**
     * @param num the num to set
     */
    public void setNum(int num)
    {
        this.num = num;
    }

    /**
     * @return the numFilas
     */
    public int getNumFilas()
    {
        return numFilas;
    }

    /**
     * @param numFilas the numFilas to set
     */
    public void setNumFilas(int numFilas)
    {
        this.numFilas = numFilas;
    }

    /**
     * @return the numAsiento
     */
    public int[] getNumAsiento()
    {
        return numAsiento;
    }

    /**
     * @param numAsiento the numAsiento to set
     */
    public void setNumAsiento(int[] numAsiento)
    {
        this.numAsiento = numAsiento;
    }

    /**
     * @return the precio
     */
    public double getPrecio()
    {
        return precio;
    }

    /**
     * @param precio the precio to set
     */
    public void setPrecio(double precio)
    {
        this.precio = precio;
    }

    /**
     * @return the recaudacion
     */
    public double getRecaudacion()
    {
        return recaudacion;
    }

    /**
     * @param recaudacion the recaudacion to set
     */
    public void setRecaudacion(double recaudacion)
    {
        this.recaudacion = recaudacion;
    }

}
