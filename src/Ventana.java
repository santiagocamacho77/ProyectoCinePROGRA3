import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    public JPanel mainPanel;
    private JComboBox comboPeliculas;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCantidad;
    private JButton btnComprar;
    private JButton btnLimpiar;
    private JTextArea txtAreaCompras;
    private JLabel lblDisponiblesMario;
    private JLabel lblVendidosMario;
    private JLabel lblDisponiblesXmen;
    private JLabel lblVendidosXmen;
    private JLabel lblDisponiblesBatman;
    private JLabel lblVendidosBatman;
    private JLabel lblTotal;

    private GestorCine gestor = new GestorCine();


    public Ventana() {
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nombre = txtNombre.getText().trim();
                    String apellido = txtApellido.getText().trim();
                    String sCantidad = txtCantidad.getText().trim();

                    if (nombre.isEmpty() || apellido.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese nombre y apellido.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    if (sCantidad.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese la cantidad de boletos (1 a 4).", "Advertencia", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    int cantidad = Integer.parseInt(sCantidad);
                    if (cantidad < 1 || cantidad > 4) {
                        JOptionPane.showMessageDialog(null, "La cantidad debe estar entre 1 y 4.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                        return;
                    }


                    String pelicula = (String) comboPeliculas.getSelectedItem();
                    Cliente cliente = new Cliente(nombre,apellido);

                    Compra compra = gestor.comprar(pelicula,cliente,cantidad);
                    txtAreaCompras.append(compra.formatear() + "\n");

                    txtCantidad.setText(" ");
                    txtNombre.requestFocus();

                    actualizarLabels();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido en cantidad.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }

            }
        });




        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                txtNombre.setText("");
                txtApellido.setText("");
                txtCantidad.setText("");
                txtNombre.requestFocus();

            }
        });


        comboPeliculas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarLabels();
            }
        });

        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel();
        for (String nombre : gestor.getNombresPeliculas()) {
            modelo.addElement(nombre);
        }
        comboPeliculas.setModel(modelo);
        comboPeliculas.setSelectedIndex(0);






    }

    private void actualizarLabels() {
        lblVendidosXmen.setText(String.valueOf(gestor.getVendidos("XMEN")));
        lblDisponiblesXmen.setText(String.valueOf(gestor.getDisponibles("XMEN")));

        lblVendidosMario.setText(String.valueOf(gestor.getVendidos("MARIO")));
        lblDisponiblesMario.setText(String.valueOf(gestor.getDisponibles("MARIO")));

        lblVendidosBatman.setText(String.valueOf(gestor.getVendidos("BATMAN")));
        lblDisponiblesBatman.setText(String.valueOf(gestor.getDisponibles("BATMAN")));

        if (lblTotal !=null) {
            lblTotal.setText(String.format("$ %.2f", gestor.getTotalRecaudado()));

        }


    }









}
