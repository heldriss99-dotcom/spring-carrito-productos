package gt.edu.miumg.estudiantes.main.repository;

import gt.edu.miumg.estudiantes.main.model.DetalleCarrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleCarritoRepository extends JpaRepository<DetalleCarrito, Long> {
}
