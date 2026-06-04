package sumativa;

import javax.swing.SwingUtilities;

public class prin {
    public static void main(String[] args) 
    {
        
        SwingUtilities.invokeLater(() -> 
        {
          
            FormularioRegistro formulario = new FormularioRegistro();
            formulario.setVisible(true);
        });
    }
}