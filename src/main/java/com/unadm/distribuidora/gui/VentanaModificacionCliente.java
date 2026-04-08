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

public class VentanaModificacionCliente extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;
    private final JTextField txtNombre;
    private final JTextArea txtDireccion;
    private final JTextField txtTelefono;
    private final JButton btnModificar;

    public VentanaModificacionCliente(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Actualizar Cliente");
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
        txtNombre.setEnabled(false);
        panel.add(txtNombre, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Dirección:"), c);
        c.gridx = 1;
        txtDireccion = new JTextArea(3, 25);
        txtDireccion.setLineWrap(true);
        txtDireccion.setEnabled(false);
        panel.add(txtDireccion, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Teléfono:"), c);
        c.gridx = 1;
        txtTelefono = new JTextField(25);
        txtTelefono.setEnabled(false);
        panel.add(txtTelefono, c);
        row++;

        c.gridy = row; c.gridx = 0; c.gridwidth = 2;
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscar());
        panel.add(btnBuscar, c);
        row++;

        c.gridy = row;
        btnModificar = new JButton("Modificar");
        btnModificar.setEnabled(false);
        btnModificar.addActionListener(e -> modificar());
        panel.add(btnModificar, c);
        row++;

        c.gridy = row;
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> regresar());
        panel.add(btnRegresar, c);

        add(panel);
    }

    private void buscar() {
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del cliente.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String[] datos = bd.consultarCliente(codigo);
        if (datos == null) {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.", "Consulta", JOptionPane.WARNING_MESSAGE);
            txtNombre.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
            txtNombre.setEnabled(false);
            txtDireccion.setEnabled(false);
            txtTelefono.setEnabled(false);
            btnModificar.setEnabled(false);
        } else {
            txtNombre.setText(datos[1]);
            txtDireccion.setText(datos[2]);
            txtTelefono.setText(datos[3]);
            txtNombre.setEnabled(true);
            txtDireccion.setEnabled(true);
            txtTelefono.setEnabled(true);
            btnModificar.setEnabled(true);
        }
    }

    private void modificar() {
        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        if (nombre.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (bd.actualizarCliente(codigo, nombre, direccion, telefono)) {
            JOptionPane.showMessageDialog(this, "Los datos del cliente se han actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCodigo.setText("");
            txtNombre.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
            txtNombre.setEnabled(false);
            txtDireccion.setEnabled(false);
            txtTelefono.setEnabled(false);
            btnModificar.setEnabled(false);
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
