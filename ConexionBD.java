package sumativa;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class ConexionBD 
{
   
    private static final String URL = "jdbc:mysql://localhost:3306/registro_db"; 
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static Connection conectar()
    {
        Connection cn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null, "Error de conexión en BD: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return cn;
    }
}