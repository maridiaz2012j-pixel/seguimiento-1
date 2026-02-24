
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class FrmCaja extends JFrame {

    private JTable tabla;
    private JTextField txtMonto;
    private LogicaCaja logica;

    private String[] columnas = {"Denominación", "Tipo", "Disponible", "Usar"};

    private String[] tipos = {
        "Billete", "Billete", "Billete", "Billete", "Billete",
        "Billete", "Billete", "Moneda", "Moneda", "Moneda", "Moneda"
    };

    public FrmCaja() {

        logica = new LogicaCaja();

        setTitle("Caja Registradora");
        setSize(650, 450);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("SISTEMA DE DEVUELTA");
        lblTitulo.setBounds(220, 10, 250, 25);
        add(lblTitulo);

        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setBounds(50, 50, 80, 25);
        add(lblMonto);

        txtMonto = new JTextField();
        txtMonto.setBounds(120, 50, 120, 25);
        add(txtMonto);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(270, 50, 100, 25);
        add(btnCalcular);

        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(50, 100, 550, 250);
        add(scroll);

        cargarTabla();

        btnCalcular.addActionListener(e -> procesar());
    }

    private void cargarTabla() {

        int[] valores = logica.getValores();
        String[][] datos = new String[valores.length][4];

        for (int i = 0; i < valores.length; i++) {
            datos[i][0] = String.valueOf(valores[i]);
            datos[i][1] = tipos[i];
            datos[i][2] = "0";
            datos[i][3] = "0";
        }

        DefaultTableModel modelo = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 2; // solo Disponible editable
            }
        };

        tabla.setModel(modelo);
    }

    private void procesar() {

        if (!logica.esNumeroValido(txtMonto.getText())) {
            JOptionPane.showMessageDialog(null, "Monto inválido");
            return;
        }

        int monto = Integer.parseInt(txtMonto.getText());

        // Cargar existencias desde la tabla
        for (int i = 0; i < tabla.getRowCount(); i++) {

            String disponible = tabla.getValueAt(i, 2).toString();

            if (!logica.esNumeroValido(disponible)) {
                JOptionPane.showMessageDialog(null, "Error en existencias");
                return;
            }

            logica.setDisponible(i, Integer.parseInt(disponible));
        }

        boolean resultado = logica.calcular(monto);

        if (!resultado) {
            JOptionPane.showMessageDialog(null, "No se puede completar la devuelta :(");
        }

        actualizarTabla();
    }

    private void actualizarTabla() {

        for (int i = 0; i < tabla.getRowCount(); i++) {

            tabla.setValueAt(
                String.valueOf(logica.getDisponible(i)), i, 2);

            tabla.setValueAt(
                String.valueOf(logica.getUsar(i)), i, 3);
        }
    }
}