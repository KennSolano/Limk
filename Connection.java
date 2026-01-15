package PUNTODEVENTA;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Connection {
    private static final String DB_URL = "jdbc:sqlite:puntoventa.db";
    private static java.sql.Connection connection = null;

    // Método para obtener la conexión
    public static java.sql.Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(DB_URL);
                System.out.println("Conexión a SQLite establecida.");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver de SQLite.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

	// Método para cerrar la conexión
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }

    // Método para inicializar la base de datos y crear tablas
    public static void inicializarBaseDatos() {
        java.sql.Connection conn = getConnection();
        Statement stmt = null;
        
        try {
            stmt = conn.createStatement();
            
            // Crear tabla de usuarios/empleados
            String createUsuariosTable = "CREATE TABLE IF NOT EXISTS usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "usuario TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "rol TEXT CHECK(rol IN ('admin', 'empleado')) DEFAULT 'empleado'," +
                "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
            
            // Crear tabla de clientes
            String createClientesTable = "CREATE TABLE IF NOT EXISTS clientes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "telefono TEXT," +
                "email TEXT," +
                "direccion TEXT," +
                "fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
            
            // Crear tabla de mesas
            String createMesasTable = "CREATE TABLE IF NOT EXISTS mesas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "numero TEXT UNIQUE NOT NULL," +
                "capacidad INTEGER DEFAULT 4," +
                "estado TEXT CHECK(estado IN ('disponible', 'ocupada', 'reservada')) DEFAULT 'disponible'," +
                "cliente_id INTEGER," +
                "precio_total REAL DEFAULT 0.0," +
                "FOREIGN KEY (cliente_id) REFERENCES clientes(id)" +
                ")";
            
            // Crear tabla de productos
            String createProductosTable = "CREATE TABLE IF NOT EXISTS productos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "descripcion TEXT," +
                "precio REAL NOT NULL," +
                "categoria TEXT," +
                "stock INTEGER DEFAULT 0," +
                "imagen BLOB" +
                ")";
            
            // Crear tabla de pedidos
            String createPedidosTable = "CREATE TABLE IF NOT EXISTS pedidos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "mesa_id INTEGER NOT NULL," +
                "cliente_id INTEGER," +
                "empleado_id INTEGER," +
                "total REAL NOT NULL," +
                "estado TEXT CHECK(estado IN ('pendiente', 'preparando', 'entregado', 'pagado')) DEFAULT 'pendiente'," +
                "fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (mesa_id) REFERENCES mesas(id)," +
                "FOREIGN KEY (cliente_id) REFERENCES clientes(id)," +
                "FOREIGN KEY (empleado_id) REFERENCES usuarios(id)" +
                ")";
            
            // Crear tabla de detalles de pedido
            String createDetallesPedidoTable = "CREATE TABLE IF NOT EXISTS detalles_pedido (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "pedido_id INTEGER NOT NULL," +
                "producto_id INTEGER NOT NULL," +
                "cantidad INTEGER NOT NULL," +
                "precio_unitario REAL NOT NULL," +
                "subtotal REAL NOT NULL," +
                "FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE CASCADE," +
                "FOREIGN KEY (producto_id) REFERENCES productos(id)" +
                ")";
            
            // Crear tabla de imágenes (para menú digital, etc.)
            String createImagenesTable = "CREATE TABLE IF NOT EXISTS imagenes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT NOT NULL," +
                "tipo_mime TEXT," +
                "tamanio INTEGER," +
                "datos BLOB," +
                "producto_id INTEGER," +
                "fecha_subida TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (producto_id) REFERENCES productos(id)" +
                ")";
            
            // Ejecutar todas las sentencias CREATE
            stmt.execute(createUsuariosTable);
            stmt.execute(createClientesTable);
            stmt.execute(createMesasTable);
            stmt.execute(createProductosTable);
            stmt.execute(createPedidosTable);
            stmt.execute(createDetallesPedidoTable);
            stmt.execute(createImagenesTable);
            
            System.out.println("Tablas creadas exitosamente.");
            
            // Insertar usuario admin por defecto si no existe
            String checkAdmin = "SELECT COUNT(*) FROM usuarios WHERE usuario = 'admin'";
            ResultSet rs = stmt.executeQuery(checkAdmin);
            if (rs.next() && rs.getInt(1) == 0) {
                String insertAdmin = "INSERT INTO usuarios (nombre, usuario, password, rol) VALUES ('Administrador', 'admin', 'admin123', 'admin')";
                stmt.executeUpdate(insertAdmin);
                System.out.println("Usuario administrador creado.");
            }
            
            // Insertar algunas mesas por defecto
            String checkMesas = "SELECT COUNT(*) FROM mesas";
            rs = stmt.executeQuery(checkMesas);
            if (rs.next() && rs.getInt(1) == 0) {
                for (int i = 1; i <= 10; i++) {
                    String insertMesa = String.format(
                        "INSERT INTO mesas (numero, capacidad) VALUES ('Mesa %d', %d)",
                        i, (i % 4) + 2
                    );
                    stmt.executeUpdate(insertMesa);
                }
                System.out.println("10 mesas creadas por defecto.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Métodos CRUD para Usuarios
    public static boolean autenticarUsuario(String usuario, String password) {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, usuario);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Métodos CRUD para Clientes
    public static List<Clientes> obtenerClientes() {
        List<Clientes> clientes = new ArrayList<>();
        String sql = "SELECT id, nombre FROM clientes ORDER BY nombre";
        
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                // Adapta según tu clase Clientes
                Clientes cliente = new Clientes(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    0, // numeroMesa
                    0  // precioTotal
                );
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }

    public static boolean insertarCliente(Clientes cliente) {
        String sql = "INSERT INTO clientes (nombre) VALUES (?)";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Métodos CRUD para Mesas
    public static List<Mesas> obtenerMesas() {
        List<Mesas> mesas = new ArrayList<>();
        String sql = "SELECT m.id, m.numero, m.estado, m.precio_total, c.nombre as cliente_nombre " +
                     "FROM mesas m LEFT JOIN clientes c ON m.cliente_id = c.id " +
                     "ORDER BY m.numero";
        
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Mesas mesa = new Mesas(
                    rs.getInt("id"),
                    rs.getString("numero")
                );
                mesa.setCliente(rs.getString("cliente_nombre") != null ? 
                               rs.getString("cliente_nombre") : "Vacante");
                mesa.setPrecio(rs.getDouble("precio_total"));
                mesas.add(mesa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return mesas;
    }

    public static boolean actualizarMesa(Mesas mesa) {
        String sql = "UPDATE mesas SET cliente_id = ?, precio_total = ? WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            // Obtener ID del cliente por nombre (simplificado)
            // En una implementación real, deberías manejar esto mejor
            if (!mesa.getCliente().equals("Vacante")) {
                String clienteSql = "SELECT id FROM clientes WHERE nombre = ?";
                try (PreparedStatement pstmtCliente = getConnection().prepareStatement(clienteSql)) {
                    pstmtCliente.setString(1, mesa.getCliente());
                    ResultSet rs = pstmtCliente.executeQuery();
                    if (rs.next()) {
                        pstmt.setInt(1, rs.getInt("id"));
                    } else {
                        pstmt.setNull(1, java.sql.Types.INTEGER);
                    }
                }
            } else {
                pstmt.setNull(1, java.sql.Types.INTEGER);
            }
            
            pstmt.setDouble(2, mesa.getPrecio());
            pstmt.setInt(3, mesa.getId());
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

   

   

    public static boolean eliminarImagen(int id) {
        String sql = "DELETE FROM imagenes WHERE id = ?";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Método para obtener estadísticas
    public static double obtenerVentasTotales() {
        String sql = "SELECT SUM(total) FROM pedidos WHERE estado = 'pagado'";
        try (PreparedStatement pstmt = getConnection().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            return rs.next() ? rs.getDouble(1) : 0.0;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    // Método para hacer backup de la base de datos
    public static boolean hacerBackup(String rutaBackup) {
        try {
            java.sql.Connection conn = getConnection();
            if (conn != null) {
                conn.close(); // Cerrar conexión actual
                
                // Copiar el archivo de la base de datos
                java.nio.file.Files.copy(
                    java.nio.file.Paths.get("puntoventa.db"),
                    java.nio.file.Paths.get(rutaBackup),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
                
                getConnection(); // Reabrir conexión
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
