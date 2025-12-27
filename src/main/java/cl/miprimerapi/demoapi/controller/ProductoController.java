package cl.miprimerapi.demoapi.controller;

import cl.miprimerapi.demoapi.dto.ProductoRequestDTO;
import cl.miprimerapi.demoapi.dto.ProductoResponseDTO;
import cl.miprimerapi.demoapi.dto.ProductoUpdateDTO;
import cl.miprimerapi.demoapi.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // GET /api/productos
    @GetMapping
    public List<ProductoResponseDTO> listar() {
        return productoService.listarTodos();
    }

    // GET /api/productos/{id}
    @GetMapping("/{id}")
    public ProductoResponseDTO obtenerPorId(@PathVariable Long id) {
        return productoService.buscarPorId(id);
    }

    // POST /api/productos
    @PostMapping
    public ProductoResponseDTO crear(
            @Valid @RequestBody ProductoRequestDTO dto
    ) {
        return productoService.crear(dto);
    }

    // PUT /api/productos/{id}
    @PutMapping("/{id}")
    public ProductoResponseDTO actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoUpdateDTO dto
    ) {
        return productoService.actualizar(id, dto);
    }

    // DELETE /api/productos/{id}
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
    }
}
