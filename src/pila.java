import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class pila {
    private JTextField txtnombre;
    private JTextField txtprecio;
    private JButton guardarButton;
    private JTextArea txtfact;
    private JButton popButton;
    private JButton peekButton;
    private JPanel que;
    private JButton mostrarButton;

    private Fila factura=new Fila();


    public pila() {
        guardarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre=txtnombre.getText();
                int precio= Integer.parseInt(txtprecio.getText());
                 supermercado sup=new supermercado(nombre,precio);
                 factura.push(sup);
                 JOptionPane.showMessageDialog(null,"se agrego correctamente");

            }
        });

        popButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    supermercado el=factura.pop();
                    txtfact.setText("el elemento en eliminado  es "+el);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        peekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    supermercado ci=factura.peek();
                    txtfact.setText("el elemento en la cima  es "+ci);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        mostrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtfact.setText(factura.listarTodos());
            }
        });
    }



    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new pila().que);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
