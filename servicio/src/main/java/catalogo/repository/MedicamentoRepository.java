package catalogo.repository;

import catalogo.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
    List<Medicamento> findByNombreGenericoContainingIgnoreCase(String nombre);
}