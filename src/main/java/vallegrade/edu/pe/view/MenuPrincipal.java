package vallegrade.edu.pe.view;

import javax.swing.*;
import java.awt.*;
// Importamos FrmCompra. Si tu ventana tiene otro nombre, cámbialo aquí.
import vallegrade.edu.pe.view.FrmCompra; // Asegúrate de que esta clase exista

public class MenuPrincipal extends JFrame {
    public MenuPrincipal(String usuario) {
        setTitle("Bienvenido - VALLEGRADE");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(25, 85, 145));

        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(25, 85, 145));
        panelTitulo.setPreferredSize(new Dimension(600, 80));

        JLabel lblBienvenida = new JLabel("Bienvenido a VALLEGRADE");
        lblBienvenida.setForeground(Color.WHITE);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        panelTitulo.add(lblBienvenida);

        // Usamos la cuadrícula 2x2 original
        JPanel panelOpciones = new JPanel(new GridLayout(2, 2, 20, 20));
        panelOpciones.setBackground(new Color(240, 240, 240));
        panelOpciones.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel panelAdminUsuarios = crearPanel("Administrar Usuarios", "Administre usuarios");
        panelOpciones.add(panelAdminUsuarios);

        JPanel panelAdminProductos = crearPanel("Administrar Productos", "Administre productos");
        JButton btnProductos = (JButton) panelAdminProductos.getComponent(0);
        btnProductos.addActionListener(e -> {
            this.dispose();
            new FrmProducto().setVisible(true);
        });
        panelOpciones.add(panelAdminProductos);

        // --- INICIO DE LA MODIFICACIÓN: Gestión de Compras ---

        // 1. Reemplazamos el panel "Reportes" por "Gestion de Compras"
        JPanel panelCompras = crearPanel("Gestion de Compras", "Administre pedidos y proveedores");
        JButton btnCompras = (JButton) panelCompras.getComponent(0); // Obtenemos el botón

        // 2. Conectamos el botón para abrir tu formulario (FrmCompra)
        btnCompras.addActionListener(e -> {
            this.dispose(); // Cierra el menú principal
            new FrmCompra().setVisible(true); // Abre tu nueva ventana de compras
        });

        panelOpciones.add(panelCompras); // Añadimos el nuevo panel en la posición anterior de Reportes

        // --- FIN DE LA MODIFICACIÓN ---

        JPanel panelSalir = crearPanel("Salir", "Cerrar sesión");
        JButton btnSalir = (JButton) panelSalir.getComponent(0);
        btnSalir.addActionListener(e -> System.exit(0));
        panelOpciones.add(panelSalir);

        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelOpciones, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private JPanel crearPanel(String titulo, String desc) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        JButton boton = new JButton(titulo);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        // Mantenemos el color azul original
        boton.setBackground(new Color(41, 128, 185));
        boton.setForeground(Color.WHITE);

        JLabel lbl = new JLabel(desc);
        lbl.setFont(new Font("Arial", Font.PLAIN, 11));

        panel.add(boton, BorderLayout.CENTER);
        panel.add(lbl, BorderLayout.SOUTH);
        return panel;
    }
}