package usfq.bdd.demo.Controller;

import org.springframework.web.bind.annotation.*;
import usfq.bdd.demo.Models.Cliente;
import usfq.bdd.demo.Repository.ClienteRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return ClienteRepository.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable Integer id) {
        Optional<Cliente> cliente = ClienteRepository.obtenerPorId(id);
        return cliente.orElse(null);
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        int maxId = ClienteRepository.obtenerTodos().stream()
            .mapToInt(c -> c.id)
            .max()
            .orElse(0);
        cliente.id = maxId + 1;
        ClienteRepository.agregarCliente(cliente);
        return cliente;
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Integer id, @RequestBody Cliente clienteActualizado) {
        Optional<Cliente> cliente = ClienteRepository.obtenerPorId(id);
        if (cliente.isPresent()) {
            Cliente c = cliente.get();
            c.nombre = clienteActualizado.nombre;
            c.email = clienteActualizado.email;
            c.telefono = clienteActualizado.telefono;
            return c;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        ClienteRepository.eliminar(id);
    }
}
