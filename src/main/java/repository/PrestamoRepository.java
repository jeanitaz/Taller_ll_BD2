package repository;

import model.Prestamo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends MongoRepository<Prestamo, String> {
    List<Prestamo> findByUsuarioId(String usuarioId);
    List<Prestamo> findByEstado(String estado);
    List<Prestamo> findByLibroId(String yLibroId);
}