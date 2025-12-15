package zona_fit.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

import static java.lang.Class.forName;

public class Conexion {
    public static Connection getConexion(){
        Connection conexion = null;
        var baseDatos = "zona_fit_db";
        var url = "jdbc:mysql://localhost:3306/"+baseDatos;
        var usuario = "root";
        var password = "123456";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");//Nombre de la clase
            //Se usa la clase DriveManager para obtener el metodo getConnection y se le pasan los atributos
            conexion = DriverManager.getConnection(url,usuario,password);
        }catch (Exception e){
            System.out.println("Error al conectarse a la base de datos "+e.getMessage());
        }
        return conexion;
    }

    public static void main(String[] args) {
        var conexion = Conexion.getConexion();
        if (conexion!=null){
            System.out.println("Conexion exitosa! "+conexion);
        }else {
            System.out.println("No se pudo conectar a la base de datos!");
        }
    }
}
