package sumativa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class FormularioRegistro extends JFrame 
{

    private JRadioButton rbPersonal, rbEmpresa, rbMasculino, rbFemenino;
    private ButtonGroup grupoCuenta, grupoGenero;
    private JTextField txtEmail, txtNombre;
    private JPasswordField txtPassword;
    private JButton btnSubmit, btnVerRegistros;

    
    private final Color VERDE_LIMON = new Color(154, 205, 50); 
    private final Color VERDE_FONDO = new Color(240, 245, 240);

    public FormularioRegistro() 
    {
        setTitle("Registro");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(VERDE_FONDO);
        setLayout(null);

        
        JPanel panelContenedor = new JPanel();
        panelContenedor.setBounds(40, 30, 350, 500);
        panelContenedor.setBackground(Color.WHITE);
        panelContenedor.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        panelContenedor.setLayout(null);
        add(panelContenedor);

    
        JLabel lblTitulo = new JLabel("Registro", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        lblTitulo.setForeground(new Color(80, 80, 80));
        lblTitulo.setBounds(0, 20, 350, 40);
        panelContenedor.add(lblTitulo);

   
        rbPersonal = new JRadioButton("Personal", true);
        rbEmpresa = new JRadioButton("Empresa");
        configurarRadio(rbPersonal, 40, 80, 120, 30);
        configurarRadio(rbEmpresa, 180, 80, 120, 30);
        grupoCuenta = new ButtonGroup();
        grupoCuenta.add(rbPersonal);
        grupoCuenta.add(rbEmpresa);
        panelContenedor.add(rbPersonal);
        panelContenedor.add(rbEmpresa);

       
        JLabel lblEmailTxt = new JLabel("Email:");
        lblEmailTxt.setBounds(75, 110, 100, 20);
        lblEmailTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelContenedor.add(lblEmailTxt);
        txtEmail = crearCampoConImagen(panelContenedor, "correo-electronico.png", 130);

        JLabel lblNombreTxt = new JLabel("Nombre:");
        lblNombreTxt.setBounds(75, 165, 100, 20);
        lblNombreTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelContenedor.add(lblNombreTxt);
        txtNombre = crearCampoConImagen(panelContenedor, "user-interface.png", 185);
        
        
        JLabel lblPassTxt = new JLabel("Contraseña:");
        lblPassTxt.setBounds(75, 220, 100, 20);
        lblPassTxt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelContenedor.add(lblPassTxt);

        JPanel panelPassIcono = new JPanel(new BorderLayout());
        panelPassIcono.setBounds(30, 240, 40, 35);
        panelPassIcono.setBackground(VERDE_LIMON);
        
        JLabel lblPassIcono = new JLabel("", SwingConstants.CENTER);
        lblPassIcono.setIcon(obtenerIconoEscalado("contrasena.png", 20, 20));
        panelPassIcono.add(lblPassIcono);
        panelContenedor.add(panelPassIcono);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(70, 240, 250, 35);
        txtPassword.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelContenedor.add(txtPassword);

       
        rbMasculino = new JRadioButton("Masculino", true);
        rbFemenino = new JRadioButton("Femenino");
        configurarRadio(rbMasculino, 40, 300, 120, 30);
        configurarRadio(rbFemenino, 180, 300, 120, 30);
        grupoGenero = new ButtonGroup();
        grupoGenero.add(rbMasculino);
        grupoGenero.add(rbFemenino);
        panelContenedor.add(rbMasculino);
        panelContenedor.add(rbFemenino);

      
        JLabel lblTerminos = new JLabel("<html><center>Al hacer clic en Registrarse, aceptas nuestra<br><font color='blue'><u>Política de Privacidad</u></font>.</center></html>", SwingConstants.CENTER);
        lblTerminos.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTerminos.setBounds(20, 350, 310, 40);
        panelContenedor.add(lblTerminos);

       
        btnSubmit = new JButton("Enviar");
        btnSubmit.setBounds(30, 400, 290, 40);
        btnSubmit.setBackground(VERDE_LIMON);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSubmit.setFocusPainted(false);
        btnSubmit.setBorderPainted(false);
        panelContenedor.add(btnSubmit);

      
        btnVerRegistros = new JButton("Ver Registros");
        btnVerRegistros.setBounds(30, 450, 290, 30);
        btnVerRegistros.setBackground(new Color(100, 100, 100));
        btnVerRegistros.setForeground(Color.WHITE);
        btnVerRegistros.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnVerRegistros.setFocusPainted(false);
        btnVerRegistros.setBorderPainted(false);
        panelContenedor.add(btnVerRegistros);

        btnSubmit.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                guardarRegistro();
            }
        });

        btnVerRegistros.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                new VentanaRegistros().setVisible(true);
            }
        });
    }

    private void configurarRadio(JRadioButton radio, int x, int y, int width, int height) 
    {
        radio.setBounds(x, y, width, height);
        radio.setBackground(Color.WHITE);
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        radio.setForeground(new Color(100, 100, 100));
    }

    
    private JTextField crearCampoConImagen(JPanel contenedor, String nombreArchivo, int y) 
    {
        JPanel panelIcono = new JPanel(new BorderLayout());
        panelIcono.setBounds(30, y, 40, 35);
        panelIcono.setBackground(VERDE_LIMON);
        
        JLabel lblIcono = new JLabel("", SwingConstants.CENTER);
        lblIcono.setIcon(obtenerIconoEscalado(nombreArchivo, 20, 20));
        panelIcono.add(lblIcono);
        contenedor.add(panelIcono);

        JTextField txt = new JTextField();
        txt.setBounds(70, y, 250, 35);
        txt.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        contenedor.add(txt);
        
        return txt;
    }

   
    private ImageIcon obtenerIconoEscalado(String nombreArchivo, int ancho, int alto) 
    {
        try {
            java.net.URL imgURL = getClass().getResource("/sumativa/" + nombreArchivo);
            if (imgURL != null) {
                ImageIcon iconoOriginal = new ImageIcon(imgURL);
                Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
                return new ImageIcon(imagenEscalada);
            } else {
                System.err.println("No se pudo encontrar el archivo de imagen: " + nombreArchivo);
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    private void guardarRegistro() {
        String tipoCuenta = rbPersonal.isSelected() ? "Personal" : "Empresa";
        String email = txtEmail.getText();
        String nombre = txtNombre.getText();
        String password = new String(txtPassword.getPassword());
        String genero = rbMasculino.isSelected() ? "Masculino" : "Femenino";

        if (email.isEmpty() || nombre.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "llenar todos los campos.");
            return;
        }

        Connection cn = ConexionBD.conectar();
        
        if (cn == null) {
            JOptionPane.showMessageDialog(this, "No se pudo conectar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO usuarios (tipo_cuenta, email, nombre, password, genero) VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, tipoCuenta);
            ps.setString(2, email);
            ps.setString(3, nombre);
            ps.setString(4, password);
            ps.setString(5, genero);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "¡Registro guardado con éxito!");
            
            txtEmail.setText("");
            txtNombre.setText("");
            txtPassword.setText("");
            
            ps.close();
            cn.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }
}