import DAO.ClienteDAO;
import modelo.Cliente;

public class Main {
    public static void main(String[] args) {
        ClienteDAO cd = new ClienteDAO();

        // Crear cliente de prueba
        Cliente mito = new Cliente("Mito", "mito@email.com", "634533465", 20, 3200, 6);

        // Operaciones
        cd.insertarCliente(mito);
        System.out.println("Cliente insertado con éxito.");

        System.out.println("Detalles del Cliente ID 2: " + cd.obtenerClientePorId(2));
        System.out.println("Ingresos Totales en Entregable: " + cd.obtenerIngresosTotales() + "€");

        // Mostrar lista completa
        System.out.println("Lista de Clientes:");
        cd.obtenerTodosLosClientes().forEach(System.out::println);
    }
}