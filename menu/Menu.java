package zona_fit.menu;

import zona_fit.datos.ClienteDAO;
import zona_fit.dominio.Cliente;

import java.util.Scanner;
public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClienteDAO clienteDao = new ClienteDAO();
        //Menu
        boolean salir = false;
        System.out.println("Bienvenido al gestor de usuarios!");
        while (!salir) {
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
            switch (opcion) {
                case 1:
                    System.out.println("Ingresa el nombre: ");
                    var nombre = sc.nextLine();
                    System.out.println("Ingresa apellido: ");
                    var apellido = sc.nextLine();
                    System.out.println("Ingresa membresia: ");
                    var membresia = sc.nextInt();
                    sc.nextLine();
                    Cliente nuevoCliente = new Cliente(nombre, apellido, membresia);
                    clienteDao.agregarCliente(nuevoCliente);
                    break;
                case 2:
                    clienteDao.listarCliente();
                    break;
                case 3:
                    System.out.println("Ingresa el ID a buscar: ");
                    var id = sc.nextInt();
                    Cliente porId = new Cliente(id);
                    sc.nextLine();
                    clienteDao.buscarClientePorId(porId);
                    System.out.println("Cliente encontrado " + porId);
                    break;

                case 4:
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

                    Cliente porCid = new Cliente(id, nombre, apellido, membresia);
                    clienteDao.modificarCliente(porCid);

                    System.out.println("Cliente modificado con exito " + porCid);
                    break;
                case 5:
                    System.out.println("Ingresa el id del cliente a eliminar: ");
                    var eliminar = sc.nextInt();
                    sc.nextLine();
                    Cliente eliminado = new Cliente(eliminar);
                    clienteDao.eliminarCliente(eliminado);
                    break;

                case 6:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Ingrese una opcion valida en el menu!");


            }

        }
    }
}
