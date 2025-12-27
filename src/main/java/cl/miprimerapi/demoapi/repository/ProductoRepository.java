package cl.miprimerapi.demoapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.miprimerapi.demoapi.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
