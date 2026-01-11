/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edd;

import cjb.ci.Mensajes;
import static edd.Manipula.inserta;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author andri
 */
public class VtnCHorario extends javax.swing.JFrame
{

    public String ciudad;
    public String complejo;
    public String sala;
    public String pelicula;
    private DefaultTableModel mt = new DefaultTableModel();
    public DetallePelicula[] arr;

    /**
     * Creates new form VtnConsulta
     *
     * @param ciudad
     * @param complejo
     * @param sala
     * @param pelicula
     */
    public VtnCHorario(String ciudad, String complejo, String sala, String pelicula)
    {
        initComponents();
        this.ciudad = ciudad;
        this.complejo = complejo;
        this.sala = sala;
        this.pelicula = pelicula;

        inicializarTabla();
        recargarTabla(); // Ya carga desde inicio

        jTable1.setDefaultRenderer(Object.class, new DefaultTableCellRenderer()
        {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column)
            {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                c.setForeground(Color.WHITE);
                c.setBackground(row % 2 == 0 ? Color.decode("#000000") : Color.decode("#1e1e1e"));

                if (isSelected)
                {
                    c.setBackground(Color.decode("#336699"));
                    c.setForeground(Color.YELLOW);
                }

                if (c instanceof JComponent)
                {
                    ((JComponent) c).setOpaque(true);
                }
                return c;
            }
        });
    }

    public DetallePelicula[] despHorarios(String ciudad, String complejo, String sala, String pelicula)
    {

        NodoMultiLista x1 = MultiListaDoblementeLigadaCircular.busca(VtnP.r, ciudad);
        if (x1 != null)
        {
            NodoMultiLista x2 = MultiListaDoblementeLigadaCircular.busca(x1.getAbj(), complejo);
            if (x2 != null)
            {
                NodoMultiLista x3 = MultiListaDoblementeLigadaCircular.busca(x2.getAbj(), sala);
                if (x3 != null)
                {
                    NodoMultiLista x4 = MultiListaDoblementeLigadaCircular.busca(x3.getAbj(), pelicula);

                    if (x4 != null && x4.getObj() instanceof Pelicula p)
                    {

                        if (p.getDetalleP() != null && !p.getDetalleP().isEmpty())
                        {
                            arr = new DetallePelicula[p.getDetalleP().size()];
                            for (int i = 0; i < p.getDetalleP().size(); i++)
                            {

                                DetallePelicula dp = p.getDetalleP().get(i);
                                arr[i] = dp;
                            }
                        } else
                        {
                            Mensajes.error(this, "El ArrayList de horarios está vacío o nulo.");
                        }
                        return arr;
                    } else
                    {
                        Mensajes.error(this, "El error está en película");
                    }
                } else
                {
                    Mensajes.error(this, "El error está en sala");
                }
            } else
            {
                Mensajes.error(this, "El error está en complejo");
            }
        } else
        {
            Mensajes.error(this, "El error está en ciudad");
        }

        return arr != null ? arr : new DetallePelicula[0];

    }

    private void inicializarTabla()
    {

        String[] columnas =
        {
            "Horario", "Fecha"
        };

        mt = new DefaultTableModel(columnas, 0)
        {
            
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;

            }
        };

        jTable1.setBackground(new Color(30, 30, 30));
        jTable1.setModel(mt);
        jTable1.setBackground(new Color(30, 30, 30, 220));

        jTable1.getTableHeader().setReorderingAllowed(false);

        jTable1.getTableHeader().setDefaultRenderer(new VtnCHorario.CustomHeaderRenderer());

        jTable1.setBackground(new Color(30, 30, 30)); 

        jTable1.getTableHeader().setReorderingAllowed(false);

        jTable1.getTableHeader().repaint();

    }

    public void recargarTabla()
    {

        arr = despHorarios(ciudad, complejo, sala, pelicula);
        mt.setRowCount(0);
        if (arr != null)
        {
            for (int i = 0; i < arr.length; i++)
            {
                mt.addRow(new Object[]
                {
                    arr[i].getHorario(),
                    arr[i].getFecha()
                });

            }

            jTable1.setVisible(true);
            jScrollPane2.setVisible(true);

            jScrollPane2.revalidate();
            jScrollPane2.repaint();
        }

    }

    public class CustomHeaderRenderer extends DefaultTableCellRenderer
    {

        public CustomHeaderRenderer()
        {
            setBackground(Color.decode("#336699"));

            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 30)); 
            setHorizontalAlignment(SwingConstants.CENTER);

            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)
        {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            return this;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jPanel1 = new javax.swing.JPanel();
        etTitulo2 = new javax.swing.JLabel();
        etTitulo1 = new javax.swing.JLabel();
        etRuta = new javax.swing.JLabel();
        etRuta1 = new javax.swing.JLabel();
        etRuta2 = new javax.swing.JLabel();
        etFondoGris = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        etFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setType(java.awt.Window.Type.UTILITY);
        addWindowListener(new java.awt.event.WindowAdapter()
        {
            public void windowOpened(java.awt.event.WindowEvent evt)
            {
                formWindowOpened(evt);
            }
        });

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        etTitulo2.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo2.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        etTitulo2.setForeground(new java.awt.Color(245, 197, 66));
        etTitulo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo2.setText("Prime");
        jPanel1.add(etTitulo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, 160, -1));

        etTitulo1.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo1.setFont(new java.awt.Font("SansSerif", 3, 36)); // NOI18N
        etTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo1.setText("Cinema");
        jPanel1.add(etTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 160, -1));

        etRuta.setBackground(new java.awt.Color(255, 255, 255));
        etRuta.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta.setForeground(new java.awt.Color(245, 197, 66));
        etRuta.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etRuta.setText("> Horarios disponibles");
        jPanel1.add(etRuta, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 220, -1));

        etRuta1.setBackground(new java.awt.Color(255, 255, 255));
        etRuta1.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta1.setForeground(new java.awt.Color(255, 255, 255));
        etRuta1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etRuta1.setText("HORARIOS DE PELÍCULA");
        jPanel1.add(etRuta1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 90, 360, -1));

        etRuta2.setBackground(new java.awt.Color(255, 255, 255));
        etRuta2.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta2.setForeground(new java.awt.Color(255, 255, 255));
        etRuta2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        etRuta2.setText("Punto de venta > Ver horarios");
        jPanel1.add(etRuta2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 300, -1));

        etFondoGris.setBackground(new java.awt.Color(255, 204, 0));
        etFondoGris.setForeground(new java.awt.Color(255, 255, 255));
        etFondoGris.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etFondoGris.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/FondoGris.png"))); // NOI18N
        etFondoGris.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel1.add(etFondoGris, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 90, 260, 30));

        jTable1.setBackground(new java.awt.Color(30, 30, 30));
        jTable1.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String []
            {
                "Horario", "Fecha"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 150, 610, 180));

        etFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Fondo.jpg"))); // NOI18N
        jPanel1.add(etFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowOpened(java.awt.event.WindowEvent evt)//GEN-FIRST:event_formWindowOpened
    {//GEN-HEADEREND:event_formWindowOpened

    }//GEN-LAST:event_formWindowOpened

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel etFondo;
    private javax.swing.JLabel etFondoGris;
    private javax.swing.JLabel etRuta;
    private javax.swing.JLabel etRuta1;
    private javax.swing.JLabel etRuta2;
    private javax.swing.JLabel etTitulo1;
    private javax.swing.JLabel etTitulo2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

    /**
     * @return the ciudad
     */
}
