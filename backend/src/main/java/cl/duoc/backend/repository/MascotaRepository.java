package cl.duoc.backend.repository;

import cl.duoc.backend.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    
    List<Mascota> findByDisponibleTrue();
    
    @Query("SELECT m FROM Mascota m WHERE m.disponible = true AND " +
           "(:especie IS NULL OR m.especie = :especie) AND " +
           "(:edad IS NULL OR m.edad = :edad) AND " +
           "(:ubicacion IS NULL OR m.ubicacion = :ubicacion) AND " +
           "(:genero IS NULL OR m.genero = :genero)")
    List<Mascota> buscarPorCriterios(@Param("especie") String especie,
                                      @Param("edad") Integer edad,
                                      @Param("ubicacion") String ubicacion,
                                      @Param("genero") String genero);
}