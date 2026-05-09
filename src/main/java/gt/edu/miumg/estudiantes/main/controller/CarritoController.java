package gt.edu.miumg.estudiantes.main.controller;

import gt.edu.miumg.estudiantes.main.model.Carrito;
import gt.edu.miumg.estudiantes.main.model.DetalleCarrito;
import gt.edu.miumg.estudiantes.main.service.CarritoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carritos")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public List<Carrito> listarCarritos() {
        return carritoService.listarCarritos();
    }

    @GetMapping("/{id}")
    public Carrito obtenerCarrito(@PathVariable Long id) {
        return carritoService.obtenerCarrito(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrito crearCarrito() {
        return carritoService.crearCarrito();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCarrito(@PathVariable Long id) {
        carritoService.eliminarCarrito(id);
    }

    @GetMapping("/{id}/detalles")
    public List<DetalleCarrito> listarDetalles(@PathVariable Long id) {
        return List.copyOf(carritoService.obtenerCarrito(id).getDetalles());
    }

    @PostMapping("/{id}/detalles")
    @ResponseStatus(HttpStatus.CREATED)
    public DetalleCarrito agregarDetalle(@PathVariable Long id, @RequestBody DetalleCarritoRequest request) {
        return carritoService.agregarDetalle(id, request.getProductoId(), request.getCantidad());
    }

    @PutMapping("/{id}/detalles/{detalleId}")
    public DetalleCarrito actualizarDetalle(@PathVariable Long id,
                                           @PathVariable Long detalleId,
                                           @RequestBody DetalleCarritoRequest request) {
        return carritoService.actualizarDetalle(id, detalleId, request.getCantidad());
    }

    @DeleteMapping("/{id}/detalles/{detalleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarDetalle(@PathVariable Long id, @PathVariable Long detalleId) {
        carritoService.eliminarDetalle(id, detalleId);
    }
}
