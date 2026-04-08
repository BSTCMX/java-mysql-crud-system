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

public class VentanaModificacionProveedor extends JFrame {

    private final VentanaPrincipal ventanaPrincipal;
    private final ConexionBD bd;
    private final JTextField txtCodigo;
    private final JTextField txtRazonSocial;
    private final JTextField txtRfc;
    private final JTextField txtTelefono;
    private final JTextField txtEmail;
    private final JButton btnModificar;

    public VentanaModificacionProveedor(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.bd = new ConexionBD();
        setTitle("Actualizar Proveedor");
        setSize(500, 450);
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
        panel.add(new JLabel("Código del proveedor:"), c);
        c.gridx = 1;
        txtCodigo = new JTextField(25);
        panel.add(txtCodigo, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Razón social:"), c);
        c.gridx = 1;
        txtRazonSocial = new JTextField(25);
        txtRazonSocial.setEnabled(false);
        panel.add(txtRazonSocial, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("RFC:"), c);
        c.gridx = 1;
        txtRfc = new JTextField(25);
        txtRfc.setEnabled(false);
        panel.add(txtRfc, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Teléfono:"), c);
        c.gridx = 1;
        txtTelefono = new JTextField(25);
        txtTelefono.setEnabled(false);
        panel.add(txtTelefono, c);
        row++;

        c.gridx = 0; c.gridy = row;
        panel.add(new JLabel("Email:"), c);
        c.gridx = 1;
        txtEmail = new JTextField(25);
        txtEmail.setEnabled(false);
        panel.add(txtEmail, c);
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
            JOptionPane.showMessageDialog(this, "Ingrese el código del proveedor.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String[] datos = bd.consultarProveedor(codigo);
        if (datos == null) {
            JOptionPane.showMessageDialog(this, "Proveedor no encontrado.", "Consulta", JOptionPane.WARNING_MESSAGE);
            txtRazonSocial.setText("");
            txtRfc.setText("");
            txtTelefono.setText("");
            txtEmail.setText("");
            txtRazonSocial.setEnabled(false);
            txtRfc.setEnabled(false);
            txtTelefono.setEnabled(false);
            txtEmail.setEnabled(false);
            btnModificar.setEnabled(false);
        } else {
            txtRazonSocial.setText(datos[1]);
            txtRfc.setText(datos[2]);
            txtTelefono.setText(datos[3]);
            txtEmail.setText(datos[4]);
            txtRazonSocial.setEnabled(true);
            txtRfc.setEnabled(true);
            txtTelefono.setEnabled(true);
            txtEmail.setEnabled(true);
            btnModificar.setEnabled(true);
        }
    }

    private void modificar() {
        String codigo = txtCodigo.getText().trim();
        String razonSocial = txtRazonSocial.getText().trim();
        String rfc = txtRfc.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        if (razonSocial.isEmpty() || rfc.isEmpty() || telefono.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (bd.actualizarProveedor(codigo, razonSocial, rfc, telefono, email)) {
            JOptionPane.showMessageDialog(this, "Los datos del proveedor se han actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            txtCodigo.setText("");
            txtRazonSocial.setText("");
            txtRfc.setText("");
            txtTelefono.setText("");
            txtEmail.setText("");
            txtRazonSocial.setEnabled(false);
            txtRfc.setEnabled(false);
            txtTelefono.setEnabled(false);
            txtEmail.setEnabled(false);
            btnModificar.setEnabled(false);
        }
    }

    private void regresar() {
        ventanaPrincipal.setVisible(true);
        dispose();
    }
}
