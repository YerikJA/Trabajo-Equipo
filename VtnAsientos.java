/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edd;

import cjb.ci.CtrlInterfaz;
import cjb.ci.Mensajes;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;

/**
 *
 * @author Julio Cesar
 */
public class VtnAsientos extends javax.swing.JFrame
{

    Sala salaAux = null;
    Pelicula peliAux = null;

    DetallePelicula aux = null;

    int seleccion = 0;
    public static double compra;
    public static double rec;

//    int filas = 9;
//    int columnas = 9;
    int largoBoton = 40;
    int anchoBoton = 50;
    int ejeX;
    int ejeY;
    public int arr[][] = null;

    public JToggleButton JTBotones[][] = null;

    public VtnAsientos()
    {
        initComponents();
        setLocationRelativeTo(null);
        inicializarControles();
        llenarComboBox();
//        botones();
        CtrlInterfaz.habilita(false, complejoC, salaC, peliculaC, aceptarBtn, horarioC);

//        iniciarMatriz();
        pnlBotones.setVisible(true);
        ciudadC.requestFocus();

    }

    private void inicializarControles()
    {
        CtrlInterfaz.habilita(false, complejoC, salaC, peliculaC, aceptarBtn);

    }

    public void llenarComboBox()
    {

        String arrCiudades[] = new String[1];
        arrCiudades = Manipula.despX(VtnP.r, arrCiudades, 0);
        ciudadC.removeAllItems();

        if (arrCiudades != null && arrCiudades.length > 0 && arrCiudades[0] != null)
        {
            for (String c : arrCiudades)
            {
                ciudadC.addItem(c);
            }
            ciudadC.setEnabled(true);
            CtrlInterfaz.habilita(true, complejoC);
        } else
        {
            ciudadC.setEnabled(false);
            Mensajes.error(this, "No hay ciudades registradas");
        }
    }

    public void iniciarMatriz()
    {
        arr = aux.getDistribucion();
        JTBotones = new JToggleButton[arr.length][];
        for (int i = 0; i < JTBotones.length; i++)
        {
            JTBotones[i] = new JToggleButton[arr[i].length];
        }
    }

    public void botones()
    {
        Font fuenteLetra = new Font("Arial", Font.BOLD, 8);

        ejeY = 0;
        int incrementoY = (JTBotones.length == 1) ? 0 : (600 - (JTBotones.length * anchoBoton)) / (JTBotones.length - 1);
        for (int i = 0; i < JTBotones.length; i++)
        {

            ejeX = (600 - (JTBotones[i].length * largoBoton) - ((JTBotones[i].length - 1) * 10)) / 2;
            for (int j = 0; j < JTBotones[i].length; j++)
            {
                ImageIcon icono = new ImageIcon(new ImageIcon(getClass().getResource("/iconos/eliminar.png")).getImage().getScaledInstance(30, 30, 0));
                JTBotones[i][j] = new JToggleButton();
                JTBotones[i][j].setBounds(ejeX, ejeY, largoBoton, anchoBoton);
                JTBotones[i][j].setText((char) (i + 65) + String.valueOf(j + 1));
                JTBotones[i][j].setFont(fuenteLetra);
                JTBotones[i][j].setBackground(new Color(76, 175, 80));
                if (arr[i][j] == 1)
                {
                    JTBotones[i][j].setText(null);
                    JTBotones[i][j].setIcon(icono);
                    JTBotones[i][j].setBackground(new Color(211, 47, 47));
                    JTBotones[i][j].setDisabledIcon(icono);
                    JTBotones[i][j].setEnabled(false);
                }
                AccionBotones accion = new AccionBotones();
                JTBotones[i][j].addActionListener(accion);
                pnlBotones.add(JTBotones[i][j]);
                ejeX += largoBoton + 10;

            }

            ejeY += incrementoY + anchoBoton;
        }
    }

    public class AccionBotones implements ActionListener
    {

        @Override
        public void actionPerformed(ActionEvent e)
        {
            for (int i = 0; i < JTBotones.length; i++)
            {
                for (int j = 0; j < JTBotones[i].length; j++)
                {
                    if (e.getSource().equals(JTBotones[i][j]))
                    {
                        if (JTBotones[i][j].isSelected())
                        {
                            JTBotones[i][j].setBackground(new Color(245, 197, 66));
                            seleccion++;
                            if (arr[i][j] == 1)
                            {
                                ImageIcon icono = new ImageIcon(new ImageIcon(getClass().getResource("/iconos/eliminar.png")).getImage().getScaledInstance(30, 30, 0));

                                JTBotones[i][j].setIcon(icono);
                                JTBotones[i][j].setDisabledIcon(icono);
                                JTBotones[i][j].setEnabled(false);
                            }
                        } else
                        {
                            JTBotones[i][j].setBackground(new Color(76, 175, 80));
                            seleccion--;
                        }
                    }
                }
            }
        }

    }

    public void activarVista(JPanel pnl)
    {
        pnlAgregaAsientos.setVisible(false);
        pnlAgregaAsientos.setEnabled(false);

        pnlUbicaSala.setVisible(false);
        pnlUbicaSala.setEnabled(false);
        pnl.setVisible(true);
        pnl.setEnabled(true);
    }

    /**
     * Creates new form VtnAsientos
     */
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        jOptionPane1 = new javax.swing.JOptionPane();
        pnlPrincipal = new javax.swing.JPanel();
        pnlUbicaSala = new javax.swing.JPanel();
        aceptarBtn = new javax.swing.JButton();
        pnlS = new javax.swing.JPanel();
        horarioC = new javax.swing.JComboBox<>();
        peliculaC = new javax.swing.JComboBox<>();
        complejoC = new javax.swing.JComboBox<>();
        salaC = new javax.swing.JComboBox<>();
        ciudadC = new javax.swing.JComboBox<>();
        etnum1 = new javax.swing.JLabel();
        etnum2 = new javax.swing.JLabel();
        etnum4 = new javax.swing.JLabel();
        etnum5 = new javax.swing.JLabel();
        etnum3 = new javax.swing.JLabel();
        etTitulo1 = new javax.swing.JLabel();
        etTitulo2 = new javax.swing.JLabel();
        etRuta2 = new javax.swing.JLabel();
        etRuta = new javax.swing.JLabel();
        etSeleccione = new javax.swing.JLabel();
        etFondo = new javax.swing.JLabel();
        pnlAgregaAsientos = new javax.swing.JPanel();
        pnlBotones = new javax.swing.JPanel();
        btnPresupuesto1 = new javax.swing.JButton();
        btnComprar = new javax.swing.JButton();
        btnCancela = new javax.swing.JButton();
        etTitulo3 = new javax.swing.JLabel();
        etTitulo4 = new javax.swing.JLabel();
        etRuta3 = new javax.swing.JLabel();
        etRuta1 = new javax.swing.JLabel();
        pnlResumen = new javax.swing.JPanel();
        etqNumAsientos = new javax.swing.JLabel();
        numAsientos = new javax.swing.JTextField();
        etqCosoto = new javax.swing.JLabel();
        total = new javax.swing.JTextField();
        etqCosoto1 = new javax.swing.JLabel();
        etqCosoto2 = new javax.swing.JLabel();
        etqCosoto3 = new javax.swing.JLabel();
        txtPelicula = new javax.swing.JTextField();
        txtSala = new javax.swing.JTextField();
        precioUni = new javax.swing.JTextField();
        etTitulo5 = new javax.swing.JLabel();
        etFondoGris1 = new javax.swing.JLabel();
        etFondoGris2 = new javax.swing.JLabel();
        etTitulo6 = new javax.swing.JLabel();
        etFondo1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter()
        {
            public void windowClosing(java.awt.event.WindowEvent evt)
            {
                formWindowClosing(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt)
            {
                formWindowOpened(evt);
            }
        });

        pnlPrincipal.setMaximumSize(new java.awt.Dimension(1400, 710));
        pnlPrincipal.setMinimumSize(new java.awt.Dimension(1400, 700));
        pnlPrincipal.setPreferredSize(new java.awt.Dimension(1400, 710));

        pnlUbicaSala.setBackground(new java.awt.Color(26, 26, 26));
        pnlUbicaSala.setMaximumSize(new java.awt.Dimension(1400, 710));
        pnlUbicaSala.setMinimumSize(new java.awt.Dimension(1400, 710));
        pnlUbicaSala.setPreferredSize(new java.awt.Dimension(1400, 710));
        pnlUbicaSala.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        aceptarBtn.setBackground(new java.awt.Color(245, 197, 66));
        aceptarBtn.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        aceptarBtn.setForeground(new java.awt.Color(33, 33, 33));
        aceptarBtn.setText("ACEPTAR");
        aceptarBtn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, new java.awt.Color(255, 255, 0), null, null));
        aceptarBtn.setEnabled(false);
        aceptarBtn.setPreferredSize(new java.awt.Dimension(130, 40));
        aceptarBtn.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                aceptarBtnActionPerformed(evt);
            }
        });
        aceptarBtn.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                aceptarBtnKeyPressed(evt);
            }
        });
        pnlUbicaSala.add(aceptarBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 550, 270, -1));

        pnlS.setBackground(new java.awt.Color(30, 30, 30));
        pnlS.setPreferredSize(new java.awt.Dimension(470, 645));

        horarioC.setBackground(new java.awt.Color(30, 30, 30));
        horarioC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        horarioC.setForeground(new java.awt.Color(224, 224, 224));
        horarioC.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        horarioC.setPreferredSize(new java.awt.Dimension(80, 30));
        horarioC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                horarioCActionPerformed(evt);
            }
        });
        horarioC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                horarioCKeyPressed(evt);
            }
        });

        peliculaC.setBackground(new java.awt.Color(30, 30, 30));
        peliculaC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        peliculaC.setForeground(new java.awt.Color(224, 224, 224));
        peliculaC.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        peliculaC.setPreferredSize(new java.awt.Dimension(80, 30));
        peliculaC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                peliculaCActionPerformed(evt);
            }
        });
        peliculaC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                peliculaCKeyPressed(evt);
            }
        });

        complejoC.setBackground(new java.awt.Color(30, 30, 30));
        complejoC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        complejoC.setForeground(new java.awt.Color(224, 224, 224));
        complejoC.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        complejoC.setPreferredSize(new java.awt.Dimension(80, 30));
        complejoC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                complejoCActionPerformed(evt);
            }
        });
        complejoC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                complejoCKeyPressed(evt);
            }
        });

        salaC.setBackground(new java.awt.Color(30, 30, 30));
        salaC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        salaC.setForeground(new java.awt.Color(224, 224, 224));
        salaC.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        salaC.setPreferredSize(new java.awt.Dimension(80, 30));
        salaC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                salaCActionPerformed(evt);
            }
        });
        salaC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                salaCKeyPressed(evt);
            }
        });

        ciudadC.setBackground(new java.awt.Color(30, 30, 30));
        ciudadC.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        ciudadC.setForeground(new java.awt.Color(224, 224, 224));
        ciudadC.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        ciudadC.setPreferredSize(new java.awt.Dimension(80, 30));
        ciudadC.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                ciudadCActionPerformed(evt);
            }
        });
        ciudadC.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                ciudadCKeyPressed(evt);
            }
        });

        etnum1.setBackground(new java.awt.Color(255, 255, 255));
        etnum1.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etnum1.setForeground(new java.awt.Color(224, 224, 224));
        etnum1.setText("Película");

        etnum2.setBackground(new java.awt.Color(255, 255, 255));
        etnum2.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etnum2.setForeground(new java.awt.Color(224, 224, 224));
        etnum2.setText("Horario");

        etnum4.setBackground(new java.awt.Color(255, 255, 255));
        etnum4.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etnum4.setForeground(new java.awt.Color(224, 224, 224));
        etnum4.setText("Ciudad");

        etnum5.setBackground(new java.awt.Color(255, 255, 255));
        etnum5.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etnum5.setForeground(new java.awt.Color(224, 224, 224));
        etnum5.setText("Sala");

        etnum3.setBackground(new java.awt.Color(255, 255, 255));
        etnum3.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etnum3.setForeground(new java.awt.Color(224, 224, 224));
        etnum3.setText("Complejos");

        javax.swing.GroupLayout pnlSLayout = new javax.swing.GroupLayout(pnlS);
        pnlS.setLayout(pnlSLayout);
        pnlSLayout.setHorizontalGroup(
            pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlSLayout.createSequentialGroup()
                        .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(etnum2)
                            .addComponent(etnum1))
                        .addGap(140, 140, 140)
                        .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(peliculaC, 0, 219, Short.MAX_VALUE)
                            .addComponent(horarioC, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnlSLayout.createSequentialGroup()
                        .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(etnum5)
                            .addComponent(etnum3)
                            .addComponent(etnum4, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(115, 115, 115)
                        .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(complejoC, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(salaC, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ciudadC, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(15, 15, 15))
        );
        pnlSLayout.setVerticalGroup(
            pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(etnum4)
                    .addComponent(ciudadC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(etnum3)
                    .addComponent(complejoC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(salaC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etnum5))
                .addGap(27, 27, 27)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(peliculaC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etnum1))
                .addGap(42, 42, 42)
                .addGroup(pnlSLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(horarioC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etnum2))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pnlUbicaSala.add(pnlS, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 150, -1, 350));

        etTitulo1.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo1.setFont(new java.awt.Font("SansSerif", 3, 36)); // NOI18N
        etTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo1.setText("Cinema");
        pnlUbicaSala.add(etTitulo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 10, 160, -1));

        etTitulo2.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo2.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        etTitulo2.setForeground(new java.awt.Color(245, 197, 66));
        etTitulo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo2.setText("Prime");
        pnlUbicaSala.add(etTitulo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 160, -1));

        etRuta2.setBackground(new java.awt.Color(255, 255, 255));
        etRuta2.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta2.setForeground(new java.awt.Color(255, 255, 255));
        etRuta2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        etRuta2.setText("Punto de venta");
        pnlUbicaSala.add(etRuta2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 150, -1));

        etRuta.setBackground(new java.awt.Color(255, 255, 255));
        etRuta.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta.setForeground(new java.awt.Color(245, 197, 66));
        etRuta.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etRuta.setText("> Selección");
        pnlUbicaSala.add(etRuta, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 60, 150, -1));

        etSeleccione.setBackground(new java.awt.Color(255, 255, 255));
        etSeleccione.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        etSeleccione.setForeground(new java.awt.Color(255, 255, 255));
        etSeleccione.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etSeleccione.setText("¡UBICA TU PELÍCULA!");
        pnlUbicaSala.add(etSeleccione, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 90, 460, -1));

        etFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Fondo - copia.jpg"))); // NOI18N
        pnlUbicaSala.add(etFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 1390, 710));

        pnlAgregaAsientos.setBackground(new java.awt.Color(26, 26, 26));
        pnlAgregaAsientos.setMaximumSize(new java.awt.Dimension(1700, 710));
        pnlAgregaAsientos.setMinimumSize(new java.awt.Dimension(1400, 710));
        pnlAgregaAsientos.setPreferredSize(new java.awt.Dimension(1400, 710));
        pnlAgregaAsientos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlBotones.setBackground(new java.awt.Color(0, 0, 0));
        pnlBotones.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(30, 30, 30), 5, true));
        pnlBotones.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pnlBotones.addContainerListener(new java.awt.event.ContainerAdapter()
        {
            public void componentAdded(java.awt.event.ContainerEvent evt)
            {
                pnlBotonesComponentAdded(evt);
            }
        });

        javax.swing.GroupLayout pnlBotonesLayout = new javax.swing.GroupLayout(pnlBotones);
        pnlBotones.setLayout(pnlBotonesLayout);
        pnlBotonesLayout.setHorizontalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlBotonesLayout.setVerticalGroup(
            pnlBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 598, Short.MAX_VALUE)
        );

        pnlAgregaAsientos.add(pnlBotones, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 600, -1));

        btnPresupuesto1.setBackground(new java.awt.Color(128, 0, 0));
        btnPresupuesto1.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btnPresupuesto1.setForeground(new java.awt.Color(255, 215, 0));
        btnPresupuesto1.setText("Calcular Total");
        btnPresupuesto1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 215, 0), 3, true));
        btnPresupuesto1.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnPresupuesto1ActionPerformed(evt);
            }
        });
        pnlAgregaAsientos.add(btnPresupuesto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 550, 134, -1));

        btnComprar.setBackground(new java.awt.Color(245, 197, 66));
        btnComprar.setFont(new java.awt.Font("Verdana", 3, 20)); // NOI18N
        btnComprar.setForeground(new java.awt.Color(33, 33, 33));
        btnComprar.setText("CONFIRMAR COMPRA");
        btnComprar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 215, 0), 4, true));
        btnComprar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnComprarActionPerformed(evt);
            }
        });
        pnlAgregaAsientos.add(btnComprar, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 620, 460, 39));

        btnCancela.setBackground(new java.awt.Color(36, 42, 56));
        btnCancela.setFont(new java.awt.Font("Serif", 1, 14)); // NOI18N
        btnCancela.setForeground(new java.awt.Color(240, 240, 240));
        btnCancela.setText("Cancelar compra");
        btnCancela.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(79, 79, 79), 3, true));
        btnCancela.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancela.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnCancelaActionPerformed(evt);
            }
        });
        pnlAgregaAsientos.add(btnCancela, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 550, 134, -1));

        etTitulo3.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo3.setFont(new java.awt.Font("SansSerif", 3, 20)); // NOI18N
        etTitulo3.setForeground(new java.awt.Color(224, 224, 224));
        etTitulo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo3.setText("PANTALLA");
        pnlAgregaAsientos.add(etTitulo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 470, -1));

        etTitulo4.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo4.setFont(new java.awt.Font("SansSerif", 0, 36)); // NOI18N
        etTitulo4.setForeground(new java.awt.Color(245, 197, 66));
        etTitulo4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo4.setText("Prime");
        pnlAgregaAsientos.add(etTitulo4, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 160, -1));

        etRuta3.setBackground(new java.awt.Color(255, 255, 255));
        etRuta3.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta3.setForeground(new java.awt.Color(255, 255, 255));
        etRuta3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        etRuta3.setText("Punto de venta > Selección");
        pnlAgregaAsientos.add(etRuta3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 270, -1));

        etRuta1.setBackground(new java.awt.Color(255, 255, 255));
        etRuta1.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        etRuta1.setForeground(new java.awt.Color(245, 197, 66));
        etRuta1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etRuta1.setText("> Compra de boleto");
        pnlAgregaAsientos.add(etRuta1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, 200, -1));

        pnlResumen.setBackground(new java.awt.Color(30, 30, 30));

        etqNumAsientos.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        etqNumAsientos.setForeground(new java.awt.Color(242, 242, 242));
        etqNumAsientos.setText("Número de Asientos");

        numAsientos.setBackground(new java.awt.Color(30, 30, 30));
        numAsientos.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        numAsientos.setForeground(new java.awt.Color(224, 224, 224));
        numAsientos.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        numAsientos.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        numAsientos.setEnabled(false);
        numAsientos.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                numAsientosActionPerformed(evt);
            }
        });

        etqCosoto.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        etqCosoto.setForeground(new java.awt.Color(242, 242, 242));
        etqCosoto.setText("Precio Unitario");

        total.setBackground(new java.awt.Color(30, 30, 30));
        total.setFont(new java.awt.Font("Verdana", 3, 24)); // NOI18N
        total.setForeground(new java.awt.Color(224, 224, 224));
        total.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        total.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        total.setEnabled(false);
        total.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                totalActionPerformed(evt);
            }
        });

        etqCosoto1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        etqCosoto1.setForeground(new java.awt.Color(242, 242, 242));
        etqCosoto1.setText("TOTAL:");

        etqCosoto2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        etqCosoto2.setForeground(new java.awt.Color(242, 242, 242));
        etqCosoto2.setText("Película:");

        etqCosoto3.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        etqCosoto3.setForeground(new java.awt.Color(242, 242, 242));
        etqCosoto3.setText("Sala:");

        txtPelicula.setBackground(new java.awt.Color(30, 30, 30));
        txtPelicula.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        txtPelicula.setForeground(new java.awt.Color(224, 224, 224));
        txtPelicula.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtPelicula.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        txtPelicula.setEnabled(false);

        txtSala.setBackground(new java.awt.Color(30, 30, 30));
        txtSala.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        txtSala.setForeground(new java.awt.Color(224, 224, 224));
        txtSala.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtSala.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        txtSala.setEnabled(false);

        precioUni.setBackground(new java.awt.Color(30, 30, 30));
        precioUni.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        precioUni.setForeground(new java.awt.Color(224, 224, 224));
        precioUni.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        precioUni.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(79, 79, 79)));
        precioUni.setEnabled(false);
        precioUni.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                precioUniActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlResumenLayout = new javax.swing.GroupLayout(pnlResumen);
        pnlResumen.setLayout(pnlResumenLayout);
        pnlResumenLayout.setHorizontalGroup(
            pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResumenLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlResumenLayout.createSequentialGroup()
                        .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(etqCosoto, javax.swing.GroupLayout.DEFAULT_SIZE, 184, Short.MAX_VALUE)
                            .addComponent(etqCosoto2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(etqCosoto1, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etqCosoto3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlResumenLayout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addComponent(precioUni))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlResumenLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtSala, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                        .addComponent(txtPelicula))
                                    .addComponent(total, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(pnlResumenLayout.createSequentialGroup()
                        .addComponent(etqNumAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(numAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(22, 22, 22))
        );
        pnlResumenLayout.setVerticalGroup(
            pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResumenLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(etqCosoto2)
                    .addComponent(txtPelicula, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(etqCosoto3)
                    .addComponent(txtSala, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(precioUni, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etqCosoto))
                .addGap(26, 26, 26)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(etqNumAsientos)
                    .addComponent(numAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(69, 69, 69)
                .addGroup(pnlResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(total, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(etqCosoto1))
                .addGap(16, 16, 16))
        );

        pnlAgregaAsientos.add(pnlResumen, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 150, 460, 370));

        etTitulo5.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo5.setFont(new java.awt.Font("SansSerif", 3, 36)); // NOI18N
        etTitulo5.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo5.setText("Cinema");
        pnlAgregaAsientos.add(etTitulo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 10, 160, -1));

        etFondoGris1.setBackground(new java.awt.Color(255, 204, 0));
        etFondoGris1.setForeground(new java.awt.Color(255, 255, 255));
        etFondoGris1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etFondoGris1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/FondoGris.png"))); // NOI18N
        etFondoGris1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pnlAgregaAsientos.add(etFondoGris1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 50, 250, 30));

        etFondoGris2.setBackground(new java.awt.Color(255, 204, 0));
        etFondoGris2.setForeground(new java.awt.Color(255, 255, 255));
        etFondoGris2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        etFondoGris2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/FondoGris.png"))); // NOI18N
        etFondoGris2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pnlAgregaAsientos.add(etFondoGris2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 250, 30));

        etTitulo6.setBackground(new java.awt.Color(255, 255, 255));
        etTitulo6.setFont(new java.awt.Font("SansSerif", 3, 24)); // NOI18N
        etTitulo6.setForeground(new java.awt.Color(255, 255, 255));
        etTitulo6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etTitulo6.setText("Resumen de la compra");
        pnlAgregaAsientos.add(etTitulo6, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 110, 460, -1));

        etFondo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Fondo - copia.jpg"))); // NOI18N
        pnlAgregaAsientos.add(etFondo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1420, 670));

        javax.swing.GroupLayout pnlPrincipalLayout = new javax.swing.GroupLayout(pnlPrincipal);
        pnlPrincipal.setLayout(pnlPrincipalLayout);
        pnlPrincipalLayout.setHorizontalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrincipalLayout.createSequentialGroup()
                .addComponent(pnlUbicaSala, javax.swing.GroupLayout.PREFERRED_SIZE, 1379, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlPrincipalLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(pnlAgregaAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        pnlPrincipalLayout.setVerticalGroup(
            pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrincipalLayout.createSequentialGroup()
                .addComponent(pnlUbicaSala, javax.swing.GroupLayout.DEFAULT_SIZE, 721, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(pnlPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPrincipalLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlAgregaAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(11, 11, 11)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 1379, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 719, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pnlBotonesComponentAdded(java.awt.event.ContainerEvent evt)//GEN-FIRST:event_pnlBotonesComponentAdded
    {//GEN-HEADEREND:event_pnlBotonesComponentAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_pnlBotonesComponentAdded

    private void formWindowOpened(java.awt.event.WindowEvent evt)//GEN-FIRST:event_formWindowOpened
    {//GEN-HEADEREND:event_formWindowOpened
        activarVista(pnlUbicaSala);
    }//GEN-LAST:event_formWindowOpened

    private void aceptarBtnActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_aceptarBtnActionPerformed
    {//GEN-HEADEREND:event_aceptarBtnActionPerformed

        if (peliculaC.getSelectedItem() != null && !String.valueOf(peliculaC.getSelectedItem()).isEmpty())
        {
            String[] ruta =
            {
                String.valueOf(ciudadC.getSelectedItem()),
                String.valueOf(complejoC.getSelectedItem()),
                String.valueOf(salaC.getSelectedItem()),
                String.valueOf(peliculaC.getSelectedItem())
            };
            String[] rutaS =

            {
                String.valueOf(ciudadC.getSelectedItem()),
                String.valueOf(complejoC.getSelectedItem()),
                String.valueOf(salaC.getSelectedItem())
            };
            Object objSala = Manipula.buscaMultinivel(VtnP.r, rutaS, 0);
            Object obj = Manipula.buscaMultinivel(VtnP.r, ruta, 0);
            if (objSala instanceof Sala salas)
            {
                salaAux = (Sala) objSala;
            } else
            {
                Mensajes.error(this, "La sala no fue correcta");
            }
            if (obj instanceof Pelicula pelicula)
            {
                peliAux = (Pelicula) obj;
                if (pelicula.getDetalleP() != null && !pelicula.getDetalleP().isEmpty())
                {

                    for (int i = 0; i < pelicula.getDetalleP().size(); i++)
                    {
                        if (i == horarioC.getSelectedIndex())
                        {
                            System.out.println(horarioC.getSelectedIndex());
                            System.out.println(i);
                            aux = pelicula.getDetalleP().get(i);

                        }

                    }

                    iniciarMatriz();
                    botones();

                    activarVista(pnlAgregaAsientos);
//                    }

                } else
                {
                    Mensajes.error(this, "La película seleccionada no tiene detalles de horarios definidos.");
                }
            }
        }

    }//GEN-LAST:event_aceptarBtnActionPerformed

    private void btnPresupuesto1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnPresupuesto1ActionPerformed
    {//GEN-HEADEREND:event_btnPresupuesto1ActionPerformed
        txtPelicula.setText(peliAux.getNom());
        txtSala.setText(String.valueOf(salaAux.getNum()));
        precioUni.setText(String.valueOf(salaAux.getPrecio()));
        numAsientos.setText(String.valueOf(seleccion));
        total.setText(String.valueOf(seleccion * salaAux.getPrecio()));
    }//GEN-LAST:event_btnPresupuesto1ActionPerformed

    private void btnCancelaActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnCancelaActionPerformed
    {//GEN-HEADEREND:event_btnCancelaActionPerformed
        for (int i = 0; i < JTBotones.length; i++)
        {
            for (int j = 0; j < JTBotones[i].length; j++)
            {

                if (JTBotones[i][j].isSelected())
                {
                    JTBotones[i][j].setBackground(new Color(76, 175, 80));
                    JTBotones[i][j].setSelected(false);

                }
            }
        }
        seleccion = 0;
        txtPelicula.setText("");
        txtSala.setText("");
        precioUni.setText("");
        total.setText("");
        numAsientos.setText("");
    }//GEN-LAST:event_btnCancelaActionPerformed

    private void btnComprarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnComprarActionPerformed
    {//GEN-HEADEREND:event_btnComprarActionPerformed
        for (int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                if (JTBotones[i][j].isSelected())
                {
                    arr[i][j] = 1;
                    JTBotones[i][j].setSelected(false);
                    JTBotones[i][j].setText(null);

                    ImageIcon icono = new ImageIcon(new ImageIcon(getClass().getResource("/iconos/eliminar.png")).getImage().getScaledInstance(30, 30, 0));

                    JTBotones[i][j].setIcon(icono);
                    JTBotones[i][j].setDisabledIcon(icono);
                    JTBotones[i][j].setEnabled(false);
                    compra = seleccion * salaAux.getPrecio();

                }

            }
        }
        if (peliculaC.getSelectedItem() != null && !String.valueOf(peliculaC.getSelectedItem()).isEmpty())
        {
            String[] ruta =
            {
                String.valueOf(ciudadC.getSelectedItem()),
                String.valueOf(complejoC.getSelectedItem()),
                String.valueOf(salaC.getSelectedItem()),
                String.valueOf(peliculaC.getSelectedItem())
            };
            Object obj = Manipula.buscaMultinivel(VtnP.r, ruta, 0);

            if (obj instanceof Pelicula pelicula)
            {
                if (pelicula.getDetalleP() != null && !pelicula.getDetalleP().isEmpty())
                {
                    for (int i = 0; i < pelicula.getDetalleP().size(); i++)
                    {
                        DetallePelicula dp = pelicula.getDetalleP().get(i);
                        if (i == horarioC.getSelectedIndex())
                        {
                            System.out.println("FIN DEL PROCESO " + i);
                            dp.setDistribucion(arr);
                            double nuevaRecaudacionTotal = salaAux.getRecaudacion() + compra;
                            salaAux.setRecaudacion(nuevaRecaudacionTotal);
                        }

                    }

                } else
                {
                    Mensajes.error(this, "La película seleccionada no tiene detalles de horarios definidos.");
                }
            }
        }
        btnCancelaActionPerformed(null);
//        botones();
    }//GEN-LAST:event_btnComprarActionPerformed

    private void ciudadCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_ciudadCActionPerformed
    {//GEN-HEADEREND:event_ciudadCActionPerformed
        complejoC.removeAllItems();
        salaC.removeAllItems();
        peliculaC.removeAllItems();
        horarioC.removeAllItems();
        CtrlInterfaz.habilita(false, complejoC, salaC, peliculaC, aceptarBtn);

        if (ciudadC.getSelectedItem() != null)
        {
            String c = String.valueOf(ciudadC.getSelectedItem());
            String arr[] = new String[2];
            arr[0] = c;

            arr = Manipula.despX(VtnP.r, arr, 0);

            if (arr != null)
            {
                for (String item : arr)
                {
                    complejoC.addItem(item);
                }
            }

            if (complejoC.getItemCount() > 0)
            {
                CtrlInterfaz.habilita(true, complejoC);
            } else
            {
                CtrlInterfaz.habilita(false, complejoC);
            }
        }
    }//GEN-LAST:event_ciudadCActionPerformed

    private void complejoCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_complejoCActionPerformed
    {//GEN-HEADEREND:event_complejoCActionPerformed
        salaC.removeAllItems();
        peliculaC.removeAllItems();
        horarioC.removeAllItems();
        CtrlInterfaz.habilita(false, salaC, peliculaC, aceptarBtn);

        if (complejoC.getSelectedItem() != null)
        {
            String x1 = String.valueOf(ciudadC.getSelectedItem());
            String x2 = String.valueOf(complejoC.getSelectedItem());
            String arr[] = new String[3];
            arr[0] = x1;
            arr[1] = x2;

            arr = Manipula.despX(VtnP.r, arr, 0);

            if (arr != null)
            {
                for (String item : arr)
                {
                    salaC.addItem(item);
                }
            }

            if (salaC.getItemCount() > 0)
            {
                if (complejoC.isEnabled() == true)
                {
                    CtrlInterfaz.habilita(true, salaC);
                    CtrlInterfaz.cambia(salaC);
                }

            }
        }
    }//GEN-LAST:event_complejoCActionPerformed

    private void salaCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_salaCActionPerformed
    {//GEN-HEADEREND:event_salaCActionPerformed
        peliculaC.removeAllItems();
        horarioC.removeAllItems();
        CtrlInterfaz.habilita(false, peliculaC, aceptarBtn);

        if (salaC.getSelectedItem() != null)
        {
            String x1 = String.valueOf(ciudadC.getSelectedItem());
            String x2 = String.valueOf(complejoC.getSelectedItem());
            String x3 = String.valueOf(salaC.getSelectedItem());
            String arr[] = new String[4];
            arr[0] = x1;
            arr[1] = x2;
            arr[2] = x3;

            arr = Manipula.despX(VtnP.r, arr, 0);

            if (arr != null)
            {
                for (String item : arr)
                {
                    peliculaC.addItem(item);
                }
            }

            if (peliculaC.getItemCount() > 0)
            {
                if (salaC.isEnabled())
                {
                    CtrlInterfaz.habilita(true, peliculaC);
                    CtrlInterfaz.cambia(peliculaC);
                }

            }

        }
    }//GEN-LAST:event_salaCActionPerformed

    private void peliculaCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_peliculaCActionPerformed
    {//GEN-HEADEREND:event_peliculaCActionPerformed
        horarioC.removeAllItems();
        CtrlInterfaz.habilita(false, aceptarBtn, horarioC);

        if (peliculaC.getSelectedItem() != null && !String.valueOf(peliculaC.getSelectedItem()).isEmpty())
        {
            String[] ruta =
            {
                String.valueOf(ciudadC.getSelectedItem()),
                String.valueOf(complejoC.getSelectedItem()),
                String.valueOf(salaC.getSelectedItem()),
                String.valueOf(peliculaC.getSelectedItem())
            };

            Object obj = Manipula.buscaMultinivel(VtnP.r, ruta, 0);

            if (obj instanceof Pelicula pelicula)
            {
                if (pelicula.getDetalleP() != null && !pelicula.getDetalleP().isEmpty())
                {

                    for (DetallePelicula dp : pelicula.getDetalleP())
                    {
//
                        String item = dp.getHorario() + " (" + dp.getFecha().toGMTString().substring(0, 11) + ")";
                        horarioC.addItem(item);
                    }

                    if (peliculaC.isEnabled())
                    {
                        CtrlInterfaz.habilita(true, horarioC);
                        CtrlInterfaz.cambia(horarioC);
                    }

                } else
                {
                    Mensajes.error(this, "La película seleccionada no tiene detalles de horarios definidos.");
                }
            }
        }

    }//GEN-LAST:event_peliculaCActionPerformed

    private void horarioCActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_horarioCActionPerformed
    {//GEN-HEADEREND:event_horarioCActionPerformed
        if (horarioC.getSelectedItem() != null)
        {
            if (horarioC.isEnabled())
            {
                CtrlInterfaz.habilita(true, aceptarBtn);
                CtrlInterfaz.cambia(aceptarBtn);
            }

        }
    }//GEN-LAST:event_horarioCActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt)//GEN-FIRST:event_formWindowClosing
    {//GEN-HEADEREND:event_formWindowClosing
//        if (peliculaC.getSelectedItem() != null && !String.valueOf(peliculaC.getSelectedItem()).isEmpty())
//        {
//            String[] ruta =
//            {
//                String.valueOf(ciudadC.getSelectedItem()),
//                String.valueOf(complejoC.getSelectedItem()),
//                String.valueOf(salaC.getSelectedItem()),
//                String.valueOf(peliculaC.getSelectedItem())
//            };
//            Object obj = Manipula.buscaMultinivel(VtnP.r, ruta, 0);
//
//            if (obj instanceof Pelicula pelicula)
//            {
//                if (pelicula.getDetalleP() != null && !pelicula.getDetalleP().isEmpty())
//                {
//                    int i=0;
//
//                    for (DetallePelicula dp : pelicula.getDetalleP())
//                    {
//
//                        if (i==horarioC.getSelectedIndex())
//                        {
//                            System.out.println("FIN DEL PROCESO"+i);
//                            dp.setDistribucion(arr);
////                            dp = aux;
//                            rec+=salaAux.getRecaudacion()+compra;
//                            salaAux.setRecaudacion(rec);
//                        }
//                        i++;
//                    }
//
//                } else
//                {
//                    Mensajes.error(this, "La película seleccionada no tiene detalles de horarios definidos.");
//                }
//            }
//        }
    }//GEN-LAST:event_formWindowClosing

    private void ciudadCKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_ciudadCKeyPressed
    {//GEN-HEADEREND:event_ciudadCKeyPressed
        CtrlInterfaz.cambia(complejoC);
    }//GEN-LAST:event_ciudadCKeyPressed

    private void salaCKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_salaCKeyPressed
    {//GEN-HEADEREND:event_salaCKeyPressed
        CtrlInterfaz.cambia(peliculaC);
    }//GEN-LAST:event_salaCKeyPressed

    private void peliculaCKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_peliculaCKeyPressed
    {//GEN-HEADEREND:event_peliculaCKeyPressed
        CtrlInterfaz.cambia(horarioC);
    }//GEN-LAST:event_peliculaCKeyPressed

    private void horarioCKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_horarioCKeyPressed
    {//GEN-HEADEREND:event_horarioCKeyPressed
        CtrlInterfaz.cambia(aceptarBtn);
    }//GEN-LAST:event_horarioCKeyPressed

    private void aceptarBtnKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_aceptarBtnKeyPressed
    {//GEN-HEADEREND:event_aceptarBtnKeyPressed
        aceptarBtnActionPerformed(null);
    }//GEN-LAST:event_aceptarBtnKeyPressed

    private void complejoCKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_complejoCKeyPressed
    {//GEN-HEADEREND:event_complejoCKeyPressed
        CtrlInterfaz.cambia(salaC);
    }//GEN-LAST:event_complejoCKeyPressed

    private void totalActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_totalActionPerformed
    {//GEN-HEADEREND:event_totalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalActionPerformed

    private void numAsientosActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_numAsientosActionPerformed
    {//GEN-HEADEREND:event_numAsientosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_numAsientosActionPerformed

    private void precioUniActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_precioUniActionPerformed
    {//GEN-HEADEREND:event_precioUniActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_precioUniActionPerformed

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
            java.util.logging.Logger.getLogger(VtnAsientos.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(VtnAsientos.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(VtnAsientos.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(VtnAsientos.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new VtnAsientos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aceptarBtn;
    private javax.swing.JButton btnCancela;
    private javax.swing.JButton btnComprar;
    private javax.swing.JButton btnPresupuesto1;
    private javax.swing.JComboBox<String> ciudadC;
    private javax.swing.JComboBox<String> complejoC;
    private javax.swing.JLabel etFondo;
    private javax.swing.JLabel etFondo1;
    private javax.swing.JLabel etFondoGris1;
    private javax.swing.JLabel etFondoGris2;
    private javax.swing.JLabel etRuta;
    private javax.swing.JLabel etRuta1;
    private javax.swing.JLabel etRuta2;
    private javax.swing.JLabel etRuta3;
    private javax.swing.JLabel etSeleccione;
    private javax.swing.JLabel etTitulo1;
    private javax.swing.JLabel etTitulo2;
    private javax.swing.JLabel etTitulo3;
    private javax.swing.JLabel etTitulo4;
    private javax.swing.JLabel etTitulo5;
    private javax.swing.JLabel etTitulo6;
    private javax.swing.JLabel etnum1;
    private javax.swing.JLabel etnum2;
    private javax.swing.JLabel etnum3;
    private javax.swing.JLabel etnum4;
    private javax.swing.JLabel etnum5;
    private javax.swing.JLabel etqCosoto;
    private javax.swing.JLabel etqCosoto1;
    private javax.swing.JLabel etqCosoto2;
    private javax.swing.JLabel etqCosoto3;
    private javax.swing.JLabel etqNumAsientos;
    private javax.swing.JComboBox<String> horarioC;
    private javax.swing.JOptionPane jOptionPane1;
    private javax.swing.JTextField numAsientos;
    private javax.swing.JComboBox<String> peliculaC;
    private javax.swing.JPanel pnlAgregaAsientos;
    private javax.swing.JPanel pnlBotones;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JPanel pnlResumen;
    private javax.swing.JPanel pnlS;
    private javax.swing.JPanel pnlUbicaSala;
    private javax.swing.JTextField precioUni;
    private javax.swing.JComboBox<String> salaC;
    private javax.swing.JTextField total;
    private javax.swing.JTextField txtPelicula;
    private javax.swing.JTextField txtSala;
    // End of variables declaration//GEN-END:variables
}
