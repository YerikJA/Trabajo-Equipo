/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edd;

import cjb.ci.CtrlInterfaz;
import cjb.ci.Mensajes;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC
 */
public class VtnSalaMasProductiva extends javax.swing.JFrame
{

    private DefaultTableModel mt = new DefaultTableModel();

    public VtnSalaMasProductiva()
    {
        initComponents();
        String[] columnNames =
        {
            "Sala #", "Recaudación"
        };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        jTable1.setModel(tableModel);
        jTable1.setEnabled(false);

        inicializarTabla();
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
                    c.setBackground(Color.decode("#336699")); // Azul de selección, por ejemplo
                    c.setForeground(Color.YELLOW);
                }
                if (c instanceof JComponent)
                {
                    ((JComponent) c).setOpaque(true);
                }
                return c;
            }
        });

        llenarCiudades();
    }

    public void llenarCiudades()
    {
        String[] arrCiudades = new String[1];
        arrCiudades = Manipula.despX(VtnP.r, arrCiudades, 0);

        ciudadC.removeAllItems();
        complejoC.removeAllItems();
        complejoC.setEnabled(false);

        limpiarTabla();

        if (arrCiudades != null && arrCiudades.length > 0 && arrCiudades[0] != null)
        {
            for (String c : arrCiudades)
            {
                ciudadC.addItem(c);
            }
            ciudadC.setEnabled(true);
            if (ciudadC.getItemCount() > 0)
            {
                ciudadC.setSelectedIndex(0);
            }
        } else
        {
            ciudadC.setEnabled(false);
            Mensajes.error(this, "No hay ciudades registradas para iniciar la consulta.");
        }
    }

    public void limpiarTabla()
    {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
    }

    public void cargarDatosTabla()
    {
        limpiarTabla();

        if (ciudadC.getSelectedItem() != null && complejoC.getSelectedItem() != null)
        {
            String nomCiudad = String.valueOf(ciudadC.getSelectedItem());
            String nomComplejo = String.valueOf(complejoC.getSelectedItem());
            ArrayList<Sala> salasOrdenadas = VtnP.ml.oSalasPorComplejo(VtnP.r, nomCiudad, nomComplejo);

            DefaultTableModel tableModel = (DefaultTableModel) jTable1.getModel();

            if (salasOrdenadas != null && !salasOrdenadas.isEmpty())
            {
                for (Sala sala : salasOrdenadas)
                {
                    Object[] rowData =
                    {
                        sala.getNum(),
                        String.format("$%,.2f", sala.getRecaudacion())
                    };
                    tableModel.addRow(rowData);
                }
                jTable1.setEnabled(true);
                jTable1.setVisible(true);
                jScrollPane1.setVisible(true);

                jScrollPane1.revalidate();
                jScrollPane1.repaint();
            } else
            {
                tableModel.addRow(new Object[]
                {
                    "Sin Salas", "$0.00"
                });
                jTable1.setEnabled(false);
            }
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
            // Simplemente llama al constructor de la clase base, ya configuramos todo
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            return this;
        }
    }

    private void inicializarTabla()
    {

        String[] columnas =
        {
            "#SALA", "RECAUDACIÓN"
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

        jTable1.getTableHeader().setDefaultRenderer(new VtnSalaMasProductiva.CustomHeaderRenderer());

        jTable1.setBackground(new Color(30, 30, 30));

        jTable1.getTableHeader().setReorderingAllowed(false);

        jTable1.getTableHeader().repaint();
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

        jPanel2 = new javax.swing.JPanel();
        etTitulo3 = new javax.swing.JLabel();
        etTitulo4 = new javax.swing.JLabel();
        etRuta1 = new javax.swing.JLabel();
        etRuta4 = new javax.swing.JLabel();
        etTitulo1 = new javax.swing.JLabel();
        etFondoGris = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ciudadC = new javax.swing.JComboBox<>();
        complejoC = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        etFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SALA MÁS PRODUCTIVA");

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        etTitulo3.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo3.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        etTitulo3.setForeground(new java.awt.Color(245, 197, 66));
        etTitulo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo3.setText("Prime");
        jPanel2.add(etTitulo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, 160, -1));

        etTitulo4.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo4.setFont(new java.awt.Font("SansSerif", 3, 36)); // NOI18N
        etTitulo4.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo4.setText("Cinema");
        jPanel2.add(etTitulo4, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 160, -1));

        etRuta1.setBackground(new java.awt.Color(255, 255, 255));
        etRuta1.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta1.setForeground(new java.awt.Color(245, 197, 66));
        etRuta1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etRuta1.setText("> Sala más productiva");
        jPanel2.add(etRuta1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, 220, -1));

        etRuta4.setBackground(new java.awt.Color(255, 255, 255));
        etRuta4.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta4.setForeground(new java.awt.Color(255, 255, 255));
        etRuta4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        etRuta4.setText("Administración > Sala");
        jPanel2.add(etRuta4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 220, -1));

        etTitulo1.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo1.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        etTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo1.setText("FILTROS");
        jPanel2.add(etTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 220, 40));

        etFondoGris.setBackground(new java.awt.Color(255, 204, 0));
        etFondoGris.setForeground(new java.awt.Color(255, 255, 255));
        etFondoGris.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etFondoGris.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/FondoGris.png"))); // NOI18N
        etFondoGris.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(etFondoGris, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 70, 220, 40));

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(224, 224, 224));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ciudad:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 120, 260, -1));

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 20)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(224, 224, 224));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Complejo:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 120, 240, -1));

        ciudadC.setBackground(new java.awt.Color(30, 30, 30));
        ciudadC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        ciudadC.setForeground(new java.awt.Color(224, 224, 224));
        ciudadC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        ciudadC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                ciudadCActionPerformed(evt);
            }
        });
        jPanel2.add(ciudadC, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 150, 260, -1));

        complejoC.setBackground(new java.awt.Color(30, 30, 30));
        complejoC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        complejoC.setForeground(new java.awt.Color(224, 224, 224));
        complejoC.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        complejoC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                complejoCActionPerformed(evt);
            }
        });
        jPanel2.add(complejoC, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 150, 240, -1));

        jTable1.setBackground(new java.awt.Color(30, 30, 30));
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
                "Sala #", "Recaudación"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 210, 630, 160));

        etFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Fondo.jpg"))); // NOI18N
        jPanel2.add(etFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ciudadCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_ciudadCActionPerformed
    {//GEN-HEADEREND:event_ciudadCActionPerformed
        complejoC.removeAllItems();
        complejoC.setEnabled(false);
        limpiarTabla();

        if (ciudadC.getSelectedItem() != null)
        {
            String nomCiudad = String.valueOf(ciudadC.getSelectedItem());

            String[] arrRuta =
            {
                nomCiudad, ""
            };

            String[] arrComplejos = Manipula.despX(VtnP.r, arrRuta, 0);

            if (arrComplejos != null && arrComplejos.length > 0)
            {
                for (String item : arrComplejos)
                {
                    if (item != null)
                    {
                        complejoC.addItem(item);
                    }
                }

                if (complejoC.getItemCount() > 0)
                {
                    complejoC.setEnabled(true);
                    complejoC.setSelectedIndex(0);
                }
            } else
            {
                Mensajes.error(this, "La ciudad seleccionada no tiene complejos.");
            }
        }
    }//GEN-LAST:event_ciudadCActionPerformed

    private void complejoCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_complejoCActionPerformed
    {//GEN-HEADEREND:event_complejoCActionPerformed
        if (complejoC.isEnabled() && complejoC.getSelectedItem() != null)
        {
            cargarDatosTabla();
        }
    }

    public static void main(String args[])
    {
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new VtnSalaMasProductiva().setVisible(true);
            }
        });
    }//GEN-LAST:event_complejoCActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ciudadC;
    private javax.swing.JComboBox<String> complejoC;
    private javax.swing.JLabel etFondo;
    private javax.swing.JLabel etFondoGris;
    private javax.swing.JLabel etRuta1;
    private javax.swing.JLabel etRuta4;
    private javax.swing.JLabel etTitulo1;
    private javax.swing.JLabel etTitulo3;
    private javax.swing.JLabel etTitulo4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
