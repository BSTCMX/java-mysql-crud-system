package com.unadm.distribuidora.gui.proveedores;

import com.unadm.distribuidora.datos.ConexionBD;
import com.unadm.distribuidora.gui.VentanaPrincipal;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaBajaProveedor extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;

    public VentanaBajaProveedor(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Eliminar Proveedor");
        setSize(400, 250);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        c.gridx = 0; c.gridy = 0;
        panel.add(new JLabel("Código del proveedor:"), c);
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
            JOptionPane.showMessageDialog(this, "Ingrese el código del proveedor.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (bd.eliminarProveedor(codigo)) {
            JOptionPane.showMessageDialog(this, "El proveedor ha sido eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCodigo.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el proveedor o no pudo eliminarse.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
