import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Collections;
import java.util.List;

public class queso {
    private JTextField tiendaPeraltaTextField;
    private JTextField queJuegoBuscaTextField;
    private JTextField txtjuego;
    private JButton BUSCARButton;
    private JTextField txtprecio;
    private JTextArea txtpedido;
    private JTextField txtc;
    private JPanel hola;
    private JButton completarButton;
    private JSpinner spineprecio;
    private Tienda pedidos=new Tienda();

    public queso(){
        SpinnerNumberModel spn= new SpinnerNumberModel(25,1,60,1);
        spineprecio.setModel(spn);
        BUSCARButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cantidad=txtc.getText().toString();
                String nombre=txtjuego.getText();
                int precio = Integer.parseInt(spineprecio.getValue().toString());
                Capcom cp= new Capcom(cantidad,nombre,precio);
                pedidos.encolar(cp);
                llenarTextArea();


            }
        });


        completarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                 Capcom cp=pedidos.desencolar();
                JOptionPane.showMessageDialog(null,
                        "Paciente atendido" + cp.toString());
                llenarTextArea();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null,
                        ex.getMessage());
            }
            }
        });
    }
    public void llenarTextArea() {
        this.txtpedido.setText("");
        List<Capcom> lista = this.pedidos.listar();
        Collections.sort(lista);

        for(Capcom juego : lista) {
            this.txtpedido.append(juego.toString());
        }

    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new queso().hola);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
