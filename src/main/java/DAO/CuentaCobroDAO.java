package DAO;

import Modelo.Conexion;
import Modelo.CuentaCobro;
import Modelo.DetalleCuenta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CuentaCobroDAO {

    Conexion conexion = new Conexion();

    Connection con;

    PreparedStatement ps;

    ResultSet rs;

    /**
     * Guarda la cuenta de cobro completa
     */
    public boolean guardarCuenta(CuentaCobro cuenta) {

        String sqlCuenta = "INSERT INTO cuenta_cobro "
                + "(numeroCuenta,fecha,cliente,nit,deudor,cedula,direccion,ciudad,total)"
                + " VALUES (?,?,?,?,?,?,?,?,?)";

        String sqlDetalle = "INSERT INTO detalle_cuenta "
                + "(idCuenta,idProducto,cantidad,precio,subtotal)"
                + " VALUES (?,?,?,?,?)";

        try {

            con = conexion.getConexion();

            con.setAutoCommit(false);

            ps = con.prepareStatement(sqlCuenta, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setString(1, cuenta.getNumeroCuenta());

            ps.setDate(2, new java.sql.Date(cuenta.getFecha().getTime()));

            ps.setString(3, cuenta.getCliente());

            ps.setString(4, cuenta.getNit());

            ps.setString(5, cuenta.getDeudor());

            ps.setString(6, cuenta.getCedula());

            ps.setString(7, cuenta.getDireccion());

            ps.setString(8, cuenta.getCiudad());

            ps.setDouble(9, cuenta.getTotal());

            ps.executeUpdate();

            rs = ps.getGeneratedKeys();

            int idCuenta = 0;

            if (rs.next()) {

                idCuenta = rs.getInt(1);

            }

            for (DetalleCuenta detalle : cuenta.getDetalles()) {

                ps = con.prepareStatement(sqlDetalle);

                ps.setInt(1, idCuenta);

                ps.setInt(2, detalle.getProducto().getIdProducto());

                ps.setInt(3, detalle.getCantidad());

                ps.setBigDecimal(4, detalle.getProducto().getPrecioUnitario());

                ps.setDouble(5, detalle.getSubtotal());

                ps.executeUpdate();

            }

            con.commit();

            return true;

        } catch (Exception e) {

            try {

                con.rollback();

            } catch (Exception ex) {
            }

            System.out.println(e);

            return false;

        }

    }
    public boolean guardar(CuentaCobro cuenta){

    return guardarCuenta(cuenta);
    }
}