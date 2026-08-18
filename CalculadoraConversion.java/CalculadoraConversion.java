import javax.swing.*;
import java.awt.*;

public class CalculadoraConversion extends JFrame {

    private JTextField txtNumero;
    private JComboBox<String> cbOrigen;
    private JComboBox<String> cbDestino;
    private JButton btnConvertir;
    private JLabel lblResultado;

    private final String[] sistemas = {
            "Decimal",
            "Binario",
            "Octal",
            "Hexadecimal"
    };

    public CalculadoraConversion() {

        setTitle("Calculadora de Conversión");
        setSize(450, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Ingrese un número:"));
        txtNumero = new JTextField();
        add(txtNumero);

        add(new JLabel("Sistema de origen:"));
        cbOrigen = new JComboBox<>(sistemas);
        add(cbOrigen);

        add(new JLabel("Convertir a:"));
        cbDestino = new JComboBox<>();
        actualizarDestino();
        add(cbDestino);

        btnConvertir = new JButton("Convertir");
        add(btnConvertir);

        lblResultado = new JLabel("Resultado: ");
        add(lblResultado);

        cbOrigen.addActionListener(e -> actualizarDestino());
        btnConvertir.addActionListener(e -> convertir());

        setVisible(true);
    }

    private void actualizarDestino() {

        cbDestino.removeAllItems();

        String origen = cbOrigen.getSelectedItem().toString();

        for (String sistema : sistemas) {
            if (!sistema.equals(origen)) {
                cbDestino.addItem(sistema);
            }
        }
    }

    private boolean validarNumero(String numero, String origen) {

        switch (origen) {

            case "Decimal":
                return numero.matches("[0-9]+");

            case "Binario":
                return numero.matches("[01]+");

            case "Octal":
                return numero.matches("[0-7]+");

            case "Hexadecimal":
                return numero.matches("[0-9A-Fa-f]+");

            default:
                return false;
        }
    }

    private void convertir() {

        String numero = txtNumero.getText().trim();

        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar un número."
            );
            return;
        }

        String origen = cbOrigen.getSelectedItem().toString();
        String destino = cbDestino.getSelectedItem().toString();

        if (!validarNumero(numero, origen)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Número inválido para el sistema " + origen,
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {

            int decimal = 0;

            switch (origen) {

                case "Decimal":
                    decimal = Integer.parseInt(numero);
                    break;

                case "Binario":
                    decimal = Integer.parseInt(numero, 2);
                    break;

                case "Octal":
                    decimal = Integer.parseInt(numero, 8);
                    break;

                case "Hexadecimal":
                    decimal = Integer.parseInt(numero, 16);
                    break;
            }

            String resultado = "";

            switch (destino) {

                case "Decimal":
                    resultado = String.valueOf(decimal);
                    break;

                case "Binario":
                    resultado = Integer.toBinaryString(decimal);
                    break;

                case "Octal":
                    resultado = Integer.toOctalString(decimal);
                    break;

                case "Hexadecimal":
                    resultado = Integer.toHexString(decimal).toUpperCase();
                    break;
            }

            lblResultado.setText("Resultado: " + resultado);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al convertir el número.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CalculadoraConversion();
        });
    }
}