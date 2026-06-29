package DAO;

import Modelo.Conexion;
import Modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductoDAO {

    Conexion conexion = new Conexion();

    Connection con;

    PreparedStatement ps;

    ResultSet rs;

    public ArrayList<Producto> listarProductos() {

        ArrayList<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try {

            con = conexion.getConexion();

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                Producto p = new Producto();

                p.setIdProducto(rs.getInt("idProducto"));

                p.setNombre(rs.getString("nombre"));

                p.setPrecioUnitario(rs.getBigDecimal("precio"));

                lista.add(p);

            }

        } catch (Exception e) {

            System.out.println(e);

        }

        return lista;

    }

    public Producto buscarProducto(int idProducto) {

        Producto p = null;

        String sql = "SELECT * FROM productos WHERE idProducto=?";

        try {

            con = conexion.getConexion();

            ps = con.prepareStatement(sql);

            ps.setInt(1, idProducto);

            rs = ps.executeQuery();

            if (rs.next()) {

                p = new Producto();

                p.setIdProducto(rs.getInt("idProducto"));

                p.setNombre(rs.getString("nombre"));

                p.setPrecioUnitario(rs.getBigDecimal("precio"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

        return p;

    }


}