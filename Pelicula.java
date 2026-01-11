/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import static edd.Manipula.sumarDias;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author andri
 */
public class Pelicula implements Serializable
{

    private String nom;
    private ArrayList<DetallePelicula> detalleP;
    private Date fechaEstreno;
    private static final long serialVersionUID = 1L;

    public Pelicula(String nom, ArrayList<DetallePelicula> detalleP, Date fechaEstreno)
    {
        this.nom = nom;
        this.detalleP = detalleP;
        this.fechaEstreno = fechaEstreno;
    }

    public static Pelicula replica(Pelicula p, int d, String ciudad, String complejo, String sala, String horarioBase)
    {
        if (d <= 0 || p.getDetalleP() == null || p.getDetalleP().isEmpty() || horarioBase == null || horarioBase.isEmpty())
        {
            return null;
        }

        DetallePelicula detalleBaseAreplicar = null;

        Date fechaEstreno = p.getFechaEstreno();

        for (DetallePelicula dp : p.getDetalleP())
        {
            if (dp.getHorario().equals(horarioBase) && dp.getFecha().equals(fechaEstreno))
            {
                detalleBaseAreplicar = dp;
                break;
            }
        }

        if (detalleBaseAreplicar == null)
        {
            System.err.println("Error de Réplica: No se encontró el detalle de horario base para replicar: " + horarioBase);
            return null;
        }

        String[] rutaSala = new String[]
        {
            ciudad, complejo, sala
        };
        Object objSala = Manipula.buscaMultinivel(VtnP.r, rutaSala, 0);

        if (objSala == null || !(objSala instanceof Sala salaObj))
        {
            System.err.println("Error de Réplica: Fallo al encontrar o castear el objeto Sala en la multilista.");
            return null;
        }

        for (int i = 1; i <= d; i++)
        {
            Date nuevaFecha = Manipula.sumarDias(fechaEstreno, i);
            System.out.println(i);
            int filas = salaObj.getNumFilas();
            int[] asientosPorFila = salaObj.getNumAsiento();
            int[][] nuevaDistribucion = new int[filas][];

            for (int f = 0; f < filas; f++)
            {
                if (asientosPorFila != null && f < asientosPorFila.length)
                {
                    nuevaDistribucion[f] = new int[asientosPorFila[f]];
                } else
                {
                    System.err.println("Error: Configuración de asientos por fila incorrecta en Sala.");
                    return null;
                }
            }

            DetallePelicula nuevoDetalle = new DetallePelicula(
                    detalleBaseAreplicar.getHorario(),
                    nuevaDistribucion,
                    nuevaFecha
            );

            p.getDetalleP().add(nuevoDetalle);
        }
        return p;
    }

    public String getNom()
    {
        return nom;
    }

    public void setNom(String nom)
    {
        this.nom = nom;
    }

    public ArrayList<DetallePelicula> getDetalleP()
    {
        return detalleP;
    }

    public void setDetalleP(ArrayList<DetallePelicula> detalleP)
    {
        this.detalleP = detalleP;
    }

    public Date getFechaEstreno()
    {
        return fechaEstreno;
    }

    public void setFechaEstreno(Date fechaEstreno)
    {
        this.fechaEstreno = fechaEstreno;
    }

}
