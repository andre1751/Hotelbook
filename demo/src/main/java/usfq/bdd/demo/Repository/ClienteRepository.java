package usfq.bdd.demo.Repository;

import usfq.bdd.demo.Models.Cliente;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteRepository {
    private static List<Cliente> clientes = new ArrayList<>();

    static {
        clientes.add(new Cliente(1, "Juan Pérez", "juan.perez@email.com", "0987654321"));
        clientes.add(new Cliente(2, "María García", "maria.garcia@email.com", "0987654322"));
        clientes.add(new Cliente(3, "Carlos López", "carlos.lopez@email.com", "0987654323"));
        clientes.add(new Cliente(4, "Ana Rodríguez", "ana.rodriguez@email.com", "0987654324"));
        clientes.add(new Cliente(5, "Pedro Martínez", "pedro.martinez@email.com", "0987654325"));
    }

    public static Optional<Cliente> obtenerPorId(Integer id) {
        return clientes.stream().filter(c -> c.id.equals(id)).findFirst();
    }

    public static List<Cliente> obtenerTodos() {
        return new ArrayList<>(clientes);
    }

    public static void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public static void eliminar(Integer id) {
        clientes.removeIf(c -> c.id.equals(id));
    }
}
