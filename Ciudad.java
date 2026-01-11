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
public class Ciudad implements Serializable
{

    private static final long serialVersionUID = 1L;
    private String nom;
    private String edo;
    private String pais;

    public Ciudad(String nom, String edo, String pais)
    {
        this.nom = nom;
        this.edo = edo;
        this.pais = pais;
    }

    /**
     * @return the nom
     */
    public String getNom()
    {
        return nom;
    }

    /**
     * @param nom the nom to set
     */
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    /**
     * @return the edo
     */
    public String getEdo()
    {
        return edo;
    }

    /**
     * @param edo the edo to set
     */
    public void setEdo(String edo)
    {
        this.edo = edo;
    }

    /**
     * @return the pais
     */
    public String getPais()
    {
        return pais;
    }

    /**
     * @param pais the pais to set
     */
    public void setPais(String pais)
    {
        this.pais = pais;
    }

}
