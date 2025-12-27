package cl.miprimerapi.demoapi.service;

import cl.miprimerapi.demoapi.dto.ProductoUpdateDTO;
import cl.miprimerapi.demoapi.exception.ResourceNotFoundException;
import cl.miprimerapi.demoapi.model.Producto;
import cl.miprimerapi.demoapi.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import cl.miprimerapi.demoapi.dto.ProductoRequestDTO;
import cl.miprimerapi.demoapi.dto.ProductoResponseDTO;

import java.util.stream.Collectors;
import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public ProductoResponseDTO buscarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto con id " + id + " no existe")
                );

        return mapToResponseDTO(producto);
    }


    public ProductoResponseDTO crear(ProductoRequestDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());

        Producto guardado = productoRepository.save(producto);

        return new ProductoResponseDTO(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getPrecio(),
                guardado.getStock()
        );
    }

    public List<ProductoResponseDTO> listarTodos() {
        return productoRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto con id " + id + " no existe");
        }
        productoRepository.deleteById(id);
    }

    public ProductoResponseDTO actualizar(Long id, ProductoUpdateDTO dto) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto con id " + id + " no existe")
                );

        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());

        Producto actualizado = productoRepository.save(producto);

        return mapToResponseDTO(actualizado);
    }


    private ProductoResponseDTO mapToResponseDTO(Producto producto) {
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );
    }


}
