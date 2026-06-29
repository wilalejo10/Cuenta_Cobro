package Principal;
import Controlador.ControladorCuentaCobro;
import Vista.Factura;

public class Main {

    public static void main(String[] args) {
        Factura vista = new Factura();

        new ControladorCuentaCobro(vista);

        vista.setLocationRelativeTo(null);

        vista.setVisible(true);
    }
}
