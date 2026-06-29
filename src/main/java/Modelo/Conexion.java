package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion 
{
    Connection con;

    String url="jdbc:mysql://localhost:3306/cuenta_cobro";

    String usuario="root";

    String contraseña="";

    public Connection getConexion(){

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            con=DriverManager.getConnection(url,usuario,contraseña);

        }catch(Exception e){

            System.out.println(e);

        }

        return con;

    }
}
