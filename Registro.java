package PUNTODEVENTA;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;


public class Registro {

	public JFrame frmRegistro;
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JTextField txtNombre;
	private JLabel lblUsername;
	private JLabel lblPassword;
	private JLabel lblNombre;
	private JButton btnRegistrar;
	public JButton btnCerrar;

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
	

	
	public Registro() {
		initialize();
	}

	
	private void initialize() {
	    frmRegistro = new JFrame();
	    frmRegistro.setTitle("REGISTRO");
	    frmRegistro.setSize(500, 500);
	    frmRegistro.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
	    frmRegistro.setLocationRelativeTo(null);
	    frmRegistro.setUndecorated(true);

	    JPanel fondo = new JPanel() {
	        @Override
	        protected void paintComponent(Graphics g) {
	            super.paintComponent(g);
	            Graphics2D g2d = (Graphics2D) g;
	            GradientPaint gp = new GradientPaint(
	                0, 0, new Color(255, 94, 98),       // rojo suave
	                0, getHeight(), new Color(255, 195, 113) // naranja claro
	            );
	            g2d.setPaint(gp);
	            g2d.fillRect(0, 0, getWidth(), getHeight());
	        }
	    };
	    fondo.setLayout(null);
	    frmRegistro.setContentPane(fondo);

	    JPanel card = new JPanel();
	    card.setLayout(null);
	    card.setBackground(new Color(255, 255, 255, 230));
	    card.setBounds(45, 40, 430, 400);
	    card.setBorder(BorderFactory.createLineBorder(new Color(0,0,0,60), 2));
	    fondo.add(card);

	    JLabel lblTitulo = new JLabel("REGISTRO");
	    lblTitulo.setFont(new Font("Segoe UI Black", Font.BOLD, 26));
	    lblTitulo.setForeground(new Color(50, 50, 50));
	    lblTitulo.setBounds(120, 10, 200, 40);
	    card.add(lblTitulo);

	    lblUsername = new JLabel("Usuario:");
	    lblUsername.setFont(new Font("Segoe UI", Font.PLAIN, 18));
	    lblUsername.setBounds(25, 60, 150, 30);
	    card.add(lblUsername);

	    txtUsername = new JTextField();
	    txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
	    txtUsername.setBounds(25, 90, 320, 35);
	    txtUsername.setBorder(BorderFactory.createLineBorder(Color.GRAY));
	    card.add(txtUsername);

	    lblPassword = new JLabel("Contraseña:");
	    lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 18));
	    lblPassword.setBounds(25, 130, 150, 30);
	    card.add(lblPassword);

	    txtPassword = new JPasswordField();
	    txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
	    txtPassword.setBounds(25, 160, 320, 35);
	    txtPassword.setBorder(BorderFactory.createLineBorder(Color.GRAY));
	    card.add(txtPassword);

	    lblNombre = new JLabel("Nombre:");
	    lblNombre.setFont(new Font("Segoe UI", Font.PLAIN, 18));
	    lblNombre.setBounds(25, 200, 150, 30);
	    card.add(lblNombre);

	    txtNombre = new JTextField();
	    txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 16));
	    txtNombre.setBounds(25, 230, 320, 35);
	    txtNombre.setBorder(BorderFactory.createLineBorder(Color.GRAY));
	    card.add(txtNombre);

	    btnRegistrar = new JButton("Registrar");
	    btnRegistrar.setFont(new Font("Segoe UI Black", Font.BOLD, 18));
	    btnRegistrar.setBackground(new Color(255, 94, 98));
	    btnRegistrar.setForeground(Color.WHITE);
	    btnRegistrar.setFocusPainted(false);
	    btnRegistrar.setBounds(95, 300, 180, 45);
	    btnRegistrar.setBorder(null);
	    card.add(btnRegistrar);
	    btnCerrar = new JButton("x");
	    btnCerrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
	    btnCerrar.setForeground(Color.WHITE);
	    btnCerrar.setBackground(new Color(220, 20, 60));
	    btnCerrar.setFocusPainted(false);
	    btnCerrar.setBorder(BorderFactory.createLineBorder(new Color(150, 0, 0), 2));
	    btnCerrar.setBounds(340, 10, 65, 35);

	    btnCerrar.addActionListener(e -> System.exit(0));

	    card.add(btnCerrar);

	    btnRegistrar.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            try {
	                java.sql.Connection cx = DriverManager.getConnection("jdbc:mysql://localhost:3306/grupo304","root","");

	                PreparedStatement ps = cx.prepareStatement(
	                    "INSERT INTO usuario VALUES(null, ?, ?, ?)"
	                );

                ps.setString(1, txtUsername.getText());
                ps.setString(2, encryptPassword(new String(txtPassword.getPassword())));
                ps.setString(3, txtNombre.getText());	                if (ps.executeUpdate() > 0) {
	                    JOptionPane.showMessageDialog(null, "REGISTRADO");
	                } else {
	                    JOptionPane.showMessageDialog(null, "Error al registrar");
	                }

	            } catch (SQLException ex) {
	                ex.printStackTrace();
	                JOptionPane.showMessageDialog(null, "NO JALA LA BD CHAVO");
	            }
	        }
	    });
	}
}
