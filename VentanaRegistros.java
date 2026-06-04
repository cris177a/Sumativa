package sumativa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class VentanaRegistros extends JFrame 
{

    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaRegistros() 
    {
        setTitle("Registros Guardados");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Tipo Cuenta");
        modelo.addColumn("Email");
        modelo.addColumn("Nombre");
        modelo.addColumn("Género");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        cargarDatos();
    }

    private void cargarDatos()
    {
        Connection cn = ConexionBD.conectar();
        
        if (cn == null) 
        {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar los datos porque no hay conexión con la BD.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "SELECT id, tipo_cuenta, email, nombre, genero FROM usuarios";
        
        try 
        {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getInt("id");
                fila[1] = rs.getString("tipo_cuenta");
                fila[2] = rs.getString("email");
                fila[3] = rs.getString("nombre");
                fila[4] = rs.getString("genero");
                modelo.addRow(fila);
            }
            
            rs.close();
            st.close();
            cn.close(); // Cerramos la conexión al terminar
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al consultar los registros: " + e.getMessage());
        }
    }
}