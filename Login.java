package PUNTODEVENTA;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPasswordField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;


public class Login {

    private JFrame frmLogin;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private Registro r;
    private Dash d;
    String nombreUsuario="";
    public JButton btnCerrar;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Login window = new Login();
                window.frmLogin.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Login() {
        r = new Registro();
        d = new Dash();
        initialize();
    }
    public static String encryptPassword(String password) {
        try {
            if (password == null || password.trim().isEmpty()) {
                throw new IllegalArgumentException("La contraseña no puede estar vacía");
            }
            
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            
            return Base64.getEncoder().encodeToString(hash);
            
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al encriptar la contraseña", e);
        }
    }
 
    

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frmLogin = new JFrame();
        frmLogin.setTitle("LOGIN");
        frmLogin.setSize(550, 400);
        frmLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmLogin.setLocationRelativeTo(null);
        frmLogin.setUndecorated(true);

        JPanel fondo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(58, 123, 213),
                        0, getHeight(), new Color(0, 210, 255)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        fondo.setLayout(null);
        frmLogin.setContentPane(fondo);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(new Color(255, 255, 255, 230));
        card.setBounds(10, 11, 514, 339);
        card.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 2));
        fondo.add(card);

        JLabel lblTitulo = new JLabel("INICIAR SESIÓN");
        lblTitulo.setFont(new Font("Segoe UI Black", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(40, 40, 40));
        lblTitulo.setBounds(75, 10, 250, 40);
        card.add(lblTitulo);

        JLabel lblUsername = new JLabel("Usuario:");
        lblUsername.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblUsername.setBounds(30, 60, 150, 30);
        card.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtUsername.setBounds(30, 90, 310, 35);
        txtUsername.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        card.add(txtUsername);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblPassword.setBounds(30, 130, 150, 30);
        card.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPassword.setBounds(30, 160, 310, 35);
        txtPassword.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        card.add(txtPassword);

        JButton btnIniciarSesion = new JButton("Iniciar Sesión");
        btnIniciarSesion.setFont(new Font("Segoe UI Black", Font.BOLD, 16));
        btnIniciarSesion.setBackground(new Color(58, 123, 213));
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setFocusPainted(false);
        btnIniciarSesion.setBounds(30, 210, 150, 40);
        card.add(btnIniciarSesion);

        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.setFont(new Font("Segoe UI Black", Font.BOLD, 16));
        btnRegistro.setBackground(new Color(0, 180, 150));
        btnRegistro.setForeground(Color.WHITE);
        btnRegistro.setFocusPainted(false);
        btnRegistro.setBounds(190, 210, 150, 40);
        card.add(btnRegistro);
        btnCerrar = new JButton("x");
	    btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
	    btnCerrar.setForeground(Color.WHITE);
	    btnCerrar.setBackground(new Color(220, 20, 60));
	    btnCerrar.setFocusPainted(false);
	    btnCerrar.setBorder(BorderFactory.createLineBorder(new Color(150, 0, 0), 2));
	    btnCerrar.setBounds(451, 17, 53, 35);

	    btnCerrar.addActionListener(e -> System.exit(0));

	    card.add(btnCerrar);

        btnIniciarSesion.addActionListener(e -> autenticarUsuario());

        btnRegistro.addActionListener(e -> r.frmRegistro.setVisible(true));

    }

    private void autenticarUsuario() {
        try {
            java.sql.Connection cx = DriverManager.getConnection("jdbc:mysql://localhost:3306/grupo304", "root", "");

            PreparedStatement ps = cx.prepareStatement(
                    "SELECT * FROM usuario WHERE username=? AND password=?"
            );

            ps.setString(1, txtUsername.getText());
            ps.setString(2, encryptPassword(new String(txtPassword.getPassword())));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nombreUsuario = rs.getString(4);
                d.setNombreUsuario(nombreUsuario);
                d.frame.setVisible(true);
                frmLogin.setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error de conexión con la base de datos");
        }
    }
}