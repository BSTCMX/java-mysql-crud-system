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
import javax.swing.JTextArea;

public class VentanaAltaCliente extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;
    private final JTextField txtNombre;
    private final JTextArea txtDireccion;
    private final JTextField txtTelefono;

    public VentanaAltaCliente(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Registro de Cliente");
        setSize(500, 400);
        setLocationRelativeTo(ventanaPrincipal);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;

        int row = 0;
        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Código del cliente:"), c);
        c.gridx = 1;
        txtCodigo = new JTextField(25);
        panel.add(txtCodigo, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Nombre completo:"), c);
        c.gridx = 1;
        txtNombre = new JTextField(25);
        panel.add(txtNombre, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Dirección:"), c);
        c.gridx = 1;
        txtDireccion = new JTextArea(3, 25);
        txtDireccion.setLineWrap(true);
        panel.add(txtDireccion, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Teléfono:"), c);
        c.gridx = 1;
        txtTelefono = new JTextField(25);
        panel.add(txtTelefono, c);
        row++;

        c.gridy = row; c.gridx = 0; c.gridwidth = 2;
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardar());
        panel.add(btnGuardar, c);
        row++;

        c.gridy = row;
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> regresar());
        panel.add(btnRegresar, c);

        add(panel);
    }

    private void guardar() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (codigo.isEmpty() || nombre.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (bd.insertarCliente(codigo, nombre, direccion, telefono)) {
            JOptionPane.showMessageDialog(this, "El cliente ha sido registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCodigo.setText("");
            txtNombre.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
