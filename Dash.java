package PUNTODEVENTA;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class Dash {

	public JFrame frame;
	private String nombreUsuario;
	private JLabel lblBienvenida;
	private JPanel pnlMesas;
	private JPanel pnlPedidos;
	private JPanel pnlMenu;
	private JTable tablaPedido;
	private JLabel lblSubtotal;
	private JLabel lblImpuesto;
	private JLabel lblTotal;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				Dash window = new Dash();
				window.frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public Dash() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setTitle("PUNTO DE VENTA - RESTAURANTE");
		frame.setBounds(100, 100, 1200, 700);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		
		// Panel principal con color de fondo
		JPanel pnlPrincipal = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				GradientPaint gp = new GradientPaint(
					0, 0, new Color(240, 240, 240),
					getWidth(), getHeight(), new Color(220, 220, 220)
				);
				g2d.setPaint(gp);
				g2d.fillRect(0, 0, getWidth(), getHeight());
			}
		};
		pnlPrincipal.setLayout(new BorderLayout());
		frame.setContentPane(pnlPrincipal);

		// Panel superior con título y usuario
		JPanel pnlEncabezado = crearEncabezado();
		pnlPrincipal.add(pnlEncabezado, BorderLayout.NORTH);

		// Panel central con mesas y pedidos
		JPanel pnlContenido = new JPanel(new GridLayout(1, 2, 10, 10));
		pnlContenido.setBackground(new Color(240, 240, 240));
		pnlContenido.setBorder(new EmptyBorder(10, 10, 10, 10));

		// Panel de mesas
		pnlMesas = crearPanelMesas();
		pnlContenido.add(crearSeccion("MESAS", pnlMesas));

		// Panel de pedidos
		pnlPedidos = crearPanelPedidos();
		pnlContenido.add(crearSeccion("PEDIDOS", pnlPedidos));

		pnlPrincipal.add(pnlContenido, BorderLayout.CENTER);

		// Panel inferior con opciones
		JPanel pnlPie = crearPanelPie();
		pnlPrincipal.add(pnlPie, BorderLayout.SOUTH);
	}

	private JPanel crearEncabezado() {
		JPanel pnl = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				GradientPaint gp = new GradientPaint(
					0, 0, new Color(58, 123, 213),
					getWidth(), 0, new Color(0, 210, 255)
				);
				g2d.setPaint(gp);
				g2d.fillRect(0, 0, getWidth(), getHeight());
			}
		};
		pnl.setLayout(new BorderLayout());
		pnl.setPreferredSize(new Dimension(0, 80));

		JLabel lblTitulo = new JLabel("SISTEMA DE PUNTO DE VENTA");
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setBorder(new EmptyBorder(20, 20, 0, 0));
		pnl.add(lblTitulo, BorderLayout.WEST);

		lblBienvenida = new JLabel("Bienvenido: usuario");
		lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		lblBienvenida.setForeground(Color.WHITE);
		lblBienvenida.setBorder(new EmptyBorder(0, 0, 20, 20));
		pnl.add(lblBienvenida, BorderLayout.EAST);

		return pnl;
	}

	private JPanel crearPanelMesas() {
		JPanel pnl = new JPanel(new GridLayout(3, 4, 10, 10));
		pnl.setBackground(Color.WHITE);
		pnl.setBorder(new EmptyBorder(10, 10, 10, 10));

		// Crear 12 mesas
		for (int i = 1; i <= 12; i++) {
			JButton btnMesa = new JButton("Mesa " + i);
			btnMesa.setFont(new Font("Segoe UI", Font.BOLD, 14));
			btnMesa.setBackground(new Color(0, 180, 150));
			btnMesa.setForeground(Color.WHITE);
			btnMesa.setFocusPainted(false);
			btnMesa.setBorder(new RoundedBorder(10, new Color(0, 150, 120)));
			btnMesa.setPreferredSize(new Dimension(100, 60));
			
			int mesaNum = i;
			btnMesa.addActionListener(e -> {
				JOptionPane.showMessageDialog(frame, "Abriendo mesa " + mesaNum);
			});
			
			pnl.add(btnMesa);
		}

		return pnl;
	}

	private JPanel crearPanelPedidos() {
		JPanel pnl = new JPanel(new BorderLayout());
		pnl.setBackground(Color.WHITE);
		pnl.setBorder(new EmptyBorder(10, 10, 10, 10));

		// Panel superior con menú
		JPanel pnlSuperior = new JPanel(new BorderLayout());
		pnlSuperior.setBackground(Color.WHITE);

		// Panel para menú
		JPanel pnlMenuProductos = new JPanel(new GridLayout(4, 2, 8, 8));
		pnlMenuProductos.setBackground(Color.WHITE);
		pnlMenuProductos.setBorder(new EmptyBorder(5, 5, 5, 5));

		String[] productos = {"Hamburguesa", "Pizza", "Ensalada", "Pasta", 
		                      "Pollo a la Parrilla", "Tacos", "Bebidas", "Postres"};
		double[] precios = {8.50, 10.00, 6.50, 9.00, 12.00, 5.50, 2.50, 4.00};
		
		tablaPedido = crearTablaPedido();
		
		for (int i = 0; i < productos.length; i++) {
			final String producto = productos[i];
			final double precio = precios[i];
			JButton btnProducto = new JButton(producto + "\n$" + String.format("%.2f", precio));
			btnProducto.setFont(new Font("Segoe UI", Font.PLAIN, 11));
			btnProducto.setBackground(new Color(255, 94, 98));
			btnProducto.setForeground(Color.WHITE);
			btnProducto.setFocusPainted(false);
			btnProducto.setVerticalAlignment(SwingConstants.CENTER);
			
			btnProducto.addActionListener(e -> {
				agregarProductoATabla(tablaPedido, producto, precio);
				// Efecto visual: cambiar color temporalmente
				Color colorOriginal = btnProducto.getBackground();
				btnProducto.setBackground(new Color(200, 50, 60));
				Timer timer = new Timer(150, event -> btnProducto.setBackground(colorOriginal));
				timer.setRepeats(false);
				timer.start();
			});
			
			pnlMenuProductos.add(btnProducto);
		}

		JScrollPane scrollProductos = new JScrollPane(pnlMenuProductos);
		scrollProductos.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		pnlSuperior.add(scrollProductos, BorderLayout.CENTER);

		pnl.add(pnlSuperior, BorderLayout.NORTH);

		// Panel central con la tabla
		JScrollPane scrollTabla = new JScrollPane(tablaPedido);
		scrollTabla.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		pnl.add(scrollTabla, BorderLayout.CENTER);

		// Panel inferior con total y acciones
		JPanel pnlPie = new JPanel(new BorderLayout());
		pnlPie.setBackground(Color.WHITE);
		pnlPie.setBorder(new EmptyBorder(10, 10, 10, 10));

		// Panel de información
		JPanel pnlInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
		pnlInfo.setBackground(Color.WHITE);
		
		lblSubtotal = new JLabel("Subtotal: $0.00");
		lblSubtotal.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		
		lblImpuesto = new JLabel("Impuesto (10%): $0.00");
		lblImpuesto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
		
		lblTotal = new JLabel("TOTAL: $0.00");
		lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblTotal.setForeground(new Color(220, 20, 60));
		
		pnlInfo.add(lblSubtotal);
		pnlInfo.add(lblImpuesto);
		pnlInfo.add(lblTotal);

		pnlPie.add(pnlInfo, BorderLayout.CENTER);

		// Panel de acciones
		JPanel pnlAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
		pnlAcciones.setBackground(Color.WHITE);
		
		JButton btnPagar = new JButton("PAGAR");
		btnPagar.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnPagar.setBackground(new Color(76, 175, 80));
		btnPagar.setForeground(Color.WHITE);
		btnPagar.setPreferredSize(new Dimension(110, 35));
		btnPagar.addActionListener(e -> procesarPago(tablaPedido));
		
		JButton btnEliminar = new JButton("ELIMINAR");
		btnEliminar.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnEliminar.setBackground(new Color(255, 152, 0));
		btnEliminar.setForeground(Color.WHITE);
		btnEliminar.setPreferredSize(new Dimension(110, 35));
		btnEliminar.addActionListener(e -> eliminarProductoSeleccionado(tablaPedido));
		
		JButton btnLimpiar = new JButton("LIMPIAR");
		btnLimpiar.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnLimpiar.setBackground(new Color(244, 67, 54));
		btnLimpiar.setForeground(Color.WHITE);
		btnLimpiar.setPreferredSize(new Dimension(110, 35));
		btnLimpiar.addActionListener(e -> limpiarTabla(tablaPedido));

		pnlAcciones.add(btnPagar);
		pnlAcciones.add(btnEliminar);
		pnlAcciones.add(btnLimpiar);

		pnlPie.add(pnlAcciones, BorderLayout.SOUTH);

		pnl.add(pnlPie, BorderLayout.SOUTH);

		return pnl;
	}

	private JTable crearTablaPedido() {
		String[] columnas = {"Producto", "Cantidad", "Precio Unit.", "Subtotal"};
		Object[][] datos = {};
		
		javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(datos, columnas) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return column == 1; // Solo la cantidad es editable
			}
		};
		
		JTable tabla = new JTable(modelo);
		
		tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
		tabla.getTableHeader().setBackground(new Color(58, 123, 213));
		tabla.getTableHeader().setForeground(Color.WHITE);
		tabla.setRowHeight(25);
		tabla.setSelectionBackground(new Color(200, 220, 255));
		tabla.setSelectionForeground(Color.BLACK);
		
		// Agregar un listener para detectar cambios en la cantidad
		modelo.addTableModelListener(e -> {
			if (e.getColumn() == 1) { // Si se edita la cantidad
				actualizarTotales(tabla);
			}
		});
		
		return tabla;
	}

	private void agregarProductoATabla(JTable tabla, String producto, double precio) {
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabla.getModel();
		
		// Verificar si el producto ya existe
		boolean productoExiste = false;
		for (int i = 0; i < modelo.getRowCount(); i++) {
			if (modelo.getValueAt(i, 0).equals(producto)) {
				int cantidad = Integer.parseInt(modelo.getValueAt(i, 1).toString());
				cantidad++;
				modelo.setValueAt(cantidad, i, 1);
				double subtotal = precio * cantidad;
				modelo.setValueAt(String.format("$%.2f", subtotal), i, 3);
				productoExiste = true;
				break;
			}
		}
		
		// Si no existe, agregar nueva fila
		if (!productoExiste) {
			Object[] fila = {producto, 1, String.format("$%.2f", precio), String.format("$%.2f", precio)};
			modelo.addRow(fila);
		}
		
		actualizarTotales(tabla);
		
		// Seleccionar la última fila agregada
		tabla.setRowSelectionInterval(tabla.getRowCount() - 1, tabla.getRowCount() - 1);
		tabla.scrollRectToVisible(tabla.getCellRect(tabla.getRowCount() - 1, 0, true));
	}

	private void eliminarProductoSeleccionado(JTable tabla) {
		int filaSeleccionada = tabla.getSelectedRow();
		if (filaSeleccionada >= 0) {
			javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabla.getModel();
			modelo.removeRow(filaSeleccionada);
			actualizarTotales(tabla);
		} else {
			JOptionPane.showMessageDialog(frame, "Selecciona un producto para eliminar");
		}
	}

	private void limpiarTabla(JTable tabla) {
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabla.getModel();
		modelo.setRowCount(0);
		actualizarTotales(tabla);
	}

	private void actualizarTotales(JTable tabla) {
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabla.getModel();
		double subtotal = 0.0;
		
		for (int i = 0; i < modelo.getRowCount(); i++) {
			try {
				// Obtener precio unitario
				String precioStr = modelo.getValueAt(i, 2).toString().replace("$", "");
				double precio = Double.parseDouble(precioStr);
				
				// Obtener cantidad
				Object cantObj = modelo.getValueAt(i, 1);
				int cantidad = Integer.parseInt(cantObj.toString());
				
				// Calcular subtotal para esta fila
				double subtotalFila = precio * cantidad;
				modelo.setValueAt(String.format("$%.2f", subtotalFila), i, 3);
				
				// Sumar al total
				subtotal += subtotalFila;
			} catch (NumberFormatException ex) {
				// Si hay error en la edición, ignorar y continuar
			}
		}
		
		double impuesto = subtotal * 0.10;
		double total = subtotal + impuesto;
		
		lblSubtotal.setText("Subtotal: $" + String.format("%.2f", subtotal));
		lblImpuesto.setText("Impuesto (10%): $" + String.format("%.2f", impuesto));
		lblTotal.setText("TOTAL: $" + String.format("%.2f", total));
	}

	private JPanel crearPanelPie() {
		JPanel pnl = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				Graphics2D g2d = (Graphics2D) g;
				g2d.setColor(new Color(50, 50, 50));
				g2d.fillRect(0, 0, getWidth(), getHeight());
			}
		};
		pnl.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
		pnl.setPreferredSize(new Dimension(0, 60));

		JButton btnReportes = new JButton("Reportes");
		btnReportes.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		btnReportes.setBackground(new Color(0, 150, 180));
		btnReportes.setForeground(Color.WHITE);
		btnReportes.setPreferredSize(new Dimension(100, 35));
		
		JButton btnConfiguracion = new JButton("Configuración");
		btnConfiguracion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		btnConfiguracion.setBackground(new Color(156, 39, 176));
		btnConfiguracion.setForeground(Color.WHITE);
		btnConfiguracion.setPreferredSize(new Dimension(120, 35));
		
		JButton btnCerrarSesion = new JButton("Cerrar Sesión");
		btnCerrarSesion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		btnCerrarSesion.setBackground(new Color(220, 20, 60));
		btnCerrarSesion.setForeground(Color.WHITE);
		btnCerrarSesion.setPreferredSize(new Dimension(120, 35));
		btnCerrarSesion.addActionListener(e -> System.exit(0));

		pnl.add(btnReportes);
		pnl.add(btnConfiguracion);
		pnl.add(btnCerrarSesion);

		return pnl;
	}

	private JPanel crearSeccion(String titulo, JPanel contenido) {
		JPanel pnl = new JPanel(new BorderLayout());
		pnl.setBackground(new Color(245, 245, 245));
		pnl.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));

		JLabel lblTitulo = new JLabel(titulo);
		lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblTitulo.setForeground(new Color(40, 40, 40));
		lblTitulo.setBorder(new EmptyBorder(10, 10, 10, 10));
		lblTitulo.setBackground(new Color(220, 220, 220));
		lblTitulo.setOpaque(true);
		pnl.add(lblTitulo, BorderLayout.NORTH);

		pnl.add(contenido, BorderLayout.CENTER);

		return pnl;
	}

	public void setNombreUsuario(String nombre) {
		this.nombreUsuario = nombre;
		if (lblBienvenida != null) {
			lblBienvenida.setText("Bienvenido: " + nombre);
		}
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	// Clase interna para bordes redondeados
	class RoundedBorder extends AbstractBorder {
		private int radius;
		private Color color;

		RoundedBorder(int radius, Color color) {
			this.radius = radius;
			this.color = color;
		}

		@Override
		public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
			Graphics2D g2d = (Graphics2D) g;
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2d.setColor(color);
			g2d.setStroke(new BasicStroke(2));
			g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
		}

		@Override
		public Insets getBorderInsets(Component c) {
			return new Insets(5, 5, 5, 5);
		}
	}

	private void procesarPago(JTable tabla) {
		javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) tabla.getModel();
		
		if (modelo.getRowCount() == 0) {
			JOptionPane.showMessageDialog(frame, "No hay productos en el pedido", "Carrito Vacío", JOptionPane.WARNING_MESSAGE);
			return;
		}
		
		// Calcular totales
		double subtotal = 0.0;
		StringBuilder resumen = new StringBuilder("RESUMEN DE PAGO\n\n");
		resumen.append("===================================\n");
		
		for (int i = 0; i < modelo.getRowCount(); i++) {
			String producto = modelo.getValueAt(i, 0).toString();
			String cantidad = modelo.getValueAt(i, 1).toString();
			String precio = modelo.getValueAt(i, 2).toString();
			String subtotalStr = modelo.getValueAt(i, 3).toString().replace("$", "");
			
			double subtotalFila = Double.parseDouble(subtotalStr);
			subtotal += subtotalFila;
			
			resumen.append(String.format("%-20s x%s = %s\n", producto, cantidad, modelo.getValueAt(i, 3)));
		}
		
		double impuesto = subtotal * 0.10;
		double total = subtotal + impuesto;
		
		resumen.append("===================================\n");
		resumen.append(String.format("Subtotal:        $%.2f\n", subtotal));
		resumen.append(String.format("Impuesto (10%%):  $%.2f\n", impuesto));
		resumen.append("===================================\n");
		resumen.append(String.format("TOTAL:           $%.2f\n", total));
		resumen.append("===================================\n");
		
		int opcion = JOptionPane.showConfirmDialog(frame, resumen.toString(), 
			"Confirmar Pago", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
		
		if (opcion == JOptionPane.YES_OPTION) {
			JOptionPane.showMessageDialog(frame, "Pago procesado exitosamente.\nGracias por su compra.", 
				"Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
			limpiarTabla(tabla);
		}
	}
}
