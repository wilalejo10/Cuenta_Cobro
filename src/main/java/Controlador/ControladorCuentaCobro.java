package Controlador;

import DAO.CuentaCobroDAO;
import DAO.ProductoDAO;
import Modelo.CuentaCobro;
import Modelo.DetalleCuenta;
import Modelo.Producto;
import Util.GenerarPDF;
import Vista.Factura;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

public class ControladorCuentaCobro implements ActionListener {

    private Factura vista;

    private ProductoDAO productoDAO;

    private DefaultTableModel modeloTabla;

    private double totalGeneral = 0;

    public ControladorCuentaCobro(Factura vista) {

        this.vista = vista;

        productoDAO = new ProductoDAO();

        iniciar();

    }

    private void iniciar() {

        cargarFecha();

        cargarProductos();

        configurarTabla();

        eventos();
        
        generarNumeroCuenta();

    }

    private void eventos() {

        vista.getBtnagregar().addActionListener(this);

        vista.getBtnguardar().addActionListener(this);

        vista.getBtnPDF().addActionListener(this);

        vista.getBtnnuevo().addActionListener(this);

        vista.getBtneliminar().addActionListener(this);

        vista.getComboproductos().addActionListener(this);

    }

    private void cargarFecha() {

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        vista.getTxtfecha().setText(
                formato.format(new Date())
        );

    }

    private void cargarProductos() {

        DefaultComboBoxModel modelo = new DefaultComboBoxModel();

        for (Producto p : productoDAO.listarProductos()) {

            modelo.addElement(p);

        }

        vista.getComboproductos().setModel(modelo);

    }

    private void configurarTabla() {

        modeloTabla = new DefaultTableModel() {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        modeloTabla.addColumn("Producto");

        modeloTabla.addColumn("Cantidad");

        modeloTabla.addColumn("Precio");

        modeloTabla.addColumn("Subtotal");

        vista.getTablaproductos().setModel(modeloTabla);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.getBtnagregar()) {

            agregarProducto();

        }

        if (e.getSource() == vista.getBtnguardar()) {

            guardarCuenta();

        }

        if (e.getSource() == vista.getBtnPDF()) {

            generarPDF();

        }

        if (e.getSource() == vista.getBtnnuevo()) {

            limpiarFormulario();

        }

        if (e.getSource() == vista.getBtneliminar()) {

            eliminarProducto();

        }

        if (e.getSource() == vista.getComboproductos()) {

            mostrarPrecio();

        }

    }

    private void agregarProducto() {

        try {

            Producto producto
                    = (Producto) vista.getComboproductos().getSelectedItem();

            if (producto == null) {

                JOptionPane.showMessageDialog(null,
                        "Seleccione un producto");

                return;

            }

            if (vista.getTxtcantidad().getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(null,
                        "Ingrese la cantidad");

                return;

            }

            int cantidad = Integer.parseInt(
                    vista.getTxtcantidad().getText());

            if (cantidad <= 0) {

                JOptionPane.showMessageDialog(null,
                        "Cantidad inválida");

                return;

            }

            double precio = producto.getPrecioUnitario().doubleValue();

            double subtotal = cantidad * precio;

            Object fila[] = new Object[4];

            fila[0] = producto;

            fila[1] = cantidad;

            fila[2] = precio;

            fila[3] = subtotal;

            boolean existe = false;

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {

                Producto p = (Producto) modeloTabla.getValueAt(i, 0);

                if (p.getIdProducto() == producto.getIdProducto()) {

                    int cantidadActual = Integer.parseInt(
                            modeloTabla.getValueAt(i, 1).toString());

                    cantidadActual += cantidad;

                    double subtotalNuevo = cantidadActual * precio;

                    modeloTabla.setValueAt(cantidadActual, i, 1);

                    modeloTabla.setValueAt(subtotalNuevo, i, 3);

                    existe = true;

                    break;

                }

            }

            if (!existe) {

                modeloTabla.addRow(fila);

            }

            calcularTotal();

            vista.getTxtcantidad().setText("");

            vista.getComboproductos().requestFocus();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null,
                    "La cantidad debe ser numérica.");

        }

    }

    private void calcularTotal() {

        totalGeneral = 0;

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {

            totalGeneral += Double.parseDouble(
                    modeloTabla.getValueAt(i, 3).toString()
            );

        }

        vista.getLabeltotal().setText(
                "TOTAL A PAGAR: $ "
                + String.format("%,.0f", totalGeneral)
        );

    }

    private void eliminarProducto() {

        int fila = vista.getTablaproductos().getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(null,
                    "Seleccione una fila");

            return;

        }

        modeloTabla.removeRow(fila);

        calcularTotal();
        int opcion = JOptionPane.showConfirmDialog(
                null,
                "¿Desea eliminar este producto?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {

            modeloTabla.removeRow(fila);

        }
    }

    private void limpiarFormulario() {

        vista.getTxtcuentacobro().setText("");

        vista.getTxtcantidad().setText("");

        modeloTabla.setRowCount(0);

        totalGeneral = 0;

        vista.getLabeltotal().setText("TOTAL A PAGAR : $0");

        cargarFecha();
        
        generarNumeroCuenta();

    }

    private void guardarCuenta() {

        try {

            if (vista.getTxtcuentacobro().getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(null,
                        "Ingrese el número de la cuenta de cobro.");

                return;

            }

            if (modeloTabla.getRowCount() == 0) {

                JOptionPane.showMessageDialog(null,
                        "Debe agregar al menos un producto.");

                return;

            }

            CuentaCobro cuenta = construirCuenta();

            CuentaCobroDAO dao = new CuentaCobroDAO();

            if (dao.guardar(cuenta)) {

                JOptionPane.showMessageDialog(null,
                        "Cuenta guardada correctamente.");

            } else {

                JOptionPane.showMessageDialog(null,
                        "Error al guardar la cuenta.");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }

    }

    private CuentaCobro construirCuenta() {

        CuentaCobro cuenta = new CuentaCobro();

        cuenta.setNumeroCuenta(vista.getTxtcuentacobro().getText());

        cuenta.setFecha(new Date());

        cuenta.setCliente(vista.getTxtcliente().getText());

        cuenta.setNit(vista.getTxtNIT().getText());

        cuenta.setDeudor(vista.getTxtnombre().getText());

        cuenta.setCedula(vista.getTxtcedula().getText());

        cuenta.setDireccion(vista.getTxtdireccion().getText());

        cuenta.setCiudad(vista.getTxtciudad().getText());

        cuenta.setTotal(totalGeneral);

        ArrayList<DetalleCuenta> lista = new ArrayList<>();

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {

            DetalleCuenta detalle = new DetalleCuenta();

            Producto p = (Producto) modeloTabla.getValueAt(i, 0);

            detalle.setProducto(p);

            detalle.setCantidad(
                    Integer.parseInt(
                            modeloTabla.getValueAt(i, 1).toString()
                    )
            );

            detalle.setSubtotal(
                    Double.parseDouble(
                            modeloTabla.getValueAt(i, 3).toString()
                    )
            );

            lista.add(detalle);

        }

        cuenta.setDetalles(lista);

        return cuenta;

    }

    private void generarPDF() {

        try {

            if (modeloTabla.getRowCount() == 0) {

                JOptionPane.showMessageDialog(null,
                        "No hay productos.");

                return;

            }

            CuentaCobro cuenta = construirCuenta();

            GenerarPDF pdf = new GenerarPDF();

            pdf.generar(cuenta);

            JOptionPane.showMessageDialog(null,
                    "PDF generado correctamente.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    e.getMessage());

        }
    }

    private void mostrarPrecio() {

        Producto p = (Producto) vista.getComboproductos().getSelectedItem();

        if (p != null) {

            vista.getLblPrecio().setText(
                    "Precio: " + String.format("$ %,.0f", totalGeneral));

        }

    }
    
    private void generarNumeroCuenta(){

    String numero="CC-"+System.currentTimeMillis();

    vista.getTxtcuentacobro().setText(numero);

}
}
