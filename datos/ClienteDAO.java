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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteDAO clienteDao = new ClienteDAO();
        //Menu
        boolean salir = false;
        System.out.println("Bienvenido al gestor de usuarios!");
        while (!salir){
            System.out.println("""
                    MENU:
                    1.Agregar Cliente
                    2.Listar Clientes
                    3.Buscar por ID
                    4.Modificar Cliente
                    5.Eliminar cliente
                    6.Salir
                    Elige una de las opciones: """);
            var opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1 :
                    System.out.println("Ingresa el nombre: ");
                   var nombre =  sc.nextLine();
                    System.out.println("Ingresa apellido: ");
                   var apellido = sc.nextLine();
                    System.out.println("Ingresa membresia: ");
                   var membresia = sc.nextInt();
                   sc.nextLine();
                   Cliente nuevoCliente = new Cliente(nombre,apellido,membresia);
                    clienteDao.agregarCliente(nuevoCliente);
                    break;
                case 2 :
                    clienteDao.listarCliente();
                    break;
                case 3 :
                    System.out.println("Ingresa el ID a buscar: ");
                    var id = sc.nextInt();
                    Cliente porId = new Cliente(id);
                    sc.nextLine();
                    clienteDao.buscarClientePorId(porId);
                    System.out.println("Cliente encontrado "+porId);
                    break;

                case 4 :
                    System.out.println("Ingresa el id del cliente a modificar: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingresa el nombre a modificar : ");
                    nombre = sc.nextLine();
                    System.out.println("Ingrese el apellido a modificar :");
                    apellido = sc.nextLine();
                    System.out.println("Ingrese la membresia a modificar: ");
                    membresia = sc.nextInt();
                    sc.nextLine();

                    Cliente porCid = new Cliente(id,nombre,apellido,membresia);
                    clienteDao.modificarCliente(porCid);

                    System.out.println("Cliente modificado con exito "+porCid);
                    break;
                case 5 :
                    System.out.println("Ingresa el id del cliente a eliminar: ");
                    var eliminar = sc.nextInt();
                    sc.nextLine();
                    Cliente eliminado = new Cliente(eliminar);
                    clienteDao.eliminarCliente(eliminado);
                    break;

                case 6 :
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Ingrese una opcion valida en el menu!");


            }

        }
        //System.out.println("***Lista de clientes***");

       // var lista = cliente.listarCliente();
        //lista.forEach(System.out::println);

       /* Cliente cliente1 = new Cliente(2);
        System.out.println("Cliente antes de la busqueda: "+cliente1);
        var encontrado = clienteDao.buscarClientePorId(cliente1);
        if (encontrado){
            System.out.println("Cliente encontrado: "+cliente1);
        }else {
            System.out.println("No se encontro cliente: "+cliente1.getId());
        }*/

        //Agregar cliente
        /*var nuevoCliente = new Cliente("Britney","De Buitrago",2500000);
        var agregado = clienteDao.agregarCliente(nuevoCliente);
        if (agregado){
            System.out.println("Cliente agregado con exito "+nuevoCliente);
        }else {
            System.out.println("El cliente no se agrego con exito "+nuevoCliente);
        }*/

        //Modificar cliente

        /*var modificarCliente = new Cliente(4,"Estefania","Buitrago",30000);
        var modificado = clienteDao.modificarCliente(modificarCliente);
        if (modificado)
            System.out.println("Cliente modificado con exito!"+modificarCliente);
        else
            System.out.println("No se modifico cliente "+modificarCliente);*/
        //Eliminar cliente



    }

}
