package zona_fit.datos;

import zona_fit.dominio.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;

import static java.sql.DriverManager.getConnection;
import static zona_fit.conexion.Conexion.getConexion;

public class ClienteDAO implements IClienteDAO{

    @Override
    public List<Cliente> listarCliente() {
        List<Cliente> clientes = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        Connection conex = getConexion();//llama el metodo statico de la clase conexion por medio de la importacion
        var sql = "SELECT * FROM cliente ORDER BY id";
        try{
            ps = conex.prepareStatement(sql);// pasamos la sentencia sql y la obtiene
            rs = ps.executeQuery();//Se ejecuta por medio de ese metodo la sentencia
              while (rs.next()){//iteramos los registros existentes//
                        var cliente = new Cliente();//instanciacion del objeto de la clase cliente con constructor vacio


                  //para poder ingresar a los metodos set de la clase
                cliente.setId(rs.getInt("id"));//por medio de re.getInt capturamos los valores de la columna especificada en el argumento
                cliente.setNombre(rs.getString("nombre"));//De la misma forma pero con String, todos ests capturan la informacion de las columnas
                //en las tablas de registro y se ponen por medio del metodo set en el atributo del objeto creado para la lista
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                clientes.add(cliente);//se agrega en la lista el obejto creado mediante la iteracion del while y la capturacion de informacion por medio
                //de los metodos rs.getInt y rs.getString
            }
            var lista = clientes;
            lista.forEach(System.out::println);



        }catch (Exception e){
            System.out.println("Error al listar clientes "+e.getMessage());
        }
        finally {
            try{

                conex.close();
            } catch (Exception e) {
                System.out.println("Error al cerar conexion "+e.getMessage());
            }
        }
        return clientes;

    }

    @Override
    public boolean buscarClientePorId(Cliente cliente) {
        PreparedStatement ps;
        ResultSet rs;
        var conex = getConexion();
        var sql = "SELECT * FROM cliente WHERE id = ?";
        try{
            ps = conex.prepareStatement(sql);
            ps.setInt(1,cliente.getId());
            rs = ps.executeQuery();
            if (rs.next()){
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setMembresia(rs.getInt("membresia"));
                return  true;
            }
        }catch (Exception e){
            System.out.println("Error al buscar por id "+e.getMessage());
        }
        finally {
            try{
                conex.close();
            }catch (Exception e){
                System.out.println("Error al cerar conexion "+e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean agregarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection conex = getConexion();
        String sql = "INSERT INTO cliente (nombre, apellido, membresia) VALUES (?,?,?)";
        try{
            ps = conex.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.execute();
            return true;

        }catch (Exception e){
            System.out.println("Error al insertar cliente "+e.getMessage());
        }
        finally {
            try {
                conex.close();
            }catch (Exception e){
                System.out.println("Error al cerar la conexion "+e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean modificarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection conex = getConexion();
        var sql = "UPDATE cliente SET nombre=?, apellido=?, membresia=?  "+
                "WHERE id = ?";
        try{
            ps = conex.prepareStatement(sql);
            ps.setString(1,cliente.getNombre());
            ps.setString(2,cliente.getApellido());
            ps.setInt(3,cliente.getMembresia());
            ps.setInt(4,cliente.getId());
            ps.execute();
            return true;

        }catch (Exception e){
            System.out.println("Error al modificar cliente: "+e.getMessage());

        }
        finally {
            try {
                conex.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion "+e.getMessage());
            }
        }
        return false;
    }

    @Override
    public boolean eliminarCliente(Cliente cliente) {
        PreparedStatement ps;
        Connection conex = getConexion();
        var sql = "DELETE FROM cliente WHERE id = ?";
        try{
            ps = conex.prepareStatement(sql);
            ps.setInt(1,cliente.getId());
            ps.execute();
            return true;

        }catch (Exception e){
            System.out.println("Error al eliminar cliente!"+e.getMessage());
        }
        finally {
            try {
                conex.close();
            }catch (Exception e){
                System.out.println("Error al cerrar conexion!");
            }
        }
        return false;
    }
    }


