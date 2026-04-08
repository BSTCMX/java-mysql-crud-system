package com.unadm.distribuidora.gui;

import com.unadm.distribuidora.datos.ConexionBD;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaBajaCliente extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;

    public VentanaBajaCliente(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Eliminar Cliente");
        setSize(400, 180);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        c.gridx = 0; c.gridy = 0;
        panel.add(new JLabel("Código del cliente:"), c);
        c.gridx = 1;
        txtCodigo = new JTextField(25);
        panel.add(txtCodigo, c);

        c.gridy = 1; c.gridx = 0; c.gridwidth = 2;
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminar());
        panel.add(btnEliminar, c);

        c.gridy = 2;
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> regresar());
        panel.add(btnRegresar, c);

        add(panel);
    }

    private void eliminar() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del cliente.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (bd.eliminarCliente(codigo)) {
            JOptionPane.showMessageDialog(this, "El cliente ha sido eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCodigo.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el cliente o no pudo eliminarse.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
