package gt.edu.miumg.estudiantes.main.repository;

import gt.edu.miumg.estudiantes.main.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
