package com.unadm.distribuidora.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import com.unadm.distribuidora.gui.proveedores.VentanaAltaProveedor;
import com.unadm.distribuidora.gui.proveedores.VentanaBajaProveedor;
import com.unadm.distribuidora.gui.proveedores.VentanaModificacionProveedor;
import com.unadm.distribuidora.gui.proveedores.VentanaConsultaProveedor;

public class VentanaPrincipal extends JFrame {

    private static final int ANCHO = 800;
    private static final int ALTO = 600;

    public VentanaPrincipal() {
        setTitle("Distribuidora Costa Azul");
        setSize(ANCHO, ALTO);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmarSalir();
            }
        });

        JPanel contenido = new JPanel(new BorderLayout());

        // Panel superior: imagen + título
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelSuperior.setBackground(new Color(0x1E, 0x3A, 0x5F));
        panelSuperior.setPreferredSize(new Dimension(ANCHO, 120));

        java.net.URL urlImagen = getClass().getResource("/costaazul.png");
        if (urlImagen != null) {
            ImageIcon icono = new ImageIcon(urlImagen);
            Image img = icono.getImage().getScaledInstance(120, 75, Image.SCALE_SMOOTH);
            panelSuperior.add(new JLabel(new ImageIcon(img)));
        }
        JLabel lblTitulo = new JLabel("DISTRIBUIDORA COSTA AZUL");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(22f));
        panelSuperior.add(lblTitulo);
        contenido.add(panelSuperior, BorderLayout.NORTH);

        // Menú principal: Proveedores, Clientes, Salir
        JPanel panelMenu = new JPanel(new GridLayout(1, 3, 20, 0));
        JButton btnProveedores = new JButton("Proveedores");
        btnProveedores.addActionListener(e -> mostrarSubmenuProveedores());
        panelMenu.add(btnProveedores);

        JButton btnClientes = new JButton("Clientes");
        btnClientes.addActionListener(e -> mostrarSubmenuClientes());
        panelMenu.add(btnClientes);

        JButton btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> confirmarSalir());
        panelMenu.add(btnSalir);

        contenido.add(panelMenu, BorderLayout.CENTER);

        add(contenido);
    }

    private void mostrarSubmenuProveedores() {
        JDialog dialog = new JDialog(this, "Módulo Proveedores", true);
        JPanel submenu = new JPanel(new GridLayout(4, 1, 0, 10));
        JButton btnAlta = new JButton("Alta de Proveedor");
        btnAlta.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaAltaProveedor(this)); });
        submenu.add(btnAlta);
        JButton btnBaja = new JButton("Baja de Proveedor");
        btnBaja.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaBajaProveedor(this)); });
        submenu.add(btnBaja);
        JButton btnModif = new JButton("Modificación de Proveedor");
        btnModif.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaModificacionProveedor(this)); });
        submenu.add(btnModif);
        JButton btnConsulta = new JButton("Consulta de Proveedor");
        btnConsulta.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaConsultaProveedor(this)); });
        submenu.add(btnConsulta);
        dialog.add(submenu);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void mostrarSubmenuClientes() {
        JDialog dialog = new JDialog(this, "Módulo Clientes", true);
        JPanel submenu = new JPanel(new GridLayout(4, 1, 0, 10));
        JButton btnAlta = new JButton("Alta de Cliente");
        btnAlta.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaAltaCliente(this)); });
        submenu.add(btnAlta);
        JButton btnBaja = new JButton("Baja de Cliente");
        btnBaja.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaBajaCliente(this)); });
        submenu.add(btnBaja);
        JButton btnModif = new JButton("Modificación de Cliente");
        btnModif.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaModificacionCliente(this)); });
        submenu.add(btnModif);
        JButton btnConsulta = new JButton("Consulta de Cliente");
        btnConsulta.addActionListener(e -> { dialog.dispose(); abrirVentana(new VentanaConsultaCliente(this)); });
        submenu.add(btnConsulta);
        dialog.add(submenu);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void abrirVentana(JFrame ventana) {
        setVisible(false);
        ventana.setVisible(true);
    }

    void confirmarSalir() {
        int opcion = JOptionPane.showConfirmDialog(this, "¿Desea salir de la aplicación?", "Salir", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (opcion == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }
}
