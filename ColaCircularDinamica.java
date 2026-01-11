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
public class ColaCircularDinamica implements Serializable
{

    Nodo a = null;

    public void inserta(Nodo n)
    {

        
        if (a == null)
        {
            a = n;
            a.setSig(a);
            System.out.println("Se inserta en la cola");
        } else
        {

            n.setSig(a.getSig());
            a.setSig(n);
            a = n;
            System.out.println("Se inserta en la cola");
        }
    }

    public Nodo elimina()
    {

        if (a != null)
        {
            Nodo n = a.getSig();

            if (n != a)
            {
                a.setSig(n.getSig());
                n.setSig(null);
                return n;
            } else
            {
                a.setSig(null);
                a = null;
                return n;
               
            }
        }
        return null;
        
    }

}
