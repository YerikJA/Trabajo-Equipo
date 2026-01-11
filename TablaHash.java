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
 */
public class TablaHash implements Serializable
{

    private ArbolBinario[] arr;
    private static int factor = 65;

    public void llena()
    {

        arr = new ArbolBinario[27];
        for (int i = 0; i < getArr().length; i++)
        {
            getArr()[i] = new ArbolBinario();
        }
    }

    public ArbolBinario[] inserta(ArbolBinario[] arr, NodoArbol n, Nodo x, NodoMultiLista nm)
    {

        if (n != null)
        {
            String et = n.getEt().toUpperCase();
            et = et.trim();
            char arrC[] = et.toCharArray();
            int f = (int) arrC[0];
            int pos = f - factor;
            if (pos >= 0 && pos <= 25)
            {
                System.out.println("Se inserta en otra posicion");
                arr[pos].setR(arr[pos].inserta(arr[pos].r, n, x, nm, false));
                arr[pos].setR(arr[pos].balancear(arr[pos].r));
            } else
            {

                System.out.println("Se inserta en la tabla posicion 26");
                arr[26].setR(arr[26].inserta(arr[26].r, n, x, nm, false));
                arr[26].setR(arr[26].balancear(arr[26].r));
            }

        } else
        {

            System.out.println("No hace nada en el inserta arbol");
        }
        return arr;

    }

    public Object[] elimina(ArbolBinario[] arr, String et)
    {
        Object retorno[] = new Object[2];
        if (arr == null)
        {
            return null;
        } else
        {
            NodoArbol arrEliminaArbol[] = new NodoArbol[2];

            et = et.trim().toUpperCase();
            char arrC[] = et.toCharArray();
            int f = (int) arrC[0];
            int pos = f - factor;

            if (pos >= 0 && pos <= 25)
            {
                arrEliminaArbol = arr[pos].elimina(arr[pos].r, et, arrEliminaArbol);
                arr[pos].r = (arrEliminaArbol[0]);
                retorno[0] = arr;
                retorno[1] = arrEliminaArbol[1];
            } else
            {
                arrEliminaArbol = arr[26].elimina(arr[26].r, et, arrEliminaArbol);
                arr[26].r = (arrEliminaArbol[0]);
                retorno[0] = arr;
                retorno[1] = arrEliminaArbol[1];
            }

        }
        return retorno;
    }

    public static ArbolBinario busca(TablaHash th, String et)
    {
        if (th != null)
        {
            et = et.trim();
            char arr[] = et.toCharArray();
            int f = (int) arr[0];
            int pos = f - factor;

            if (pos >= 0 && pos <= 25)
            {
                return th.getArr()[pos];
            } else
            {

                return th.getArr()[26];
            }

        }
        return null;
    }

    public ArrayList despPeliculas(TablaHash th)
    {

        ArrayList<String> arr = new ArrayList<>();
        if (th != null)
        {

            for (int i = 0; i < th.getArr().length; i++)
            {

                if (th.getArr()[i].r != null)
                {

                    arr = th.getArr()[i].recorrerArbol(th.getArr()[i].r, arr);
                }

            }
        }
        return arr;

    }

    /**
     * @return the arr
     */
    public ArbolBinario[] getArr()
    {
        return arr;
    }

    /**
     * @param arr the arr to set
     */
    public void setArr(ArbolBinario[] arr)
    {
        this.arr = arr;
    }

    /**
     * @return the factor
     */
    public int getFactor()
    {
        return factor;
    }

    /**
     * @param factor the factor to set
     */
    public void setFactor(int factor)
    {
        this.factor = factor;
    }

}
