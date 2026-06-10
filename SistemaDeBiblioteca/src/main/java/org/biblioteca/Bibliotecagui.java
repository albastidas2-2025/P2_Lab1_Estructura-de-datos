package org.biblioteca;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class Bibliotecagui extends JFrame {

    //logica
    private final Biblioteca biblioteca = new Biblioteca();

    private static final Color BLANCO       = Color.WHITE;
    private static final Color AZUL_OSCURO  = new Color(25,  55,  109);
    private static final Color AZUL_MEDIO   = new Color(52,  101, 164);
    private static final Color AZUL_CLARO   = new Color(173, 214, 255);
    private static final Color VERDE        = new Color(39,  174,  96);
    private static final Color ROJO         = new Color(192,  57,  43);
    private static final Color NARANJA      = new Color(211, 84,    0);
    private static final Color GRIS_SUAVE   = new Color(245, 247, 250);
    private static final Color TEXTO_OSCURO = new Color(30,  30,   50);

    //formulario
    private JTextField txtId, txtTitulo, txtAutor, txtCategoria;

    // busqeuda
    private JTextField txtBuscarTitulo, txtBuscarId;

    // tabla
    private DefaultTableModel modeloTabla;
    private JTable tabla;

    // metricas
    private JLabel lblResultado, lblIteraciones, lblEstadoOrden;
    //main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bibliotecagui().setVisible(true));
    }

    public Bibliotecagui() {
        super("  Sistema de Inventario — Biblioteca Universitaria");
        configurarVentana();
        construirUI();
        agregarLibrosDemo();
        actualizarTabla();
    }

    // Configuración general de la ventana
    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 720);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));
        getContentPane().setBackground(BLANCO);
    }

    //Construcción de la UI
    private void construirUI() {
        setLayout(new BorderLayout(0, 0));

        add(crearHeader(),          BorderLayout.NORTH);
        add(crearPanelCentral(),    BorderLayout.CENTER);
        add(crearPanelMetricas(),   BorderLayout.SOUTH);
    }

    // HEADER
    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AZUL_OSCURO);
        header.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("  Sistema de Inventario Bibliográfico");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(BLANCO);

        lblEstadoOrden = new JLabel("    Lista sin ordenar");
        lblEstadoOrden.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblEstadoOrden.setForeground(new Color(255, 220, 100));

        header.add(titulo,         BorderLayout.WEST);
        header.add(lblEstadoOrden, BorderLayout.EAST);
        return header;
    }

    // PANEL CENTRAL
    private JSplitPane crearPanelCentral() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                crearPanelIzquierdo(),
                crearPanelTabla());
        split.setDividerLocation(310);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(BLANCO);
        return split;
    }

    //PANEL IZQUIERDO (formulario + operaciones)
    private JPanel crearPanelIzquierdo() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(14, 14, 14, 10));

        panel.add(crearTarjetaFormulario());
        panel.add(Box.createVerticalStrut(12));
        panel.add(crearTarjetaBusqueda());
        panel.add(Box.createVerticalStrut(12));
        panel.add(crearTarjetaOperaciones());
        panel.add(Box.createVerticalGlue());
        return panel;
    }
    //Tarjeta: Formulario de entrada
    private JPanel crearTarjetaFormulario() {
        JPanel card = crearTarjeta("➕  Agregar Libro", AZUL_MEDIO);

        JPanel campos = new JPanel(new GridLayout(4, 2, 8, 8));
        campos.setBackground(BLANCO);
        campos.setBorder(new EmptyBorder(10, 0, 6, 0));

        txtId        = crearCampo("ID (número)");
        txtTitulo    = crearCampo("Título del libro");
        txtAutor     = crearCampo("Autor");
        txtCategoria = crearCampo("Categoría");

        campos.add(etiqueta("ID Libro:"));       campos.add(txtId);
        campos.add(etiqueta("Título:"));          campos.add(txtTitulo);
        campos.add(etiqueta("Autor:"));           campos.add(txtAutor);
        campos.add(etiqueta("Categoría:"));       campos.add(txtCategoria);

        JButton btnAgregar = crearBoton("Agregar Libro", VERDE, BLANCO);
        btnAgregar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAgregar.addActionListener(e -> accionAgregarLibro());

        card.add(campos,     BorderLayout.CENTER);
        card.add(btnAgregar, BorderLayout.SOUTH);
        return card;
    }

    //Tarjeta: Búsqueda
    private JPanel crearTarjetaBusqueda() {
        JPanel card = crearTarjeta("  Búsquedas", NARANJA);
        JPanel contenido = new JPanel(new GridLayout(4, 2, 8, 8));
        contenido.setBackground(BLANCO);
        contenido.setBorder(new EmptyBorder(10, 0, 6, 0));

        txtBuscarTitulo = crearCampo("Título a buscar");
        txtBuscarId     = crearCampo("ID a buscar");

        JButton btnLineal  = crearBoton("Búsqueda Lineal",  AZUL_MEDIO, BLANCO);
        JButton btnBinaria = crearBoton("Búsqueda Binaria", AZUL_OSCURO, BLANCO);

        btnLineal .addActionListener(e -> accionBusquedaLineal());
        btnBinaria.addActionListener(e -> accionBusquedaBinaria());

        contenido.add(etiqueta("Por Título:"));   contenido.add(txtBuscarTitulo);
        contenido.add(btnLineal);                  contenido.add(new JLabel(""));
        contenido.add(etiqueta("Por ID:"));        contenido.add(txtBuscarId);
        contenido.add(btnBinaria);                 contenido.add(new JLabel(""));

        card.add(contenido, BorderLayout.CENTER);
        return card;
    }

    // Tarjeta: Operaciones
    private JPanel crearTarjetaOperaciones() {
        JPanel card = crearTarjeta("  Operaciones", ROJO);

        JPanel botones = new JPanel(new GridLayout(2, 1, 0, 8));
        botones.setBackground(BLANCO);
        botones.setBorder(new EmptyBorder(10, 0, 0, 0));

        JButton btnOrdenar  = crearBoton("  Ordenar por ID (Burbuja)", AZUL_MEDIO, BLANCO);
        JButton btnEliminar = crearBoton("️  Eliminar Libro Seleccionado", ROJO,      BLANCO);

        btnOrdenar .addActionListener(e -> accionOrdenar());
        btnEliminar.addActionListener(e -> accionEliminar());

        botones.add(btnOrdenar);
        botones.add(btnEliminar);

        card.add(botones, BorderLayout.CENTER);
        return card;
    }

    // PANEL TABLA
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(BLANCO);
        panel.setBorder(new EmptyBorder(14, 6, 14, 14));

        // Encabezado de sección
        JLabel lbl = new JLabel("  Inventario de Libros");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(AZUL_OSCURO);
        lbl.setBorder(new EmptyBorder(0, 2, 6, 0));

        // Modelo y tabla
        String[] columnas = { "ID", "Título", "Autor", "Categoría" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.setGridColor(new Color(220, 225, 235));
        tabla.setBackground(BLANCO);
        tabla.setSelectionBackground(AZUL_CLARO);
        tabla.setSelectionForeground(TEXTO_OSCURO);
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(10, 2));
        // Encabezado personalizado
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(AZUL_OSCURO);
        header.setForeground(BLANCO);
        header.setPreferredSize(new Dimension(0, 34));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);
        // Alinear columna ID al centro
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        tabla.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(55);
        tabla.getColumnModel().getColumn(0).setMaxWidth(70);

        // Filas alternas
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) setBackground(row % 2 == 0 ? BLANCO : GRIS_SUAVE);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (col == 0) setHorizontalAlignment(SwingConstants.CENTER);
                else          setHorizontalAlignment(SwingConstants.LEFT);
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(new LineBorder(new Color(200, 210, 225), 1, true));
        scroll.getViewport().setBackground(BLANCO);

        panel.add(lbl,    BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // PANEL DE MÉTRICAS (footer)
    private JPanel crearPanelMetricas() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setBackground(AZUL_OSCURO);
        panel.setBorder(new EmptyBorder(10, 20, 10, 20));

        lblResultado   = metricaLabel("Resultado: —");
        lblIteraciones = metricaLabel("Iteraciones: —");

        panel.add(lblResultado);
        panel.add(lblIteraciones);
        return panel;
    }

    //acciones
    private void accionAgregarLibro() {
        String sId   = txtId.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String autor  = txtAutor.getText().trim();
        String cat    = txtCategoria.getText().trim();

        if (sId.isEmpty() || titulo.isEmpty() || autor.isEmpty() || cat.isEmpty()) {
            alerta("Todos los campos son obligatorios.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(sId);
        } catch (NumberFormatException ex) {
            alerta("El ID debe ser un número entero válido.", "ID inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Libro libro = new Libro(id, titulo, autor, cat);
        boolean ok = biblioteca.agregarLibro(libro);

        if (!ok) {
            alerta("Ya existe un libro con el ID " + id + ".\nUse un ID diferente.",
                    "ID duplicado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        limpiarFormulario();
        actualizarTabla();
        actualizarEstadoOrden();
        actualizarMetricas("Libro \"" + titulo + "\" agregado.", "—");
    }

    private void accionOrdenar() {
        if (biblioteca.getInventario().isEmpty()) {
            alerta("El inventario está vacío.", "Sin libros", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        biblioteca.ordenarPorId();
        actualizarTabla();
        actualizarEstadoOrden();
        actualizarMetricas("Inventario ordenado por ID (Burbuja).", "—");
    }

    private void accionBusquedaLineal() {
        String titulo = txtBuscarTitulo.getText().trim();
        if (titulo.isEmpty()) {
            alerta("Ingrese un título para buscar.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object[] resultado = biblioteca.busquedaLinealPorTitulo(titulo);
        Libro    libro      = (Libro)   resultado[0];
        int      iters      = (Integer) resultado[1];

        if (libro == null) {
            alerta("El material bibliográfico no existe en la base de datos.",
                    "No encontrado", JOptionPane.WARNING_MESSAGE);
            actualizarMetricas("Lineal: no encontrado — \"" + titulo + "\"",
                    "Iteraciones: " + iters);
        } else {
            actualizarMetricas("  Encontrado (Lineal): " + libro,
                    "Iteraciones: " + iters);
        }
    }

    private void accionBusquedaBinaria() {
        String sId = txtBuscarId.getText().trim();
        if (sId.isEmpty()) {
            alerta("Ingrese un ID para buscar.", "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(sId);
        } catch (NumberFormatException ex) {
            alerta("El ID debe ser un número entero válido.", "ID inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object[] resultado;
        try {
            resultado = biblioteca.busquedaBinariaPorId(id);
        } catch (IllegalStateException ex) {
            alerta(ex.getMessage(), "Lista no ordenada", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Libro libro = (Libro)   resultado[0];
        int   iters = (Integer) resultado[1];

        if (libro == null) {
            alerta("El material bibliográfico no existe en la base de datos.",
                    "No encontrado", JOptionPane.WARNING_MESSAGE);
            actualizarMetricas("Binaria: no encontrado — ID " + id,
                    "Iteraciones: " + iters);
        } else {
            actualizarMetricas("  Encontrado (Binaria): " + libro,
                    "Iteraciones: " + iters);
        }
    }

    private void accionEliminar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            alerta("Seleccione un libro en la tabla para eliminarlo.",
                    "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int id     = (int) modeloTabla.getValueAt(fila, 0);
        String tit = (String) modeloTabla.getValueAt(fila, 1);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar el libro \"" + tit + "\" (ID: " + id + ")?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            biblioteca.eliminarLibro(id);
            actualizarTabla();
            actualizarEstadoOrden();
            actualizarMetricas("Libro \"" + tit + "\" eliminado.", "—");
        }
    }

    //utilidades de ui

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        List<Libro> lista = biblioteca.getInventario();
        for (Libro l : lista) {
            modeloTabla.addRow(new Object[]{
                    l.getIdLibro(), l.getTitulo(), l.getAutor(), l.getCategoria()
            });
        }
    }

    private void actualizarEstadoOrden() {
        if (biblioteca.estaOrdenada()) {
            lblEstadoOrden.setText("    Lista ordenada por ID");
            lblEstadoOrden.setForeground(new Color(100, 255, 150));
        } else {
            lblEstadoOrden.setText("    Lista sin ordenar");
            lblEstadoOrden.setForeground(new Color(255, 220, 100));
        }
    }

    private void actualizarMetricas(String resultado, String iteraciones) {
        lblResultado.setText("  " + resultado);
        lblIteraciones.setText("  " + iteraciones);
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtCategoria.setText("");
        txtId.requestFocus();
    }

    private void alerta(String msg, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, msg, titulo, tipo);
    }

    // ── Constructores de componentes ──────────────────────────────────────

    private JPanel crearTarjeta(String titulo, Color colorBorde) {
        JPanel card = new JPanel(new BorderLayout(0, 4));
        card.setBackground(BLANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(colorBorde, 2, true),
                new EmptyBorder(8, 10, 10, 10)));

        JLabel lbl = new JLabel(titulo);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(colorBorde);
        lbl.setBorder(new EmptyBorder(0, 0, 4, 0));
        card.add(lbl, BorderLayout.NORTH);
        return card;
    }

    private JTextField crearCampo(String placeholder) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 190, 210), 1, true),
                new EmptyBorder(4, 8, 4, 8)));
        tf.setBackground(BLANCO);
        tf.setForeground(TEXTO_OSCURO);
        tf.setToolTipText(placeholder);
        return tf;
    }

    private JLabel etiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(TEXTO_OSCURO);
        return lbl;
    }

    private JButton crearBoton(String texto, Color fondo, Color letra) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(fondo);
        btn.setForeground(letra);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 12, 8, 12));

        // Efecto hover
        btn.addMouseListener(new MouseAdapter() {
            final Color original = fondo;
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(original.darker());
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(original);
            }
        });
        return btn;
    }

    private JLabel metricaLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(BLANCO);
        return lbl;
    }

    // ── Datos de demostración ─────────────────────────────────────────────
    private void agregarLibrosDemo() {
        biblioteca.agregarLibro(new Libro(5,  "Cien Años de Soledad",      "García Márquez",  "Novela"));
        biblioteca.agregarLibro(new Libro(2,  "El Quijote",                "Cervantes",        "Clásico"));
        biblioteca.agregarLibro(new Libro(8,  "Algoritmos y Estructuras",  "Cormen",           "Informática"));
        biblioteca.agregarLibro(new Libro(1,  "Clean Code",                "Robert C. Martin", "Informática"));
        biblioteca.agregarLibro(new Libro(12, "Sapiens",                   "Harari",           "Historia"));
        biblioteca.agregarLibro(new Libro(3,  "El Principito",             "Saint-Exupéry",    "Infantil"));
    }
}