/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author andri
 */
/**
 * El elimina debe retornar el dato eliminado con un arreglo de nodo r va en la
 * posicion 0 del arreglo y el dato eliminado va en la uno
 *
 * @author andri
 */
public class MultiListaDoblementeLigadaCircular implements Serializable
{

    public transient NodoMultiLista r = null;
    private static final long serialVersionUID = 1L;

    public MultiListaDoblementeLigadaCircular()
    {
        this.r = null;
    }

    public NodoMultiLista inserta(NodoMultiLista r, String[] arr, int nivel, NodoMultiLista n)
    {
        return insertaRecursivo(r, arr, nivel, n, null);
    }

    private NodoMultiLista insertaRecursivo(NodoMultiLista r, String[] arr, int nivel, NodoMultiLista n, NodoMultiLista padre)
    {

        if (arr.length - 1 == nivel)
        {
            ListaDoblementeLigadaCircularM ldlcm = new ListaDoblementeLigadaCircularM();
            ldlcm.setR(r);
            ldlcm.inserta(n);

            n.setArb(padre);

            return ldlcm.r;
        } else
        {
            NodoMultiLista aux = MultiListaDoblementeLigadaCircular.busca(r, arr[nivel]);

            if (aux == null)
            {
                NodoMultiLista nuevoNivel = new NodoMultiLista(null, arr[nivel]);

                nuevoNivel.setArb(padre);

                ListaDoblementeLigadaCircularM ldlcm = new ListaDoblementeLigadaCircularM();
                ldlcm.setR(r);
                ldlcm.inserta(nuevoNivel);

                r = ldlcm.r;
                aux = nuevoNivel;
            }

            NodoMultiLista nuevaRaizHijo = insertaRecursivo(aux.getAbj(), arr, nivel + 1, n, aux);

            aux.setAbj(nuevaRaizHijo);

            if (nuevaRaizHijo != null)
            {
                NodoMultiLista curr = nuevaRaizHijo.getSig();
                NodoMultiLista inicio = nuevaRaizHijo;
                do
                {
                    curr.setArb(aux);
                    curr = curr.getSig();
                } while (curr != nuevaRaizHijo.getSig());

            }

            return r;
        }
    }

    public NodoMultiLista[] elimina(NodoMultiLista r, String[] arr, int nivel, String et)
    {

        NodoMultiLista retorno[] = new NodoMultiLista[2];

        if (arr.length - 1 == nivel)
        {
            ListaDoblementeLigadaCircularM ldlcm = new ListaDoblementeLigadaCircularM();
            ldlcm.setR(r);
            retorno[0] = ldlcm.elimina(et);
            retorno[1] = ldlcm.r;

        } else
        {

            NodoMultiLista aux = busca(r, arr[nivel]);
            if (aux != null)
            {
                NodoMultiLista[] resultado = elimina(aux.getAbj(), arr, nivel + 1, et);

                aux.setAbj(resultado[1]);

                if (resultado[1] != null)
                {
                    resultado[1].setArb(aux);
                }

                retorno[0] = resultado[0];
                retorno[1] = r;

            } else
            {

                System.out.println("No se encontro el dato" + arr[nivel]);
                retorno[0] = null;
                retorno[1] = r;
            }

        }

        return retorno;

    }

    public static NodoMultiLista busca(NodoMultiLista r, String s)
    {

        if (r != null)
        {
            NodoMultiLista inicio = r;

            do
            {
                if (r.getEt().equals(s))
                {
                    return r;
                } else
                {
                    r = r.getSig();
                }
            } while (r != inicio);
        }
        return null;
    }

    public String eliPelicula(Date fechaCorte, int diasAntiguedad, TablaHash th)
    {
        String resumen = "";
        ArrayList<String[]> porEliminar = new ArrayList<>();
        int contador = 0;

        System.out.println("\n--- BUSCANDO PELÍCULAS CADUCAS ---");

        if (r != null)
        {
            NodoMultiLista auxCiudad = r;
            do
            {
                NodoMultiLista raizComplejo = auxCiudad.getAbj();
                if (raizComplejo != null)
                {
                    NodoMultiLista auxComplejo = raizComplejo;
                    do
                    {
                        NodoMultiLista raizSala = auxComplejo.getAbj();
                        if (raizSala != null)
                        {
                            NodoMultiLista auxSala = raizSala;
                            do
                            {
                                NodoMultiLista raizPelicula = auxSala.getAbj();
                                if (raizPelicula != null)
                                {
                                    NodoMultiLista auxPeli = raizPelicula;
                                    do
                                    {
                                        if (auxPeli.getObj() instanceof Pelicula)
                                        {
                                            Pelicula p = (Pelicula) auxPeli.getObj();
                                            long dias = Manipula.calcularDiferenciaDias(p.getFechaEstreno(), fechaCorte);

                                            if (dias >= diasAntiguedad)
                                            {
                                                String[] datos = new String[4];
                                                datos[0] = auxCiudad.getEt();
                                                datos[1] = auxComplejo.getEt();
                                                datos[2] = auxSala.getEt();
                                                datos[3] = auxPeli.getEt();
                                                porEliminar.add(datos);
                                                System.out.println("Marcada para borrar: " + p.getNom());
                                            }
                                        }
                                        auxPeli = auxPeli.getSig();
                                    } while (auxPeli != raizPelicula);
                                }
                                auxSala = auxSala.getSig();
                            } while (auxSala != raizSala);
                        }
                        auxComplejo = auxComplejo.getSig();
                    } while (auxComplejo != raizComplejo);
                }
                auxCiudad = auxCiudad.getSig();
            } while (auxCiudad != r);
        }

        if (porEliminar.isEmpty())
        {
            return "No se encontraron películas con " + diasAntiguedad + " días de antigüedad.";
        }

        for (String[] datos : porEliminar)
        {

            String[] rutaCompleta =
            {
                datos[0], datos[1], datos[2], datos[3]
            };

            this.r = Manipula.eliminaVinculadoPorDias(this, th, this.r, rutaCompleta, 0, datos[3]);

            resumen += " - Eliminada: " + datos[3] + " (Sala: " + datos[2] + ")\n";
            contador++;
        }

        return "Se eliminaron " + contador + " películas.\n" + resumen;
    }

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

    public ArrayList<Sala> ordenaSalas(NodoMultiLista r)
    {
        ArrayList<Sala> todasLasSalas = new ArrayList<>();

        if (r != null)
        {
            NodoMultiLista auxCiudad = r;
            do
            {
                NodoMultiLista raizComplejo = auxCiudad.getAbj();
                if (raizComplejo != null)
                {
                    NodoMultiLista auxComplejo = raizComplejo;
                    do
                    {
                        NodoMultiLista raizSala = auxComplejo.getAbj();
                        if (raizSala != null)
                        {
                            NodoMultiLista auxSala = raizSala;
                            do
                            {
                                todasLasSalas.add((Sala) auxSala.getObj());
                                auxSala = auxSala.getSig();
                            } while (auxSala != raizSala);
                        }
                        auxComplejo = auxComplejo.getSig();
                    } while (auxComplejo != raizComplejo);
                }
                auxCiudad = auxCiudad.getSig();
            } while (auxCiudad != r);
        }

        int n = todasLasSalas.size();
        for (int i = 0; i < n - 1; i++)
        {
            for (int j = 0; j < n - i - 1; j++)
            {
                Sala salaActual = todasLasSalas.get(j);
                Sala salaSiguiente = todasLasSalas.get(j + 1);

                if (salaActual.getRecaudacion() < salaSiguiente.getRecaudacion())
                {
                    todasLasSalas.set(j, salaSiguiente);
                    todasLasSalas.set(j + 1, salaActual);
                }
            }
        }
        return todasLasSalas;
    }

    public ArrayList<Sala> oSalasPorComplejo(NodoMultiLista r, String nomCiudad, String complejoNom)
    {
        ArrayList<Sala> salasDelComplejo = new ArrayList<>();

        NodoMultiLista nodoCiudad = busca(r, nomCiudad);

        if (nodoCiudad != null)
        {
            NodoMultiLista nodoComplejo = busca(nodoCiudad.getAbj(), complejoNom);

            if (nodoComplejo != null)
            {
                NodoMultiLista raizSala = nodoComplejo.getAbj();
                if (raizSala != null)
                {
                    NodoMultiLista auxSala = raizSala;
                    do
                    {
                        if (auxSala.getObj() instanceof Sala)
                        {
                            salasDelComplejo.add((Sala) auxSala.getObj());
                        }
                        auxSala = auxSala.getSig();
                    } while (auxSala != raizSala);
                }
            }
        }

        if (!salasDelComplejo.isEmpty())
        {
            int n = salasDelComplejo.size();
            for (int i = 0; i < n - 1; i++)
            {
                for (int j = 0; j < n - i - 1; j++)
                {
                    if (salasDelComplejo.get(j).getRecaudacion() < salasDelComplejo.get(j + 1).getRecaudacion())
                    {
                        Sala temp = salasDelComplejo.get(j);
                        salasDelComplejo.set(j, salasDelComplejo.get(j + 1));
                        salasDelComplejo.set(j + 1, temp);
                    }
                }
            }
        }

        return salasDelComplejo;
    }
}
