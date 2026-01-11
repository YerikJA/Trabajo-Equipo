/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edd;

/**
 *
 * @author Julio Cesar
 */
public class VtnPuntoDeVenta extends javax.swing.JFrame
{

    /**
     * Creates new form VtnPuntoDeVenta
     */
    public VtnPuntoDeVenta()
    {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jPanel1 = new javax.swing.JPanel();
        etBtnBoleteria = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        etAdmin = new javax.swing.JLabel();
        etBtnAdmin = new javax.swing.JLabel();
        etSeleccione = new javax.swing.JLabel();
        etBtnAdmin1 = new javax.swing.JLabel();
        etFondo = new javax.swing.JLabel();
        btnCompraBoleto = new javax.swing.JButton();
        btnCatalogo = new javax.swing.JButton();
        btnVerHorario = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        etBtnBoleteria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/LogoVerHorarioPng.png"))); // NOI18N
        etBtnBoleteria.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(etBtnBoleteria, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 280, 360, 90));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(245, 197, 66));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Prime");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 0, 160, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("SansSerif", 3, 36)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Cinema");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 160, -1));

        etAdmin.setBackground(new java.awt.Color(255, 255, 255));
        etAdmin.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        etAdmin.setForeground(new java.awt.Color(255, 255, 255));
        etAdmin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etAdmin.setText("________________________________________________________");
        etAdmin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(etAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, 450, 30));

        etBtnAdmin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/logoCatálogoPng.png"))); // NOI18N
        etBtnAdmin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(etBtnAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 190, -1, 80));

        etSeleccione.setBackground(new java.awt.Color(255, 255, 255));
        etSeleccione.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        etSeleccione.setForeground(new java.awt.Color(255, 255, 255));
        etSeleccione.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etSeleccione.setText("MÓDULO DE PUNTO DE VENTA");
        jPanel1.add(etSeleccione, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 50, 460, -1));

        etBtnAdmin1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/logoCompraPng.png"))); // NOI18N
        etBtnAdmin1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(etBtnAdmin1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, -1, 70));

        etFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Fondo.jpg"))); // NOI18N
        jPanel1.add(etFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 400));

        btnCompraBoleto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCompraBoleto.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnCompraBoletoActionPerformed(evt);
            }
        });
        jPanel1.add(btnCompraBoleto, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 110, 320, 70));

        btnCatalogo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCatalogo.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnCatalogoActionPerformed(evt);
            }
        });
        jPanel1.add(btnCatalogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 200, 310, 60));

        btnVerHorario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnVerHorario.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnVerHorarioActionPerformed(evt);
            }
        });
        jPanel1.add(btnVerHorario, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 290, 330, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCompraBoletoActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnCompraBoletoActionPerformed
    {//GEN-HEADEREND:event_btnCompraBoletoActionPerformed
        VtnAsientos va  = new VtnAsientos();
        va.setVisible(true);
    }//GEN-LAST:event_btnCompraBoletoActionPerformed

    private void btnCatalogoActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnCatalogoActionPerformed
    {//GEN-HEADEREND:event_btnCatalogoActionPerformed
        VtnConsulta vc= new VtnConsulta();
        vc.setVisible(true);
    }//GEN-LAST:event_btnCatalogoActionPerformed

    private void btnVerHorarioActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnVerHorarioActionPerformed
    {//GEN-HEADEREND:event_btnVerHorarioActionPerformed
        VtnConsultaHorario1 vch= new VtnConsultaHorario1();
        vch.setVisible(true);
    }//GEN-LAST:event_btnVerHorarioActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(VtnPuntoDeVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(VtnPuntoDeVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(VtnPuntoDeVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(VtnPuntoDeVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new VtnPuntoDeVenta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCatalogo;
    private javax.swing.JButton btnCompraBoleto;
    private javax.swing.JButton btnVerHorario;
    private javax.swing.JLabel etAdmin;
    private javax.swing.JLabel etBtnAdmin;
    private javax.swing.JLabel etBtnAdmin1;
    private javax.swing.JLabel etBtnBoleteria;
    private javax.swing.JLabel etFondo;
    private javax.swing.JLabel etSeleccione;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
