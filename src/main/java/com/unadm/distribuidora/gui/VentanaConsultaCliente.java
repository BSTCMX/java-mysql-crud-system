package com.unadm.distribuidora.gui;

import com.unadm.distribuidora.datos.ConexionBD;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaConsultaCliente extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;
    private final JTextArea areaResultado;

    public VentanaConsultaCliente(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Consulta de Clientes");
        setSize(500, 350);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel panelBusqueda = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 0;
        panelBusqueda.add(new JLabel("Código del cliente:"), c);
        c.gridx = 1;
        txtCodigo = new JTextField(25);
        panelBusqueda.add(txtCodigo, c);
        c.gridy = 1; c.gridx = 0; c.gridwidth = 2;
        JButton btnConsultar = new JButton("Consultar");
        btnConsultar.addActionListener(e -> consultar());
        panelBusqueda.add(btnConsultar, c);
        panel.add(panelBusqueda, BorderLayout.NORTH);

        areaResultado = new JTextArea(10, 40);
        areaResultado.setEditable(false);
        panel.add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> regresar());
        JPanel panelSur = new JPanel();
        panelSur.add(btnRegresar);
        panel.add(panelSur, BorderLayout.SOUTH);

        add(panel);
    }

    private void consultar() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del cliente.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String[] datos = bd.consultarCliente(codigo);
        if (datos == null) {
            areaResultado.setText("");
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.", "Consulta", JOptionPane.WARNING_MESSAGE);
        } else {
            areaResultado.setText("Código: " + datos[0] + "\n"
                    + "Nombre completo: " + datos[1] + "\n"
                    + "Dirección: " + datos[2] + "\n"
                    + "Teléfono: " + datos[3]);
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
