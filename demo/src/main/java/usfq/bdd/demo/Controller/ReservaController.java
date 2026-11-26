package usfq.bdd.demo.Controller;

import org.springframework.web.bind.annotation.*;
import usfq.bdd.demo.Dto.ReservaRequestDto;
import usfq.bdd.demo.Dto.ReservaDetalladoDto;
import usfq.bdd.demo.Models.Reserva;
import usfq.bdd.demo.Models.Cliente;
import usfq.bdd.demo.Repository.ClienteRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    private static List<Reserva> reservas = new ArrayList<>();
    private static Integer nextId = 1;

    static {
        reservas.add(new Reserva(1, LocalDate.of(2026, 11, 28), LocalDate.of(2026, 11, 30), 1, 1, "CONFIRMADA", "Reunión de equipo"));
        reservas.add(new Reserva(2, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), 2, 2, "PENDIENTE", "Capacitación"));
        nextId = 3;
    }

    @GetMapping
    public List<ReservaDetalladoDto> obtenerTodasLasReservas() {
        return convertirADetalladoDto(reservas);
    }

    @GetMapping("/{id}")
    public ReservaDetalladoDto obtenerReserva(@PathVariable Integer id) {
        Optional<Reserva> reserva = reservas.stream().filter(r -> r.id.equals(id)).findFirst();
        if (reserva.isPresent()) {
            return convertirADetalladoDto(reserva.get());
        }
        return null;
    }

    @PostMapping
    public ReservaDetalladoDto crearReserva(@RequestBody ReservaRequestDto request) {
        Reserva reserva = new Reserva(
            nextId++,
            request.fecha_inicio,
            request.fecha_fin,
            request.cliente_id,
            request.recurso_id,
            "PENDIENTE",
            request.descripcion
        );
        reservas.add(reserva);
        return convertirADetalladoDto(reserva);
    }

    @PutMapping("/{id}")
    public ReservaDetalladoDto actualizarReserva(@PathVariable Integer id, @RequestBody ReservaRequestDto request) {
        Optional<Reserva> reservaOpt = reservas.stream().filter(r -> r.id.equals(id)).findFirst();
        if (reservaOpt.isPresent()) {
            Reserva reserva = reservaOpt.get();
            reserva.fecha_inicio = request.fecha_inicio;
            reserva.fecha_fin = request.fecha_fin;
            reserva.cliente_id = request.cliente_id;
            reserva.recurso_id = request.recurso_id;
            reserva.descripcion = request.descripcion;
            return convertirADetalladoDto(reserva);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void eliminarReserva(@PathVariable Integer id) {
        reservas.removeIf(r -> r.id.equals(id));
    }

    @PutMapping("/{id}/confirmar")
    public ReservaDetalladoDto confirmarReserva(@PathVariable Integer id) {
        Optional<Reserva> reservaOpt = reservas.stream().filter(r -> r.id.equals(id)).findFirst();
        if (reservaOpt.isPresent()) {
            Reserva reserva = reservaOpt.get();
            reserva.estado = "CONFIRMADA";
            return convertirADetalladoDto(reserva);
        }
        return null;
    }

    @PutMapping("/{id}/cancelar")
    public ReservaDetalladoDto cancelarReserva(@PathVariable Integer id) {
        Optional<Reserva> reservaOpt = reservas.stream().filter(r -> r.id.equals(id)).findFirst();
        if (reservaOpt.isPresent()) {
            Reserva reserva = reservaOpt.get();
            reserva.estado = "CANCELADA";
            return convertirADetalladoDto(reserva);
        }
        return null;
    }

    @GetMapping("/por-cliente/{cliente_id}")
    public List<ReservaDetalladoDto> obtenerReservasPorCliente(@PathVariable Integer cliente_id) {
        List<Reserva> reservasCliente = reservas.stream()
            .filter(r -> r.cliente_id.equals(cliente_id))
            .toList();
        return convertirADetalladoDto(reservasCliente);
    }

    @GetMapping("/por-recurso/{recurso_id}")
    public List<ReservaDetalladoDto> obtenerReservasPorRecurso(@PathVariable Integer recurso_id) {
        List<Reserva> reservasRecurso = reservas.stream()
            .filter(r -> r.recurso_id.equals(recurso_id))
            .toList();
        return convertirADetalladoDto(reservasRecurso);
    }

    @GetMapping("/clientes/todos")
    public List<Cliente> obtenerTodosLosClientes() {
        return ClienteRepository.obtenerTodos();
    }

    private ReservaDetalladoDto convertirADetalladoDto(Reserva reserva) {
        Optional<Cliente> cliente = ClienteRepository.obtenerPorId(reserva.cliente_id);
        String nombreCliente = cliente.map(c -> c.nombre).orElse("Cliente no encontrado");

        return new ReservaDetalladoDto(
            reserva.id,
            reserva.fecha_inicio,
            reserva.fecha_fin,
            reserva.cliente_id,
            nombreCliente,
            reserva.recurso_id,
            reserva.estado,
            reserva.descripcion
        );
    }

    private List<ReservaDetalladoDto> convertirADetalladoDto(List<Reserva> reservas) {
        return reservas.stream().map(this::convertirADetalladoDto).toList();
    }
}
