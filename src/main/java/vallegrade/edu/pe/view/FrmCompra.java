package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.CompraController;
import vallegrade.edu.pe.model.Compra;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class FrmCompra extends JFrame {

    private CompraController controller;
    private JTable tablaCompras;
    private DefaultTableModel modeloTabla;

    // CAMPOS DE ENTRADA Y OCULTO PARA EL ID
    private JTextField txtIdCompra, txtSerie, txtNumero, txtIdProveedor, txtFecha, txtMontoTotal, txtEstado;
    private JButton btnGuardar, btnModificar, btnAnular, btnLimpiar, btnVolver;

    // Constructor
    public FrmCompra() {
        this.controller = new CompraController();

        // Configuración de la Ventana
        setTitle("Gestión de Compras - VALLEGRADE");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // Panel de Título (NORTE)
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(25, 85, 145));
        panelTitulo.setPreferredSize(new Dimension(1000, 60));

        JLabel lblTitulo = new JLabel("Módulo de Gestión de Compras");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panelTitulo.add(lblTitulo);

        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);


        // --- PANEL CENTRAL: FORMULARIO Y TABLA ---
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. Panel para el Formulario (NORTE del panel Central)
        panelCentral.add(crearPanelFormulario(), BorderLayout.NORTH);

        // 2. Panel para la Tabla (CENTRO del panel Central)
        String[] nombresColumnas = {"ID", "Serie", "Número", "ID Proveedor", "Fecha", "Monto Total", "Estado"};
        modeloTabla = new DefaultTableModel(null, nombresColumnas) {
            // Impedir edición directa de la tabla
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCompras = new JTable(modeloTabla);

        // Listener para cargar datos del JTable al formulario al hacer clic
        tablaCompras.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarDatosFormularioDesdeTabla();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tablaCompras);
        panelCentral.add(scrollPane, BorderLayout.CENTER);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        // 3. Panel de Botones (SUR del panel Principal)
        panelPrincipal.add(crearPanelBotones(), BorderLayout.SOUTH);

        // Añadir Listeners
        btnGuardar.addActionListener(e -> registrarCompra());
        btnModificar.addActionListener(e -> modificarCompra());
        btnAnular.addActionListener(e -> anularCompra());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        // Cargar datos al iniciar la ventana
        cargarDatosTabla();
        limpiarCampos(); // Iniciar con el campo ID oculto

        add(panelPrincipal);
        setVisible(true);
    }

    private JPanel crearPanelFormulario() {
        JPanel panelForm = new JPanel(new GridLayout(3, 4, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Registro / Modificación de Compra"));

        // ID OCULTO (solo para Modificación/Anulación)
        txtIdCompra = new JTextField(5);
        txtIdCompra.setEditable(false);
        txtIdCompra.setVisible(false);

        // Inicializar campos
        txtSerie = new JTextField(10);
        txtNumero = new JTextField(15);
        txtIdProveedor = new JTextField(5);
        txtFecha = new JTextField("YYYY-MM-DD");
        txtMontoTotal = new JTextField(10);
        txtEstado = new JTextField("PENDIENTE"); // Estado por defecto

        // Añadir etiquetas y campos al panel
        panelForm.add(new JLabel("ID Compra:")); // Etiqueta para el ID
        panelForm.add(txtIdCompra); // Campo ID (oculto)

        panelForm.add(new JLabel("Serie:"));
        panelForm.add(txtSerie);

        panelForm.add(new JLabel("Número:"));
        panelForm.add(txtNumero);

        panelForm.add(new JLabel("ID Proveedor:"));
        panelForm.add(txtIdProveedor);

        panelForm.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelForm.add(txtFecha);

        panelForm.add(new JLabel("Monto Total:"));
        panelForm.add(txtMontoTotal);

        panelForm.add(new JLabel("Estado:"));
        panelForm.add(txtEstado);

        return panelForm;
    }

    private JPanel crearPanelBotones() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        // Botones de ACCIÓN (Inserción/Modificación/Anulación)
        btnGuardar = new JButton("Guardar Compra");
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);

        btnModificar = new JButton("Modificar Compra");
        btnModificar.setBackground(new Color(52, 152, 219)); // Azul
        btnModificar.setForeground(Color.WHITE);

        btnAnular = new JButton("Anular (Elim. Lógico)");
        btnAnular.setBackground(new Color(231, 76, 60)); // Rojo
        btnAnular.setForeground(Color.WHITE);

        btnLimpiar = new JButton("Limpiar Formulario");
        btnLimpiar.setBackground(new Color(189, 195, 199)); // Gris

        btnVolver = new JButton("Volver al Menú Principal");
        btnVolver.setBackground(new Color(230, 126, 34));
        btnVolver.setForeground(Color.WHITE);

        btnVolver.addActionListener(e -> {
            dispose();
            // Asegúrate de que MenuPrincipal.java existe en tu paquete 'view'
            // new MenuPrincipal("Usuario Actual").setVisible(true);
        });

        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnAnular);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVolver);
        return panelBotones;
    }

    // --- MÉTODOS DE LA VISTA ---

    private void registrarCompra() {
        // ... (Tu lógica de registrar existente)
        try {
            Compra nuevaCompra = new Compra();
            nuevaCompra.setSerie(txtSerie.getText());
            nuevaCompra.setNumero(txtNumero.getText());

            int idProveedor = Integer.parseInt(txtIdProveedor.getText());
            double montoTotal = Double.parseDouble(txtMontoTotal.getText());

            nuevaCompra.setIdProveedor(idProveedor);
            nuevaCompra.setFechaCompra(txtFecha.getText());
            nuevaCompra.setMontoTotal(montoTotal);
            nuevaCompra.setEstado(txtEstado.getText());

            boolean exito = controller.registrarNuevaCompra(nuevaCompra);

            if (exito) {
                JOptionPane.showMessageDialog(this, "Compra registrada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarDatosTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar la compra. Revise los datos y la consola.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en formato numérico (ID Proveedor o Monto Total).", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado al registrar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modificarCompra() {
        if (txtIdCompra.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla para modificar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de modificar este registro?", "Confirmar Modificación", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Compra compraModificar = new Compra();
            compraModificar.setIdCompra(Integer.parseInt(txtIdCompra.getText()));
            compraModificar.setSerie(txtSerie.getText());
            compraModificar.setNumero(txtNumero.getText());
            compraModificar.setIdProveedor(Integer.parseInt(txtIdProveedor.getText()));
            compraModificar.setFechaCompra(txtFecha.getText());
            compraModificar.setMontoTotal(Double.parseDouble(txtMontoTotal.getText()));
            compraModificar.setEstado(txtEstado.getText());

            boolean exito = controller.actualizarCompra(compraModificar);

            if (exito) {
                JOptionPane.showMessageDialog(this, "Compra modificada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarDatosTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo modificar la compra. Revise la consola.", "Error de Modificación", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en formato numérico o ID Compra inválido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado al modificar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void anularCompra() {
        if (txtIdCompra.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla para anular.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idCompra = Integer.parseInt(txtIdCompra.getText());
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de ANULAR (Eliminar Lógicamente) la compra ID: " + idCompra + "?", "Confirmar Anulación", JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            boolean exito = controller.eliminarCompra(idCompra);

            if (exito) {
                JOptionPane.showMessageDialog(this, "Compra anulada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarDatosTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo anular la compra. Revise la consola.", "Error de Anulación", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado al anular: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatosFormularioDesdeTabla() {
        int filaSeleccionada = tablaCompras.getSelectedRow();
        if (filaSeleccionada >= 0) {
            // Se asume que el orden de las columnas es el mismo que en el modelo
            txtIdCompra.setText(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
            txtSerie.setText(modeloTabla.getValueAt(filaSeleccionada, 1).toString());
            txtNumero.setText(modeloTabla.getValueAt(filaSeleccionada, 2).toString());
            txtIdProveedor.setText(modeloTabla.getValueAt(filaSeleccionada, 3).toString());
            txtFecha.setText(modeloTabla.getValueAt(filaSeleccionada, 4).toString());
            txtMontoTotal.setText(modeloTabla.getValueAt(filaSeleccionada, 5).toString());
            txtEstado.setText(modeloTabla.getValueAt(filaSeleccionada, 6).toString());

            // Habilitar Modificar/Anular
            btnGuardar.setEnabled(false); // No puedes guardar si estás modificando
            btnModificar.setEnabled(true);
            btnAnular.setEnabled(true);
        }
    }

    private void limpiarCampos() {
        txtIdCompra.setText("");
        txtSerie.setText("");
        txtNumero.setText("");
        txtIdProveedor.setText("");
        txtFecha.setText("YYYY-MM-DD");
        txtMontoTotal.setText("");
        txtEstado.setText("PENDIENTE");

        // Habilitar Guardar para Inserción
        btnGuardar.setEnabled(true);
        btnModificar.setEnabled(false);
        btnAnular.setEnabled(false);
        tablaCompras.clearSelection();
    }

    private void cargarDatosTabla() {
        modeloTabla.setRowCount(0);

        try {
            List<Compra> lista = controller.cargarListaCompras();

            for (Compra c : lista) {
                Object[] fila = new Object[7];
                fila[0] = c.getIdCompra();
                fila[1] = c.getSerie();
                fila[2] = c.getNumero();
                fila[3] = c.getIdProveedor();
                fila[4] = c.getFechaCompra();
                fila[5] = c.getMontoTotal();
                fila[6] = c.getEstado();

                modeloTabla.addRow(fila);
            }
        } catch (Exception ex) {
            System.err.println("Error al cargar la tabla: " + ex.getMessage());
        }
    }
}