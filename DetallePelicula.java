/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author andri
 */
public class DetallePelicula implements Serializable
{

    private String horario;
    private int[][] distribucion;
    private Date fecha;
    private static final long serialVersionUID = 1L;

    public DetallePelicula(String horario, int[][] distribucion, Date fecha)
    {
        this.horario = horario;
        this.distribucion = distribucion;
        this.fecha = fecha;
    }

    /**
     * @return the horario
     */
    public String getHorario()
    {
        return horario;
    }

    /**
     * @param horario the horario to set
     */
    public void setHorario(String horario)
    {
        this.horario = horario;
    }

    /**
     * @return the distribucion
     */
    public int[][] getDistribucion()
    {
        return distribucion;
    }

    /**
     * @param distribucion the distribucion to set
     */
    public void setDistribucion(int[][] distribucion)
    {
        this.distribucion = distribucion;
    }

    /**
     * @return the fecha
     */
    public Date getFecha()
    {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(Date fecha)
    {
        this.fecha = fecha;
    }

}
